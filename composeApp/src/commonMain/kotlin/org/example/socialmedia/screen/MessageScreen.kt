package org.example.socialmedia.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import kotlinx.coroutines.launch
import org.example.socialmedia.HideBottomBar
import org.example.socialmedia.model.Message
import org.example.socialmedia.model.MessageStatus
import org.jetbrains.compose.resources.painterResource
import socialmedia.composeapp.generated.resources.Res
import socialmedia.composeapp.generated.resources.girl
import kotlin.time.Duration.Companion.milliseconds

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*

import androidx.compose.runtime.*
import androidx.compose.ui.layout.ContentScale

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import kotlinx.coroutines.launch
import socialmedia.composeapp.generated.resources.left
import socialmedia.composeapp.generated.resources.send_msg
import socialmedia.composeapp.generated.resources.telephone
import socialmedia.composeapp.generated.resources.vediocall

object MessageScreen : Screen, HideBottomBar {
    @Composable
    override fun Content() {
        val sampleMessages = listOf(
            Message("Hello!", true, status = MessageStatus.SENT),
            Message("Hi there!", false, profileRes = Res.drawable.girl),
            Message("How are you?", true, status = MessageStatus.DELIVERED),
            Message("I'm good, thanks!", false, profileRes = Res.drawable.girl),
            Message("Great!", true, status = MessageStatus.SEEN)
        )
        ChatScreenWithInput(initialMessages = sampleMessages)
    }
}


@Composable
fun ChatScreenWithInput(initialMessages: List<Message>) {
    var messages by remember { mutableStateOf(initialMessages.toMutableList()) }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    val navigator= LocalNavigator.currentOrThrow
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Back button
            Image(
                painter = painterResource(Res.drawable.left),
                contentDescription = "Back Btn",
                modifier = Modifier.size(24.dp).clickable{navigator.pop()}
            )

            // Profile image
            Image(
                painter = painterResource(Res.drawable.girl),
                contentDescription = "User Profile",
                modifier = Modifier
                    .padding(start = 10.dp)
                    .size(40.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            // Name & status text (optional)
            Column(modifier = Modifier.padding(start = 10.dp)) {
                Text("User Name", style = MaterialTheme.typography.bodyLarge)
                Text("online", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }

            Spacer(modifier = Modifier.weight(1f))

            // Call button
            IconButton(onClick = { /* TODO: Handle call click */ }) {
                Icon(
                    painter = painterResource(Res.drawable.telephone), // add your call icon
                    contentDescription = "Call",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
            }

            // Video call button
            IconButton(onClick = { /* TODO: Handle video call click */ }) {
                Icon(
                    painter = painterResource(Res.drawable.vediocall), // add your video icon
                    contentDescription = "Video Call",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)

                )
            }
        }


        // Chat messages
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            state = listState
        ) {
            items(messages) { message ->
                if (message.isSentByMe) {
                    RightMessageScreen(message).Content()
                } else {
                    LeftMessageScreen(message).Content()
                }
            }
        }

        // Auto-scroll to latest message
        LaunchedEffect(messages.size) {
            scope.launch {
                listState.animateScrollToItem(messages.size - 1)
            }
        }

        // Input bar
        MessageInputBar { newMessage ->
            messages.add(
                Message(
                    text = newMessage,
                    isSentByMe = true,
                    status = MessageStatus.SENT
                )
            )
        }
    }
}

@Composable
fun MessageInputBar(onSend: (String) -> Unit) {
    var text by remember { mutableStateOf("") }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextField(
            value = text,
            onValueChange = { text = it },
            placeholder = { Text("Type a message") },
            modifier = Modifier.weight(1f),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color(0xFFF0F0F0),
                unfocusedContainerColor = Color(0xFFF0F0F0),
                disabledContainerColor = Color(0xFFF0F0F0),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            shape = CircleShape,
            singleLine = true
        )

        Spacer(modifier = Modifier.width(8.dp))

        IconButton(
            onClick = {
                if (text.isNotBlank()) {
                    onSend(text.trim())
                    text = ""
                }
            },
            modifier = Modifier
                .size(48.dp)
                .background(Color(0xFF2B90D9), CircleShape)
        ) {
            Image(
                painterResource(Res.drawable.send_msg),
                contentDescription = "Send",
                colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(Color.White),
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

