package com.example.actividad2_tema4_carloscaramecerero

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun SensorsScreen(navController: NavHostController) {
    val context = LocalContext.current
    val sensorManager = remember { context.getSystemService(Context.SENSOR_SERVICE) as SensorManager }

    var accelValues by remember { mutableStateOf(floatArrayOf(0f, 0f, 0f)) }
    var gyroValues by remember { mutableStateOf(floatArrayOf(0f, 0f, 0f)) }
    var lightValue by remember { mutableStateOf(0f) }

    DisposableEffect(sensorManager) {
        val accel = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        val gyro = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
        val light = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)

        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                when (event.sensor.type) {
                    Sensor.TYPE_ACCELEROMETER -> accelValues = event.values.clone()
                    Sensor.TYPE_GYROSCOPE -> gyroValues = event.values.clone()
                    Sensor.TYPE_LIGHT -> lightValue = event.values.firstOrNull() ?: 0f
                }
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }

        sensorManager.registerListener(listener, accel, SensorManager.SENSOR_DELAY_UI)
        sensorManager.registerListener(listener, gyro, SensorManager.SENSOR_DELAY_UI)
        sensorManager.registerListener(listener, light, SensorManager.SENSOR_DELAY_UI)

        onDispose {
            sensorManager.unregisterListener(listener)
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // 🔙 BOTÓN VOLVER
        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver")
        }

        Spacer(Modifier.height(20.dp))

        Text("Acelerómetro", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text("X: ${accelValues.getOrNull(0) ?: 0f}")
        Text("Y: ${accelValues.getOrNull(1) ?: 0f}")
        Text("Z: ${accelValues.getOrNull(2) ?: 0f}")

        Spacer(Modifier.height(16.dp))

        Text("Giroscopio", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text("X: ${gyroValues.getOrNull(0) ?: 0f}")
        Text("Y: ${gyroValues.getOrNull(1) ?: 0f}")
        Text("Z: ${gyroValues.getOrNull(2) ?: 0f}")

        Spacer(Modifier.height(16.dp))

        Text("Sensor de luz (lux)", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text("${lightValue}")
    }
}

