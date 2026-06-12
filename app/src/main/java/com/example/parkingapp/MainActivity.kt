package com.example.parkingapp

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.parkingapp.data.ParkingSpotRepository
import com.example.parkingapp.databinding.ActivityMainBinding
import com.example.parkingapp.ui.ParkingInfoWindowAdapter
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

/**
 * The main activity of the Parking App. It displays a Google Map and
 * places markers for each parking spot loaded from a JSON file. When
 * markers are tapped, a custom info window shows details about the
 * spot. The activity also requests runtime location permission to
 * display the user's current location on the map.
 */
class MainActivity : AppCompatActivity(), OnMapReadyCallback {
    private lateinit var binding: ActivityMainBinding
    private var googleMap: GoogleMap? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Obtain the SupportMapFragment and request notification when the map is ready.
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        // Set custom info window adapter
        googleMap?.setInfoWindowAdapter(ParkingInfoWindowAdapter(this))
        // Load parking spots and add markers
        addParkingMarkers()
        // Move camera to a reasonable default location (Albania's capital, Tirana)
        val tirana = LatLng(41.3275, 19.8187)
        googleMap?.moveCamera(CameraUpdateFactory.newLatLngZoom(tirana, 13f))
        // Check and request location permission
        enableMyLocationIfPermitted()
    }

    /**
     * Reads the parking spot data from the repository and adds a marker
     * for each spot on the map. The marker's title is set to the
     * spot's name and the snippet is set to its description.
     */
    private fun addParkingMarkers() {
        val spots = ParkingSpotRepository.loadParkingSpots(this)
        for (spot in spots) {
            val position = LatLng(spot.latitude, spot.longitude)
            googleMap?.addMarker(
                MarkerOptions()
                    .position(position)
                    .title(spot.name)
                    .snippet(spot.description)
            )
        }
    }

    /**
     * Enables the device's current location on the map if the user has
     * granted location permission. If not, a permission request is
     * launched. When the user responds, `onRequestPermissionsResult`
     * handles enabling the location layer.
     */
    private fun enableMyLocationIfPermitted() {
        when {
            hasFineLocationPermission() -> {
                enableMyLocationLayer()
            }
            ActivityCompat.shouldShowRequestPermissionRationale(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) -> {
                // Show a dialog explaining why location permission is needed
                AlertDialog.Builder(this)
                    .setTitle(R.string.permission_title)
                    .setMessage(R.string.permission_rationale)
                    .setPositiveButton(android.R.string.ok) { _, _ ->
                        requestPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                    }
                    .show()
            }
            else -> {
                // Directly request the permission
                requestPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            }
        }
    }

    private fun hasFineLocationPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    private fun enableMyLocationLayer() {
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }

        googleMap?.isMyLocationEnabled = true
    }

    // Register an activity result launcher for location permission
    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
            if (isGranted) {
                enableMyLocationLayer()
            }
        }
}
