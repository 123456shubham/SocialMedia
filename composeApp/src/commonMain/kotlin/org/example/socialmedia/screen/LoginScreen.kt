package org.example.socialmedia.screen

import androidx.compose.animation.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.example.socialmedia.components.*
import org.example.socialmedia.ui.theme.DarkBlue
 import org.example.socialmedia.ui.theme.white
import org.jetbrains.compose.resources.painterResource
import socialmedia.composeapp.generated.resources.Res
import socialmedia.composeapp.generated.resources.cancel
import socialmedia.composeapp.generated.resources.telephone

// ---------------------------
// Screen Entry
// ---------------------------
object LoginScreen : Screen {
    @Composable
    override fun Content() {
        Box(modifier = Modifier.fillMaxSize()) {
            LoginScreenUI()

        }
    }
}

// ---------------------------
// Login Screen
// ---------------------------
@Composable
fun LoginScreenUI() {

    var mobileNumber by rememberSaveable { mutableStateOf("") }
    var showOTP by remember { mutableStateOf(false) }

    var otp by rememberSaveable { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize().background(white)) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TitleLarge("Social Media")

            Spacer_28dp()
            Spacer_28dp()

            TitleMedium("Enter Phone Number to continue")

            Spacer_10dp()

            CustomOutlinedTextField(
                value = mobileNumber,
                onValueChange = { newValue ->
                    // Accept only digits and max 10 characters
                    if (newValue.length <= 10 && newValue.all { it.isDigit() }) {
                        mobileNumber = newValue
                    }
                },
                label = "Mobile Number",
                leadingIcon = Res.drawable.telephone,
                keyboardType = KeyboardType.Number
            )

            Spacer_20dp()

            AppButton(
                "Send OTP",
                onClick = { showOTP = true },
                modifier = Modifier.fillMaxWidth()
            )
        }

        // OTP BottomSheet with scrim + animation
        if (showOTP) {
            OpenBottomSheetOTP(
                phoneNumber = mobileNumber,
                onDismiss = { showOTP = false }
            )
        }
    }
}

// ---------------------------
// OTP BottomSheet
// ---------------------------
@Composable
fun OpenBottomSheetOTP(

    phoneNumber: String,
    onDismiss: () -> Unit,


    ) {
    var otp by rememberSaveable { mutableStateOf("") }
    val navigator= LocalNavigator.currentOrThrow
    Box(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding()
            .background(Color.Black.copy(alpha = 0.4f)) // scrim background
            .clickable(
                onClick = { onDismiss() },
                indication = null,
                interactionSource = remember { MutableInteractionSource() })
    ) {
        AnimatedVisibility(
            visible = true,
            enter = slideInVertically(
                initialOffsetY = { fullHeight -> fullHeight }, // from bottom
            ) + fadeIn(),
            exit = slideOutVertically(
                targetOffsetY = { fullHeight -> fullHeight } // to bottom
            ) + fadeOut(),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
                    .background(white)
                    .padding(16.dp),
                colors = CardDefaults.cardColors(white),
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    // Top handle + cancel
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.weight(1f),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .width(50.dp)
                                    .height(5.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(DarkBlue)
                            )
                        }

                        Image(
                            painter = painterResource(Res.drawable.cancel),
                            contentDescription = "Cancel",
                            modifier = Modifier
                                .size(30.dp)
                                .clickable { onDismiss() }
                                .padding(end = 8.dp)
                        )
                    }

                    Spacer_20dp()
                    TitleMedium("Verify OTP")
                    Spacer_20dp()
                    TitleSmall("Send OTP to $phoneNumber", modifier = Modifier.fillMaxWidth())
                    Spacer_20dp()

                    OtpView(
                        modifier = Modifier
                            .padding(20.dp)
                            .align(Alignment.CenterHorizontally),
                        otpText = otp,
                        charColor = Color.Black,
                        charBackground = Color.Transparent,
                        charSize = 20.sp,
                        otpCount = 4,
                        onOtpTextChange = { otp = it }
                    )

                    Spacer_20dp()

                    AppButton(
                        "Verify OTP",
                        onClick = {
                            if (otp.length == 4) {
                                // ✅ Trigger OTP verification API
                                navigator.push(RegisterScreen(phoneNumber))
                                onDismiss()

                            } else {
                                // ❌ Show error
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )


                }
            }

        }
    }
}
