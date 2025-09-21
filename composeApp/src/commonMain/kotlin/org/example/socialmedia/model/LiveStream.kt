package org.example.socialmedia.model

import org.jetbrains.compose.resources.DrawableResource

data class LiveStream(
    val streamerName: String,
    val title: String,
    val viewers: String,
    val thumbnail: DrawableResource,
    val profilePic: DrawableResource,
    val isLive: Boolean = false
)
