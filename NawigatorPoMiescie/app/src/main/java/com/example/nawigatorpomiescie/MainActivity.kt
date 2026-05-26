package com.example.nawigatorpomiescie

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                App()
            }
        }
    }
}

@Composable
fun App() {
    val warsaw = LatLng(52.2297, 21.0122)

    var markers by remember { mutableStateOf(listOf(warsaw)) }
    var route by remember { mutableStateOf<List<LatLng>>(emptyList()) }

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(warsaw, 12f)
    }

    Column(modifier = Modifier.fillMaxSize()) {
        GoogleMap(
            modifier = Modifier.weight(1f),
            cameraPositionState = cameraPositionState,
            onMapLongClick = { latLng ->
                markers = markers + latLng
            }
        ) {
            if (route.isNotEmpty()) {
                Polyline(points = route)
            }

            markers.forEach { point ->
                Marker(
                    state = MarkerState(position = point),
                    title = "Punkt"
                )
            }
        }

        Row(modifier = Modifier.padding(8.dp)) {
            Button(onClick = {
                if (markers.size >= 2) {
                    route = listOf(markers[0], markers[1])
                }
            }) {
                Text("Trasa")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = {
                route = emptyList()
            }) {
                Text("Wyczyść trasę")
            }
        }
    }
}