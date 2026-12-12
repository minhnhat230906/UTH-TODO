package com.example.uthtodo.ui.screens.home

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Task
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.uthtodo.data.model.Task
import com.example.uthtodo.ui.viewmodel.HomeViewModel
import kotlin.math.roundToInt

private val PrimaryBlue = Color(0xFF2878F0)
private val BackgroundColor = Color(0xFFF5F7FB)
private val TextDark = Color(0xFF202A38)
private val TextGray = Color(0xFF8A94A6)
private val Green = Color(0xFF20B879)

@Composable
fun HomeScreen(
    onOpenProfile: () -> Unit = {},
    onOpenTasks: () -> Unit = {},
    onOpenNotifications: () -> Unit = {},
    homeViewModel: HomeViewModel = viewModel()
) {
    val tasks = homeViewModel.tasks
    val completedCount = homeViewModel.completedCount
    val totalCount = homeViewModel.totalCount
    val progress = homeViewModel.progress

    Scaffold(
        containerColor = BackgroundColor,
        bottomBar = {
            HomeBottomBar(
                onHomeClick = {},
                onTasksClick = onOpenTasks,
                onNotificationsClick = onOpenNotifications,
                onProfileClick = onOpenProfile
            )
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(12.dp))

                HomeHeader(
                    onNotificationClick = onOpenNotifications
                )
            }

            item {
                ProgressCard(
                    completedCount = completedCount,
                    totalCount = totalCount,
                    progress = progress
                )
            }

            item {
                CategorySection(
                    studyCount = homeViewModel.getRemainingTasks("Học tập"),
                    lifeCount = homeViewModel.getRemainingTasks("Cuộc sống")
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Công việc của tôi",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )

                    Text(
                        text = "Xem tất cả",
                        color = PrimaryBlue,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.clickable {
                            onOpenTasks()
                        }
                    )
                }
            }

            if (tasks.isEmpty()) {
                item {
                    Text(
                        text = "Chưa có công việc nào.",
                        color = TextGray,
                        modifier = Modifier.padding(vertical = 20.dp)
                    )
                }
            } else {
                items(tasks.take(4), key = { it.id }) { task ->
                    TaskRow(
                        task = task,
                        onClick = {
                            homeViewModel.toggleTask(task.id)
                        }
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun HomeHeader(
    onNotificationClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "Xin chào 👋",
                color = TextGray,
                fontSize = 14.sp
            )

            Text(
                text = "Chào UTH!",
                color = TextDark,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Hãy hoàn thành mục tiêu hôm nay nhé!",
                color = TextGray,
                fontSize = 12.sp
            )
        }

        Surface(
            modifier = Modifier
                .size(46.dp)
                .clickable { onNotificationClick() },
            shape = CircleShape,
            color = Color.White,
            shadowElevation = 2.dp
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Thông báo",
                    tint = PrimaryBlue
                )
            }
        }
    }
}

@Composable
private fun ProgressCard(
    completedCount: Int,
    totalCount: Int,
    progress: Float
) {
    val percentage = (progress * 100).roundToInt()

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = PrimaryBlue
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "Tiến độ hôm nay",
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "$percentage%",
                        color = Color.White,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "$completedCount/$totalCount công việc hoàn thành",
                        color = Color.White.copy(alpha = 0.85f),
                        fontSize = 13.sp
                    )
                }

                CircularProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.size(65.dp),
                    color = Color.White,
                    trackColor = Color.White.copy(alpha = 0.25f),
                    strokeWidth = 7.dp
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp),
                color = Color.White,
                trackColor = Color.White.copy(alpha = 0.25f)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = when {
                    percentage == 100 -> "Tuyệt vời! Bạn đã hoàn thành tất cả."
                    percentage == 0 -> "Hãy bắt đầu hoàn thành công việc nhé!"
                    else -> "Tiếp tục cố gắng để hoàn thành mục tiêu!"
                },
                color = Color.White,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
private fun CategorySection(
    studyCount: Int,
    lifeCount: Int
) {
    Column {
        Text(
            text = "Danh mục",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            color = TextDark
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CategoryCard(
                title = "Học tập",
                count = studyCount,
                background = Color(0xFFEAF1FF),
                modifier = Modifier.weight(1f)
            )

            CategoryCard(
                title = "Cuộc sống",
                count = lifeCount,
                background = Color(0xFFE8F8F0),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun CategoryCard(
    title: String,
    count: Int,
    background: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = background
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                color = TextDark,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "$count công việc còn lại",
                color = TextGray,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
private fun TaskRow(
    task: Task,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(27.dp),
                shape = RoundedCornerShape(8.dp),
                color = if (task.done) Green else Color.White,
                border = if (!task.done) {
                    androidx.compose.foundation.BorderStroke(
                        1.dp,
                        TextGray
                    )
                } else null
            ) {
                Box(contentAlignment = Alignment.Center) {
                    if (task.done) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Đã hoàn thành",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 12.dp)
            ) {
                Text(
                    text = task.title,
                    color = if (task.done) TextGray else TextDark,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "${task.category} • ${task.time}",
                    color = TextGray,
                    fontSize = 12.sp
                )
            }

            Text(
                text = if (task.done) "Hoàn thành" else "Chưa xong",
                color = if (task.done) Green else PrimaryBlue,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun HomeBottomBar(
    onHomeClick: () -> Unit,
    onTasksClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    Surface(
        color = Color.White,
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomItem(
                icon = Icons.Default.Home,
                label = "Trang chủ",
                selected = true,
                onClick = onHomeClick
            )

            BottomItem(
                icon = Icons.Default.Task,
                label = "Công việc",
                selected = false,
                onClick = onTasksClick
            )

            BottomItem(
                icon = Icons.Default.Notifications,
                label = "Thông báo",
                selected = false,
                onClick = onNotificationsClick
            )

            BottomItem(
                icon = Icons.Default.Person,
                label = "Cá nhân",
                selected = false,
                onClick = onProfileClick
            )
        }
    }
}

@Composable
private fun BottomItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier.clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (selected) PrimaryBlue else TextGray,
            modifier = Modifier.size(22.dp)
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = label,
            color = if (selected) PrimaryBlue else TextGray,
            fontSize = 11.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
        )
    }
}