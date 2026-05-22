<?php

namespace Database\Seeders;

use Illuminate\Database\Console\Seeds\WithoutModelEvents;
use Illuminate\Database\Seeder;
use Illuminate\Support\Facades\DB;

class BerlesSeeder extends Seeder
{
    /**
     * Run the database seeds.
     */
    public function run(): void
    {
        $json = file_get_contents(database_path('seeders/berlesek.json'));
        $berlesek = json_decode($json, true);

        foreach ($berlesek as $berles) {
            DB::table('bookings')->insert($berles);
        }
    }
}
