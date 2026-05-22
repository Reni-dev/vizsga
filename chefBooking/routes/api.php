<?php

use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;

use App\Http\Controllers\BookingController;

Route::get("/bookings", [BookingController::class, "getAll"]);
Route::get("/bookings/{id}", [BookingController::class, "getBooking"]);
Route::post("/bookings", [BookingController::class, "createBooking"]);
Route::delete("/bookings/{id}", [BookingController::class, "deleteBooking"]);