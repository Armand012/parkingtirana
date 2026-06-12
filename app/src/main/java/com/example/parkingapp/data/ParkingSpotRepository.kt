package com.example.parkingapp.data

import android.content.Context
import com.example.parkingapp.R
import com.example.parkingapp.model.ParkingSpot
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

/**
 * Repository for loading parking spot data from a local JSON file in the
 * app's raw resources. This isolates the data loading logic from the UI
 * layer and provides a single method to return a list of [ParkingSpot]
 * objects. If more dynamic data sources are added in the future (such as
 * network APIs), they can be integrated here.
 */
object ParkingSpotRepository {

    /**
     * Reads the parking spot list from a JSON file stored under
     * `res/raw/parking_spots.json`. The JSON is expected to be an array
     * of objects with properties matching the [ParkingSpot] data class.
     *
     * @param context the Android [Context] used to access raw resources.
     * @return a list of [ParkingSpot] items parsed from the JSON.
     */
    fun loadParkingSpots(context: Context): List<ParkingSpot> {
        val inputStream = context.resources.openRawResource(R.raw.parking_spots)
        val jsonString = inputStream.bufferedReader().use { it.readText() }
        val listType = object : TypeToken<List<ParkingSpot>>() {}.type
        return Gson().fromJson(jsonString, listType)
    }
}
