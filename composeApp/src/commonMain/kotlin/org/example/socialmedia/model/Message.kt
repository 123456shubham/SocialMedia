package org.example.socialmedia.model

import org.jetbrains.compose.resources.DrawableResource

enum class MessageStatus { SENT, DELIVERED, SEEN }

data class Message(
    val text: String,
    val isSentByMe: Boolean,
    val time: String = "11:00 AM",
    val profileRes: DrawableResource? = null ,// for received messages
    val status: MessageStatus = MessageStatus.SENT // only for sent messages

)
