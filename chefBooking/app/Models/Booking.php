<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;

class Booking extends Model
{
    protected $fillable = [
        'id',
        'uid',
        'chefId',
        'startDate',
        'endDate',
        'daily_rate',
        'baseFee',
    ];
}
