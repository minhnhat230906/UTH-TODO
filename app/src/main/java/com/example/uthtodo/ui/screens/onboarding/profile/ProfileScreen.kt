
package com.example.uthtodo.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ProfileBlue = Color(0xFF315CEB)
private val ProfileText = Color(0xFF20243A)
private val ProfileMuted = Color(0xFF858A9B)
private val ProfileBackground = Color(0xFFF7F8FC)

@Composable
fun ProfileScreen(
    onBack: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    Scaffold(
        containerColor = ProfileBackground,
        bottomBar = {
            Surface(
                color = Color.White,
                shadowElevation = 5.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .height(58.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Button(
                        onClick = onLogout,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp)
                            .height(42.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Color(0xFFC75B5B)
                        ),
                        shape = RoundedCornerShape(12.dp),
                        elevation = ButtonDefaults.buttonElevation(0.dp)
                    ) {
                        Text("⇥  Đăng xuất", fontSize = 12.sp)
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp)
        ) {
            Spacer(Modifier.height(18.dp))

            // Top bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick = onBack,
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        "‹  Cài đặt",
                        color = ProfileBlue,
                        fontSize = 12.sp
                    )
                }

                Spacer(Modifier.weight(1f))

                Text(
                    "Hồ sơ",
                    color = ProfileText,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )

                Spacer(Modifier.weight(1f))
                Spacer(Modifier.width(48.dp))
            }

            Spacer(Modifier.height(22.dp))

            // Avatar
            Box(
                modifier = Modifier
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(66.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE8EDFF)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "MA",
                        color = ProfileBlue,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            Text(
                "Minh Anh",
                modifier = Modifier.fillMaxWidth(),
                color = ProfileText,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )

            Spacer(Modifier.height(4.dp))

            Text(
                "minhanh@example.com",
                modifier = Modifier.fillMaxWidth(),
                color = ProfileMuted,
                fontSize = 10.sp,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )

            Spacer(Modifier.height(7.dp))

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    color = Color(0xFFE7F7EE),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text(
                        "✓  Đã liên kết tài khoản Google",
                        color = Color(0xFF26965A),
                        fontSize = 9.sp,
                        modifier = Modifier.padding(
                            horizontal = 10.dp,
                            vertical = 5.dp
                        )
                    )
                }
            }

            Spacer(Modifier.height(18.dp))

            // Statistics
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ProfileStat(
                    value = "2",
                    label = "Việc đã xong",
                    modifier = Modifier.weight(1f)
                )
                ProfileStat(
                    value = "4",
                    label = "Đang chờ",
                    modifier = Modifier.weight(1f)
                )
                ProfileStat(
                    value = "33%",
                    label = "Hoàn thành",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(19.dp))

            // Weekly activity
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(15.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier.padding(15.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Tuần này",
                            color = ProfileText,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            "Việc xong mỗi ngày",
                            color = ProfileMuted,
                            fontSize = 9.sp
                        )
                    }

                    Spacer(Modifier.height(17.dp))

                    val values = listOf(0.75f, 0.55f, 0.9f, 0.15f, 0.1f, 0.1f, 0.1f)
                    val days = listOf("T2", "T3", "T4", "T5", "T6", "T7", "CN")

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(95.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        values.forEachIndexed { index, value ->
                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Bottom
                            ) {
                                Box(
                                    modifier = Modifier
                                        .width(15.dp)
                                        .height((65 * value).dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(
                                            if (index == 1) ProfileBlue
                                            else Color(0xFFB8C8F8)
                                        )
                                )
                                Spacer(Modifier.height(7.dp))
                                Text(
                                    days[index],
                                    color = ProfileMuted,
                                    fontSize = 8.sp
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
private fun ProfileStat(
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.height(65.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                value,
                color = ProfileText,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Spacer(Modifier.height(3.dp))
            Text(
                label,
                color = ProfileMuted,
                fontSize = 8.sp
            )
        }
    }
}
