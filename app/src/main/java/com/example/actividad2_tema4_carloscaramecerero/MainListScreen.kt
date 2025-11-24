package com.example.actividad2_tema4_carloscaramecerero

import android.content.Context
import androidx.compose.ui.unit.IntOffset
import android.media.MediaPlayer
import android.view.animation.OvershootInterpolator
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.actividad2_tema4_carloscaramecerero.model.Tienda
import com.example.actividad2_tema4_carloscaramecerero.model.sampleTiendas
import kotlinx.coroutines.launch
import kotlin.math.abs

@Composable
fun MainListScreen(navController: NavHostController) {
    val tiendas = remember { sampleTiendas() }
    val context = LocalContext.current

    LazyColumn(contentPadding = PaddingValues(8.dp)) {
        items(tiendas.size) { idx ->
            val tienda = tiendas[idx]

            Spacer(Modifier.height(6.dp))

            TiendaCard(
                tienda = tienda,
                onSwipeRight = { playSound(context, R.raw.caja) },
                onSwipeLeft  = { playSound(context, R.raw.explosion) }
            )
        }
    }
}


fun playSound(context: Context, resId: Int) {
    val player = MediaPlayer.create(context, resId)
    player.setOnCompletionListener {
        it.release()
    }
    player.start()
}


@Composable
fun TiendaCard(
    tienda: Tienda,
    onSwipeRight: () -> Unit,
    onSwipeLeft: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val offsetX = remember { Animatable(0f) }
    var expanded by remember { mutableStateOf(false) }
    val OvershootEasing = Easing { fraction ->
        OvershootInterpolator(2f).getInterpolation(fraction)
    }


    // updateTransition for normal/detail mode
    val transition = updateTransition(targetState = expanded, label = "cardMode")
    val scale by transition.animateFloat(
        transitionSpec = { tween(durationMillis = 300) },
        label = "scale"
    ) { isExpanded -> if (isExpanded) 1.02f else 1.0f }
    val elevation by transition.animateDp(
        transitionSpec = { tween(durationMillis = 300) },
        label = "elevation"
    ) { isExpanded -> if (isExpanded) 12.dp else 4.dp }

    // infinite animation when oferta==true
    // infinite animation when oferta==true
    val infiniteTransition = rememberInfiniteTransition()
    val pulse by if (tienda.oferta) {
        infiniteTransition.animateFloat(
            initialValue = 0.98f,
            targetValue = 1.04f,
            animationSpec = infiniteRepeatable(
                animation = tween(900, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "pulse"
        )
    } else {
        remember { mutableStateOf(1f) }
    }


    Card(
        modifier = Modifier
            .fillMaxWidth()
            .offset { IntOffset(offsetX.value.toInt(), 0) }
            .graphicsLayer { scaleX = scale * pulse; scaleY = scale * pulse }
            .shadow(elevation)
            .pointerInput(Unit) {
                detectHorizontalDragGestures(
                    onDragEnd = {
                        // if swiped enough -> play sound and animate bounce
                        scope.launch {
                            val threshold = 150
                            if (abs(offsetX.value) > threshold) {
                                if (offsetX.value > 0) {
                                    // right swipe
                                    offsetX.animateTo(250f, animationSpec = tween(300))
                                    onSwipeRight()
                                } else {
                                    // left swipe
                                    offsetX.animateTo(-250f, animationSpec = tween(300))
                                    onSwipeLeft()
                                }
                                // bounce back
                                offsetX.animateTo(0f, animationSpec = tween(600, easing = OvershootEasing))
                            } else {
                                // small drag - return
                                offsetX.animateTo(0f, animationSpec = spring(stiffness = Spring.StiffnessMedium))
                            }
                        }
                    },
                    onHorizontalDrag = { change, dragAmount ->
                        change.consume()
                        scope.launch { offsetX.snapTo(offsetX.value + dragAmount) }
                    }
                )
            }
            .padding(8.dp),
        shape = RoundedCornerShape(12.dp),
    ) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = tienda.fotoRes),
                contentDescription = tienda.nombre,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(tienda.nombre, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(Modifier.width(8.dp))
                    if (tienda.oferta) {
                        // visual indicator
                        Box(Modifier
                            .padding(start = 6.dp)
                            .background(Color.Red, RoundedCornerShape(6.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)) {
                            Text("OFERTA", color = Color.White, fontSize = 12.sp)
                        }
                    }
                }
                Text(tienda.calle, fontSize = 14.sp)
                Text(tienda.productoPrincipal, fontSize = 14.sp, color = Color.Gray)

                Spacer(Modifier.height(6.dp))

                AnimatedVisibility(visible = expanded) {
                    Text(tienda.descripcion, modifier = Modifier.fillMaxWidth())
                }

                Spacer(Modifier.height(6.dp))

                Row {
                    Button(onClick = { expanded = !expanded }) {
                        Text(if (expanded) "Ver menos" else "Ver detalle")
                    }
                }
            }
        }
    }
}

