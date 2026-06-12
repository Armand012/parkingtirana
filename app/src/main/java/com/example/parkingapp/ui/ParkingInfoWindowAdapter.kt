package com.example.parkingapp.ui

import android.content.Context
import android.view.View
import android.widget.TextView
import com.example.parkingapp.R
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.model.Marker

/**
 * An implementation of [GoogleMap.InfoWindowAdapter] used to display
 * detailed information about a parking spot when the user taps on a
 * marker. The adapter inflates a custom layout defined in
 * `res/layout/marker_info_contents.xml` and fills the title and
 * description fields from the marker's data. The marker's `title`
 * property stores the spot's name and its `snippet` stores the
 * description.
 */
class ParkingInfoWindowAdapter(private val context: Context) : GoogleMap.InfoWindowAdapter {
    override fun getInfoWindow(marker: Marker): View? {
        // Return null so that default info window frame is used. The
        // contents view will be provided by getInfoContents().
        return null
    }

    override fun getInfoContents(marker: Marker): View? {
        val view = View.inflate(context, R.layout.marker_info_contents, null)
        val titleTextView = view.findViewById<TextView>(R.id.info_window_title)
        val snippetTextView = view.findViewById<TextView>(R.id.info_window_snippet)
        titleTextView.text = marker.title
        snippetTextView.text = marker.snippet
        return view
    }
}
