package org.example.socialmedia.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.example.socialmedia.bottomNavigation.AppBottomBar
import org.example.socialmedia.bottomNavigation.BottomTabs
import org.example.socialmedia.components.AppButton
import org.example.socialmedia.components.CommonTextView
import org.example.socialmedia.components.CustomOutlinedTextField
import org.example.socialmedia.components.Spacer_10dp
import org.example.socialmedia.components.Spacer_20dp
import org.example.socialmedia.ui.theme.white
import org.jetbrains.compose.resources.painterResource
import socialmedia.composeapp.generated.resources.Res
import socialmedia.composeapp.generated.resources.camera
import socialmedia.composeapp.generated.resources.cancel
import socialmedia.composeapp.generated.resources.user

data class RegisterScreen(val phoneNumber: String) : Screen{
    @Composable
    override fun Content() {

        RegisterScreenUI(phoneNumber)

    }


}
@Composable
fun RegisterScreenUI(mobile: String) {
    val navigator= LocalNavigator.currentOrThrow
    var profileImage by remember { mutableStateOf<ImageBitmap?>(null) }
    var showCamera by remember { mutableStateOf(false) }
    var name by rememberSaveable{mutableStateOf("")}
    var phone by rememberSaveable { mutableStateOf(mobile) }

    Box(modifier = Modifier.fillMaxSize().background(white)){
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Profile image with camera icon
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .background(white)
                    .align(Alignment.CenterHorizontally)
                    .clickable { showCamera = true }
            ) {
                Card(
                    shape = CircleShape,
                    elevation = CardDefaults.cardElevation(3.dp),
                    colors = CardDefaults.cardColors(contentColor = white),
                    modifier = Modifier.fillMaxSize()
                ) {
                    if (profileImage != null) {
                        Image(
                            bitmap = profileImage!!,
                            contentDescription = "Profile Image",
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape) // clip image to circle
                        )
                    } else {
                        Image(
                            painterResource(Res.drawable.user),
                            contentDescription = "Placeholder",
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }

                // Camera icon overlay at bottom center
                Image(
                    painterResource(Res.drawable.camera),
                    contentDescription = null,
                    modifier = Modifier
                        .size(24.dp)
                        .align(Alignment.BottomCenter)
                )
            }

            Spacer_20dp()
            CustomOutlinedTextField(value = name, onValueChange = { name=it }, label = "Enter Name")
            Spacer_20dp()
            CustomOutlinedTextField(value = phone, onValueChange = { phone=it }, label = "Enter phone Number", isEnabled = false)
            Spacer_20dp()

            AppButton(text = "Continue", onClick = { navigator.push(BottomTabs) })

        }
    }
}

