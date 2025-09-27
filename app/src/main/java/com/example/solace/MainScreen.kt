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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun MainScreen(onFabClick: () -> Unit = {}) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEFF2F7))
    ) {
        Image(
            painter = painterResource(id = R.drawable.bgg), // replace with your background
            contentDescription = null,
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.FillWidth
        )


        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = 250.dp)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Streak Card
            StreakCard(
                modifier = Modifier.fillMaxWidth()
            )

            OptionsCard()

            ChatWithMaitriCard()
        }

        // Floating astronaut image
        Image(
            painter = painterResource(id = R.drawable.astro),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = (-40).dp, y = 90.dp)
                .size(200.dp)
        )

        FloatingMaitriButton(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp),
            onClick = onFabClick
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreakCard(
    modifier: Modifier = Modifier,
    streakDays: Int = 5,
    totalDays: Int = 7,
    daysChecked: List<Boolean> = listOf(true, true, true, true, false, false, false)
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        // Card content
        Card(
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .background(Color.White)
                    .padding(16.dp)
            ) {
                // Top Row (without rocket now)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.fire),
                        contentDescription = "Streak Icon",
                        tint = null,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "$streakDays days streak!",
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = Color(0xFF6D66A0),
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Text(
                            text = "Be Ready to unlock Next hat!",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = Color.Gray
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Days Row
                Row(
                    horizontalArrangement = Arrangement.Start,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val days = listOf("M", "T", "W", "T", "F", "S", "S")
                    days.forEachIndexed { index, day ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(horizontal = 4.dp)
                        ) {
                            Text(
                                text = day,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.Black
                                )
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            if (daysChecked[index]) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "Checked",
                                    tint = Color(0xFF4637AA),
                                    modifier = Modifier
                                        .size(28.dp)
                                        .background(
                                            color = Color(0xFFFFBC50),
                                            shape = CircleShape
                                        )
                                        .padding(4.dp)
                                )
                            } else {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .background(
                                            Color.LightGray.copy(alpha = 0.3f),
                                            CircleShape
                                        )
                                )
                            }
                        }
                    }
                }
            }
        }

        // Rocket icon OVERLAY (top-right corner)
        Icon(
            painter = painterResource(id = R.drawable.rocket),
            contentDescription = "Hat Icon",
            tint = Color.Unspecified,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(y = (-20).dp)
                .size(100.dp)
        )
    }
}

@Composable
fun OptionItem(
    icon: Painter,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    iconTint: Color = Color.Unspecified,
    onClick: () -> Unit = {}
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp, horizontal = 16.dp)
            .clickable { onClick() }
    ) {
        // Leading Icon
        Icon(
            painter = icon,
            contentDescription = title,
            tint = iconTint,
            modifier = Modifier
                .size(32.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        // Title & Subtitle
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = Color(0xFFA8A8A8)
                )
            )
        }

        // Trailing Arrow
        Icon(
            painter = painterResource(R.drawable.next),
            contentDescription = "Arrow",
            tint = Color.Gray
        )
    }
}

@Composable
fun OptionsCard() {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            OptionItem(
                icon = painterResource(id = R.drawable.record), // replace with your asset
                title = "Record Vlog",
                subtitle = "Share your daily experiences",
                iconTint = Color(0xFFFFB84D)
            )

            OptionItem(
                icon = painterResource(id = R.drawable.meditation), // replace with your asset
                title = "Start Meditation",
                subtitle = "Find your inner peace",
                iconTint = Color(0xFF7A5CF3)
            )
        }
    }
}

@Composable
fun ChatWithMaitriCard() {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Chat With Maitri",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Your chat companion is here",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = Color.Gray
                    )
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = { /* Handle button click */ },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFFC85C) // Orange/yellow color
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "Ask Now",
                        color = Color(0xFF4C3AFF),
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        painter = painterResource(R.drawable.arrow_frwrd),
                        contentDescription = "Arrow",
                        tint = Color(0xFF4C3AFF)
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Astronaut Image
            Image(
                painter = painterResource(id = R.drawable.astro2), // Replace with your drawable
                contentDescription = "Astronaut",
                modifier = Modifier
                    .size(100.dp)
                    .align(Alignment.CenterVertically)
            )
        }
    }
}

@Composable
fun FloatingMaitriButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .size(64.dp)
            .background(
                brush = androidx.compose.ui.graphics.Brush.radialGradient(
                    colors = listOf(Color(0xFFFFC85C), Color(0xFFFFA726)),
                    center = androidx.compose.ui.geometry.Offset(20f, 20f),
                    radius = 60f
                ),
                shape = CircleShape
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(id = R.drawable.robot), // 👈 your icon image
            contentDescription = "Chat",
            tint = Color.Black,
            modifier = Modifier.size(28.dp)
        )
    }
}

