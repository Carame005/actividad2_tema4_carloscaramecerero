package com.example.actividad2_tema4_carloscaramecerero

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material3.*
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.actividad2_tema4_carloscaramecerero.model.sampleTiendas


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppRoot()
        }
    }
}


@Composable
fun AppRoot() {
    val navController = rememberNavController()
    Scaffold(
        topBar = { TopBar(navController) },
        bottomBar = { BottomBar(navController) }
    ) { padding ->
        NavHost(navController, startDestination = "list", Modifier.padding(padding)) {
            composable("list") { MainListScreen(navController) }
            composable("map") { MapScreen(sampleTiendas(), navController) }
            composable("sensors") { SensorsScreen(navController) }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(navController: NavHostController) {
    TopAppBar(
        title = { Text("Tiendas de Cádiz") },
        actions = {
            IconButton(onClick = { navController.navigate("map") }) {
                Icon(Icons.Filled.Map, contentDescription = "Mapa")
            }
        }
    )
}


@Composable
fun BottomBar(navController: NavHostController) {
    BottomAppBar {
        Spacer(Modifier.weight(1f))
        IconButton(onClick = { navController.navigate("sensors") }) {
            Icon(Icons.Default.Sensors, contentDescription = "Sensores")
        }
    }
}