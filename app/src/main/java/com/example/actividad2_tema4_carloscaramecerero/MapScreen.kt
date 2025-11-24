package com.example.actividad2_tema4_carloscaramecerero

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.actividad2_tema4_carloscaramecerero.model.Tienda
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
fun MapScreen(tiendas: List<Tienda>, navController: NavHostController) {
    val positions = tiendas.map { LatLng(it.latitud, it.longitud) }
    val first = positions.firstOrNull() ?: LatLng(36.5280, -6.2890)
    val cameraState = rememberCameraPositionState {
        position = com.google.android.gms.maps.model.CameraPosition.fromLatLngZoom(first, 13f)
    }


// Simple approach: center on first and let user pan/zoom.
// For showing all markers at once you would compute LatLngBounds and move camera accordingly.


    Column(Modifier.fillMaxSize()) {
        GoogleMap(
            modifier = Modifier.weight(1f),
            cameraPositionState = cameraState,
            properties = MapProperties(isMyLocationEnabled = false)
        ) {
            tiendas.forEach { tienda ->
                Marker(
                    state = MarkerState(position = LatLng(tienda.latitud, tienda.longitud)),
                    title = tienda.nombre
                )

            }
        }
        Button(onClick = { navController.popBackStack() }, modifier = Modifier.padding(8.dp)) {
            Text("Volver")
        }
    }
}