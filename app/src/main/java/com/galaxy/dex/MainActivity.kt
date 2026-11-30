
package com.galaxy.dex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF10131B)
private val Glass = Color(0xFF252D3D)
private val Accent = Color(0xFF91B9FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GalaxyDeXApp()
        }
    }
}

@Composable
fun GalaxyDeXApp() {
    var showStartNow by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF202B40),
                        Background,
                        Color(0xFF090B10)
                    )
                )
            )
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            Text(
                "GALAXY DeX",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "A powerful desktop experience",
                color = Color.LightGray,
                fontSize = 14.sp
            )

            if (showStartNow) {
                StartNowScreen(
                    onBack = { showStartNow = false }
                )
            } else {
                SavedDevicesScreen(
                    onConnect = { showStartNow = true }
                )
            }
        }
    }
}

@Composable
fun SavedDevicesScreen(onConnect: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Saved Devices",
                color = Color.White,
                fontSize = 21.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text("1 Paired", color = Color(0xFF75D9A6))
        }

        GlassCard {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text("🖥️", fontSize = 34.sp)

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "My Dell Computer",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Previously connected",
                        color = Color.LightGray,
                        fontSize = 12.sp
                    )
                    Text(
                        "● Paired device",
                        color = Color(0xFF75D9A6),
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = onConnect,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF405779)
                ),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Connect with this")
            }
        }

        Text(
            "USB / Wireless connection",
            color = Color.LightGray,
            fontSize = 13.sp
        )
    }
}

@Composable
fun StartNowScreen(onBack: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        TextButton(onClick = onBack) {
            Text("← Back", color = Accent)
        }

        Text(
            "Connect to My Dell",
            color = Color.White,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )

        GlassCard {
            DetailRow("Device", "My Dell Computer")
            DetailRow("Connection", "USB / Wireless")
            DetailRow("Mode", "Galaxy DeX Desktop")
        }

        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF267B58)
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("Start Now")
        }

        Text(
            "Desktop Receiver setup will be added later.",
            color = Color.LightGray,
            fontSize = 12.sp
        )
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 9.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = Color.LightGray, fontSize = 13.sp)
        Text(value, color = Color.White, fontSize = 13.sp)
    }
}

@Composable
fun GlassCard(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                Color.White.copy(alpha = 0.14f),
                RoundedCornerShape(22.dp)
            )
            .background(
                Glass.copy(alpha = 0.78f),
                RoundedCornerShape(22.dp)
            )
            .padding(18.dp),
        content = content
    )
}
