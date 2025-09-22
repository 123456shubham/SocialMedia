package org.example.socialmedia.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.example.socialmedia.components.CommonTextView
import org.example.socialmedia.components.TitleMedium
import org.example.socialmedia.components.TitleSmall
import org.example.socialmedia.model.ChatItem
import org.example.socialmedia.ui.theme.DarkBlue
import org.example.socialmedia.ui.theme.white
import org.jetbrains.compose.resources.painterResource
import socialmedia.composeapp.generated.resources.Res
import socialmedia.composeapp.generated.resources.dots
import socialmedia.composeapp.generated.resources.girl
import socialmedia.composeapp.generated.resources.kalash
import socialmedia.composeapp.generated.resources.meta
import socialmedia.composeapp.generated.resources.plus
import socialmedia.composeapp.generated.resources.search
import socialmedia.composeapp.generated.resources.user

object ChatScreen : Screen {

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val chats = listOf(
            ChatItem("John", "Hey, how are you?", "8:41 AM", Res.drawable.girl),
            ChatItem("Emma", "Let’s meet tomorrow.", "9:15 AM", Res.drawable.kalash),
            ChatItem("David", "Got it, thanks!", "10:05 AM", Res.drawable.girl),
            ChatItem("Sophia", "See you soon.", "11:22 AM", Res.drawable.kalash),
        )

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Social Media", fontWeight = FontWeight.Bold, color = Color.White) },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFF0D47A1) // WhatsApp green
                    ),
                    actions = {
                        IconButton(onClick = { /* Search */ }) {
//                            Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.White)
                            Image(painterResource(Res.drawable.search),
                                contentDescription = "Search",
                                modifier = Modifier.size(24.dp),
                                // change colour
                                colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(Color.White)
                            )
                        }
                        IconButton(onClick = { /* Menu */ }) {
                            Image(painterResource(Res.drawable.dots),
                                contentDescription = "Search",
                                modifier = Modifier.size(24.dp),
                                // change colour
                                colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(Color.White)
                            )                        }
                    }
                )
            },
            floatingActionButton = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.End,
                    modifier = Modifier.padding(bottom = 50.dp, end = 4.dp) // adjust spacing
                ) {
                    FloatingActionButton(
                        onClick = { /* First action */ },
                        containerColor = Color(0xFF0D47A1)
                    ) {
                        Image(
                            painter = painterResource(Res.drawable.plus), // first FAB icon
                            contentDescription = "Call",
                            modifier = Modifier.size(24.dp),
                            colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(Color.White)
                        )
                    }

                    FloatingActionButton(
                        onClick = { /* Second action */ },
                        containerColor = Color(0xFF0D47A1)
                    ) {
                        Image(
                            painter = painterResource(Res.drawable.meta), // second FAB icon
                            contentDescription = "New Chat",
                            modifier = Modifier.size(24.dp),
                            colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(Color.White)
                        )
                    }
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
                    .padding(padding)
            ) {
                items(chats.size) { chat ->
                    ChatScreenUI(chats[chat])
//                    Divider(color = Color(0xFFECECEC), thickness = 1.dp)
                }
            }
        }
    }
@Composable
fun ChatScreenUI(chat: ChatItem) {
    val navigator= LocalNavigator.currentOrThrow
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp).clickable{navigator.push(MessageScreen)},
        verticalAlignment = Alignment.CenterVertically

    ) {
        // Profile Picture
        Image(
            painter = painterResource(chat.profilePic),
            contentDescription = "Profile",
            modifier = Modifier
                .size(50.dp)
                .background(Color.White, CircleShape)
                .padding(5.dp) ,
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(12.dp))

        // Name + Last Message
        Column(modifier = Modifier.weight(1f)) {
            TitleMedium(
                text = chat.name,
            )
            Text(
                text = chat.lastMessage,
                fontSize = 14.sp,
                color = Color.Gray,
                maxLines = 1
            )
        }

        // Time
        Text(
            text = chat.time,
            fontSize = 12.sp,
            color = Color.Gray
        )
    }
}
}