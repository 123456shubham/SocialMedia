package org.example.socialmedia.screen

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.socialmedia.model.LiveStream
import org.jetbrains.compose.resources.painterResource
import socialmedia.composeapp.generated.resources.Res
import socialmedia.composeapp.generated.resources.girl
import socialmedia.composeapp.generated.resources.user

import androidx.compose.foundation.ExperimentalFoundationApi

import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid

import androidx.compose.ui.layout.ContentScale

object LiveStreamScreen : Screen {

    @Composable
    override fun Content() {
        LiveStreamingListScreen()
    }
}






@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun LiveStreamingListScreen() {
    val liveStories = listOf(
        LiveStream("John", "", "", Res.drawable.girl, Res.drawable.user, true),
        LiveStream("Emma", "", "", Res.drawable.girl, Res.drawable.user, true),
        LiveStream("David", "", "", Res.drawable.girl, Res.drawable.user, false),
        LiveStream("Sophia", "", "", Res.drawable.girl, Res.drawable.user, true),
    )

    val streams = listOf(
        LiveStream("John Doe", "Playing PUBG Mobile 🎮", "2.4K watching", Res.drawable.girl, Res.drawable.girl, true),
        LiveStream("Emma", "Cooking Live 🍳", "1.1K watching", Res.drawable.girl, Res.drawable.girl, true),
        LiveStream("David", "Music Jam Session 🎵", "850 watching", Res.drawable.girl, Res.drawable.girl, true),
        LiveStream("Sophia", "Travel Vlog 🌍", "3.5K watching", Res.drawable.girl, Res.drawable.girl, true),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Live Streams", fontWeight = FontWeight.Bold, color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF0D47A1))
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(padding)
        ) {
            // --- Top stories row (still horizontal) ---
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(liveStories) { story ->
                    LiveStoryItem(story)
                }
            }

            // --- Live Streams Grid ---
            LazyVerticalGrid(
                columns = GridCells.Fixed(2), // 2 columns grid
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(streams.size) { index ->
                    LiveStreamGridItem(streams[index])
                }
            }
        }
    }
}

@Composable
fun LiveStreamGridItem(stream: LiveStream) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column {
            // Thumbnail
            Box(modifier = Modifier.fillMaxWidth()) {
                Image(
                    painter = painterResource(stream.thumbnail),
                    contentDescription = "Thumbnail",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp),
                    contentScale = ContentScale.Crop

                )

                if (stream.isLive) {
                    Text(
                        "LIVE",
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(6.dp)
                            .background(Color.Red, RoundedCornerShape(4.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }

                Text(
                    text = stream.viewers,
                    color = Color.White,
                    fontSize = 10.sp,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(6.dp)
                        .background(Color.Black.copy(alpha = 0.6f),
                            RoundedCornerShape(4.dp))
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                )
            }

            // Streamer info
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(stream.profilePic),
                    contentDescription = "Profile",
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(Color.White),
                    contentScale = ContentScale.Crop

                )

                Spacer(modifier = Modifier.width(6.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(stream.streamerName, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Text(stream.title, fontSize = 12.sp, color = Color.Gray, maxLines = 1)
                }
            }
        }
    }
}

 @Composable
 fun LiveStoryItem(story: LiveStream) {
     Column(horizontalAlignment = Alignment.CenterHorizontally) {
         Box(contentAlignment = Alignment.BottomCenter) {
             Image( painter = painterResource( story.thumbnail), contentDescription = "Story",
                 modifier = Modifier .
                 size(70.dp)
                     .clip(CircleShape)
                     .background(Color.White),
                 contentScale = ContentScale.Crop

             )
             if (story.isLive) {
                 Text( "LIVE",
                 color = Color.White,
                     fontSize = 10.sp,
                     fontWeight = FontWeight.Bold,
                     modifier = Modifier
                         .background(Color.Red, RoundedCornerShape(4.dp))
                         .padding(horizontal = 4.dp,
                             vertical = 2.dp) )
             }
         }
    Spacer(modifier = Modifier.height(4.dp))
    Text(story.streamerName, fontSize = 12.sp, color = Color.Black, maxLines = 1)
     }
 }