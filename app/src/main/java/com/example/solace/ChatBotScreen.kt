package com.example.solace

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Message(
    val text: String,
    val isUser: Boolean
)

@Composable
fun ChatBubble(message: Message) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 8.dp)
            .background(Color.Transparent),
        horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Top
    ) {
        // Show bot icon only for bot messages
        if (!message.isUser) {
            Box(
                modifier = Modifier
                    .size(32.dp) // circle size
                    .clip(CircleShape)
                    .background(Color.White) // white circle background
                    .padding(6.dp) // inner padding for icon
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.robot), // your bot drawable
                    contentDescription = "Bot Icon",
                    tint = Color.Black, // or keep original if PNG
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.width(6.dp)) // space between icon & bubble
        }

        Text(
            text = message.text,
            color = if (message.isUser) Color.White else Color.Black,
            modifier = Modifier
                .widthIn(max = 280.dp)
                .background(
                    color = if (message.isUser) Color(0xFF2D2B45) else Color.White,
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(12.dp)
        )
    }
}


@Composable
fun ChatScreen(messages: List<Message>, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFEFF2F7)) // light gray background
            .padding(horizontal = 8.dp, vertical = 8.dp)
    ) {
        items(messages) { msg ->
            ChatBubble(message = msg)
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatPage(messages: List<Message>, onBackClick: () -> Unit) {
    var inputMessages by remember { mutableStateOf(messages) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEFF2F7)) // chat screen bg
    ) {
        // TopBar
        ChatTopBar(onBackClick)

        // Messages + InputBox
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            // Messages list takes all remaining space
            ChatScreen(
                messages = inputMessages,
                modifier = Modifier.weight(1f)
            )

            // Input bar pinned at bottom
            ChatInputBar(
                onSend = { text ->
                    inputMessages = inputMessages + Message(text, true)
                }
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatTopBar(onBackClick: () -> Unit) {
    CenterAlignedTopAppBar(
        title = {
            Text(text = "Maitri")
        },
        navigationIcon = {
            IconButton(onClick = { onBackClick() }) {
                Icon(
                    painter = painterResource(id = R.drawable.back_btn), // your back arrow icon
                    contentDescription = "Back"
                )
            }
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = Color.White,
            titleContentColor = Color.Black,
            navigationIconContentColor = Color.Black
        )
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatInputBar(
    onSend: (String) -> Unit
) {
    var inputText by remember { mutableStateOf("") }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Transparent)
            .padding(8.dp)
    ) {
        // Left Yellow Attach Button
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(
                    color = Color(0xFFFFC107), // Yellow
                    shape = CircleShape
                )
                .clickable { /* TODO: Handle attach click */ },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(R.drawable.attach),
                contentDescription = "Attach",
                tint = Color.Black,
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(Modifier.width(8.dp))

        // Input box with mic/send button inside
        Row(
            modifier = Modifier
                .weight(1f)
                .background(color = Color.White, shape = RoundedCornerShape(24.dp))
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BasicTextField(
                value = inputText,
                onValueChange = { inputText = it },
                modifier = Modifier.weight(1f),
                decorationBox = { innerTextField ->
                    if (inputText.isEmpty()) {
                        Text(
                            text = "Type anything",
                            color = Color.Gray,
                            fontSize = 16.sp
                        )
                    }
                    innerTextField()
                }
            )

            // Grey circular mic/send button
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(Color(0xFFF0F0F0), CircleShape)
                    .clickable {
                        if (inputText.isNotBlank()) {
                            onSend(inputText)
                            inputText = ""
                        } else {
                            // TODO: Handle mic click
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = if (inputText.isNotBlank())
                        painterResource(R.drawable.send)
                    else
                        painterResource(R.drawable.voice),
                    contentDescription = if (inputText.isNotBlank()) "Send" else "Mic",
                    tint = Color.Black,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SendOrMicButton(
    inputText: String,
    onSend: () -> Unit,
    onMic: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clickable {
                if (inputText.isNotBlank()) onSend() else onMic()
            },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = if (inputText.isNotBlank())
                painterResource(R.drawable.voice)
            else
                painterResource(R.drawable.send),
            contentDescription = if (inputText.isNotBlank()) "Send" else "Mic",
            tint = null,
            modifier = Modifier.size(22.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ChatPreview() {
    val sampleMessages = listOf(
        Message("Brown spots are appearing on my paddy leaves. Is this a disease? What should I do?", true),
        Message("Brown spots are appearing on my paddy leaves. Is this a disease? What should I do?", false)
    )

    ChatPage(messages = sampleMessages, onBackClick = {})
}

