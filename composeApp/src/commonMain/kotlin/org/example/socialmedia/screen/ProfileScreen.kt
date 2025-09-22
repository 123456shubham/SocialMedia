package org.example.socialmedia.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import kotlinx.coroutines.delay
import org.example.socialmedia.components.DiagonalLayout
import org.jetbrains.compose.resources.painterResource
import socialmedia.composeapp.generated.resources.Res
import socialmedia.composeapp.generated.resources.girl


import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import org.example.socialmedia.components.DiagonalDirection
import org.example.socialmedia.components.DiagonalPosition

object ProfileScreen : Screen {
    @Composable
    override fun Content() {
        AnimatedProfileDiagonalCardWithBg()
    }


}



@Composable
fun AnimatedProfileDiagonalCardWithBg() {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(300)
        visible = true
    }

    DiagonalLayout(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp),
        angle = 48.dp,
        position = DiagonalPosition.TOP,
        direction = DiagonalDirection.LEFT
    ) {
        // 🔹 Background image (fills entire diagonal shape)
        Image(
            painter = painterResource(Res.drawable.girl), // Android: R.drawable.girl
            contentDescription = "Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // 🔹 Overlay layer (semi-transparent tint for readability)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0x80000000)) // black overlay with alpha
                .padding(16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {

                // Profile Image animation
                AnimatedVisibility(
                    visible = visible,
                    enter = scaleIn(animationSpec = tween(600))
                ) {
                    Image(
                        painter = painterResource(Res.drawable.girl),
                        contentDescription = "Profile Image",
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(Color.White),
                        contentScale = ContentScale.Crop

                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                // Name & Phone animation
                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(animationSpec = tween(600)) +
                            slideInHorizontally(initialOffsetX = { it / 2 })
                ) {
                    Column {
                        Text(
                            text = "John Doe",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White
                        )
                        Text(
                            text = "+91 9876543210",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }
                }
            }
        }
    }
}

//@Composable
//fun ProfileScreen() {
//    DiagonalLayout(
//        modifier = Modifier
//            .fillMaxWidth()
//            .height(250.dp),
//        cut = 32.dp,
//        cutFromTop = true
//    ) {
//        // Background
//        Box(
//            modifier = Modifier
//                .fillMaxSize()
//                .background(Color(0xFF2B90D9))
//                .padding(16.dp) // spacing inside
//        ) {
//            Row(
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//                // Profile Image
//                Image(
//                    painter = painterResource(Res.drawable.girl), // replace with your image resource
//                    contentDescription = "Profile Image",
//                    modifier = Modifier
//                        .size(72.dp)
//                        .clip(CircleShape)
//                        .background(Color.White) // placeholder bg
//                )
//
//                Spacer(modifier = Modifier.width(16.dp))
//
//                // Name + Mobile Number
//                Column {
//                    Text(
//                        text = "John Doe",
//                        style = MaterialTheme.typography.titleMedium,
//                        color = Color.White
//                    )
//                    Text(
//                        text = "+91 9876543210",
//                        style = MaterialTheme.typography.bodyMedium,
//                        color = Color.White.copy(alpha = 0.85f)
//                    )
//                }
//            }
//        }
//    }
//}
