<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use App\Models\Booking;
use Carbon\Carbon;

class BookingController extends Controller
{

    public function getAll(){
        $bookings = Booking::all();
        
        foreach ($bookings as $booking) {
            $start = Carbon::parse($booking->startDate);
            $end = Carbon::parse($booking->endDate);
            $booking->total_price = $booking->daily_rate * $start->diffInDays($end) + $booking->baseFee;
        }
        
        return $bookings;
    }

    public function getBooking($id){
        $booking = Booking::find($id);
        $start = Carbon::parse($booking->startDate);
        $end = Carbon::parse($booking->endDate);
        $booking->total_price = $booking->daily_rate * $start->diffInDays($end) + $booking->baseFee;
        
        return $booking;
    }

    public function createBooking(Request $request){
        $validated = $request->validate([
            'uid' => 'required|integer',
            'chefId' => 'required|integer',
            'startDate' => 'required|date|after:today',
            'endDate' => 'required|date|after:startDate',
            'daily_rate' => 'required|integer',
            'baseFee' => 'required|integer',
        ]);
        
        $startDate = Carbon::parse($validated['startDate']);
        $endDate = Carbon::parse($validated['endDate']);

        if($startDate->diffInDays($endDate) < 3){
            return response()->json(['error' => 'A bérlés időtartama legalább 3 nap kell legyen.'], 400);
        }

        if($startDate->diffInDays($endDate) > 14){
            return response()->json(['error' => 'A bérlés időtartama legfeljebb 14 nap lehet.'], 400);
        }

        $exist = Booking::where('chefId', $validated['chefId'])
            ->where(function($query) use ($startDate, $endDate) {
                $query->whereBetween('startDate', [$startDate, $endDate])
                      ->orWhereBetween('endDate', [$startDate, $endDate]);
            })
            ->exists();

        if($exist){
            return response()->json(['error' => 'Ez a séf már foglalt ebben az időszakban.'], 400);
        }

        $booking = Booking::create($validated);

        return response()->json($booking, 201);
    }

    public function deleteBooking($id){
        $booking = Booking::find($id);
        if($booking){
            $booking->delete();
            return response()->json(['message' => 'Bérlés sikeresen törölve.'], 200);
        } else {
            return response()->json(['error' => 'Bérlés nem található.'], 404);
        }
    }
}
