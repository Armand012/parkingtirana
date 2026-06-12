package com.example.parkingapp.model

/**
 * Data model representing a single parking spot on the map. Each spot
 * has a name (for example, a street or landmark name), a latitude and
 * longitude describing its position, and a description providing
 * context such as whether it is free or paid parking and any other
 * relevant details.
 */
data class ParkingSpot(
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val description: String
)