package org.example.socialmedia.model

import org.jetbrains.compose.resources.DrawableResource

data class ChatItem(
    val name: String,
    val lastMessage: String,
    val time: String,
    val profilePic: DrawableResource // drawable resource
)
