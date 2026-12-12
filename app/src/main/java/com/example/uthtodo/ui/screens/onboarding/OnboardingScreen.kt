
package com.example.uthtodo.ui.screens.onboarding

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

private val UTHBlue = Color(0xFF315CEB)
private val LightBlue = Color(0xFFEDF0FC)
private val DarkText = Color(0xFF20242D)
private val GrayText = Color(0xFF858585)

private data class OnboardingPage(
    val title: String,
    val description: String
)

private val onboardingPages = listOf(
    OnboardingPage(
        title = "Mọi việc, gọn trong một chỗ",
        description = "Ghi lại bài tập, việc nhà, lịch hẹn. Không còn quên việc nào."
    ),
    OnboardingPage(
        title = "Chia theo Học tập và Cuộc sống",
        description = "Mỗi việc có nhóm riêng, nhìn là biết hôm nay cần làm gì."
    ),
    OnboardingPage(
        title = "Nhắc đúng lúc",
        description = "Bật thông báo để UTH Todo nhắc bạn trước những việc quan trọng."
    )
)

@Composable
fun OnboardingScreen(
    onGetStarted: () -> Unit
) {
    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { onboardingPages.size }
    )

    val scope = rememberCoroutineScope()
    val currentPage = pagerState.currentPage
    val isLastPage = currentPage == onboardingPages.lastIndex

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 16.dp)
    ) {

        // HEADER: LOGO + TÊN APP + BỎ QUA
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .background(
                        UTHBlue,
                        RoundedCornerShape(8.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "✓",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Row {
                Text(
                    text = "UTH ",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )
                Text(
                    text = "Todo",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = UTHBlue
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            if (!isLastPage) {
                Text(
                    text = "Bỏ qua",
                    fontSize = 12.sp,
                    color = GrayText,
                    modifier = Modifier
                        .clickable {
                            scope.launch {
                                pagerState.animateScrollToPage(
                                    onboardingPages.lastIndex
                                )
                            }
                        }
                        .padding(8.dp)
                )
            }
        }

        // NỘI DUNG 3 TRANG
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) { page ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp)
            ) {

                // Tạo khoảng cách phía trên
                Spacer(modifier = Modifier.weight(0.55f))

                // KHUNG MINH HỌA 150 x 150
                Box(
                    modifier = Modifier
                        .size(150.dp)
                        .align(Alignment.CenterHorizontally)
                        .background(
                            LightBlue,
                            RoundedCornerShape(20.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    when (page) {
                        0 -> TaskIllustration()
                        1 -> CategoryIllustration()
                        2 -> ReminderIllustration()
                    }
                }

                Spacer(modifier = Modifier.height(42.dp))

                // TIÊU ĐỀ
                Text(
                    text = onboardingPages[page].title,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText,
                    lineHeight = 25.sp,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                // MÔ TẢ
                Text(
                    text = onboardingPages[page].description,
                    fontSize = 12.sp,
                    color = GrayText,
                    lineHeight = 18.sp,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.weight(0.65f))
            }
        }

        // PAGE INDICATOR
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 0.dp, bottom = 18.dp),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(onboardingPages.size) { index ->
                Box(
                    modifier = Modifier
                        .padding(end = 5.dp)
                        .size(
                            width = if (currentPage == index) 20.dp else 5.dp,
                            height = 5.dp
                        )
                        .background(
                            color = if (currentPage == index)
                                UTHBlue
                            else Color(0xFFD6D6D6),
                            shape = CircleShape
                        )
                )
            }
        }

        // BUTTON TIẾP TỤC
        Button(
            onClick = {
                if (isLastPage) {
                    onGetStarted()
                } else {
                    scope.launch {
                        pagerState.animateScrollToPage(
                            currentPage + 1
                        )
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(49.dp),
            shape = RoundedCornerShape(11.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = UTHBlue
            )
        ) {
            Text(
                text = if (isLastPage)
                    "Bắt đầu ngay"
                else
                    "Tiếp tục",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

// ========================================
// TRANG 1: MINH HỌA DANH SÁCH CÔNG VIỆC
// ========================================

@Composable
private fun TaskIllustration() {
    Column(
        modifier = Modifier
            .width(122.dp)
            .background(
                Color.White,
                RoundedCornerShape(12.dp)
            )
            .padding(9.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        repeat(3) { index ->

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color(0xFFF9FAFC),
                        RoundedCornerShape(7.dp)
                    )
                    .padding(7.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(13.dp)
                        .background(
                            if (index == 0)
                                UTHBlue
                            else Color.White,
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (index == 0) {
                        Text(
                            text = "✓",
                            fontSize = 9.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    } else {
                        Canvas(
                            modifier = Modifier.fillMaxSize()
                        ) {
                            drawCircle(
                                color = Color(0xFFCCCCCC),
                                style = Stroke(width = 2.dp.toPx())
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.width(7.dp))

                Column {
                    Box(
                        modifier = Modifier
                            .width(60.dp)
                            .height(4.dp)
                            .background(
                                Color(0xFFD9DCE3),
                                CircleShape
                            )
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Box(
                        modifier = Modifier
                            .width(39.dp)
                            .height(3.dp)
                            .background(
                                Color(0xFFE8E9EE),
                                CircleShape
                            )
                    )
                }
            }
        }
    }
}

// ========================================
// TRANG 2: HỌC TẬP VÀ CUỘC SỐNG
// ========================================

@Composable
private fun CategoryIllustration() {
    Column(
        modifier = Modifier.width(120.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        // THẺ HỌC TẬP
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Color.White,
                    RoundedCornerShape(10.dp)
                )
                .padding(9.dp)
        ) {
            Text(
                text = "Học tập",
                color = Color(0xFF4965B0),
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .background(
                        Color(0xFFE7EDFF),
                        RoundedCornerShape(5.dp)
                    )
                    .padding(
                        horizontal = 7.dp,
                        vertical = 4.dp
                    )
            )

            Spacer(modifier = Modifier.height(7.dp))

            Box(
                modifier = Modifier
                    .width(75.dp)
                    .height(4.dp)
                    .background(
                        Color(0xFFE1E1E1),
                        CircleShape
                    )
            )
        }

        // THẺ CUỘC SỐNG
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Color.White,
                    RoundedCornerShape(10.dp)
                )
                .padding(9.dp)
        ) {
            Text(
                text = "Cuộc sống",
                color = Color(0xFFBD8242),
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .background(
                        Color(0xFFFFF0DE),
                        RoundedCornerShape(5.dp)
                    )
                    .padding(
                        horizontal = 7.dp,
                        vertical = 4.dp
                    )
            )

            Spacer(modifier = Modifier.height(7.dp))

            Box(
                modifier = Modifier
                    .width(75.dp)
                    .height(4.dp)
                    .background(
                        Color(0xFFE1E1E1),
                        CircleShape
                    )
            )
        }
    }
}

// ========================================
// TRANG 3: MINH HỌA CHUÔNG NHẮC NHỞ
// ========================================

@Composable
private fun ReminderIllustration() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // NỀN TRÒN TRẮNG
        Box(
            modifier = Modifier
                .size(53.dp)
                .background(
                    Color.White,
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Canvas(
                modifier = Modifier.size(29.dp)
            ) {
                val bell = Path().apply {
                    moveTo(size.width * 0.5f, size.height * 0.08f)
                    cubicTo(
                        size.width * 0.25f,
                        size.height * 0.08f,
                        size.width * 0.20f,
                        size.height * 0.32f,
                        size.width * 0.20f,
                        size.height * 0.52f
                    )
                    lineTo(size.width * 0.12f, size.height * 0.76f)
                    lineTo(size.width * 0.88f, size.height * 0.76f)
                    lineTo(size.width * 0.80f, size.height * 0.52f)
                    cubicTo(
                        size.width * 0.80f,
                        size.height * 0.32f,
                        size.width * 0.75f,
                        size.height * 0.08f,
                        size.width * 0.5f,
                        size.height * 0.08f
                    )
                    close()
                }

                drawPath(
                    path = bell,
                    color = UTHBlue,
                    style = Stroke(
                        width = 2.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                )

                drawLine(
                    color = UTHBlue,
                    start = Offset(
                        size.width * 0.38f,
                        size.height * 0.84f
                    ),
                    end = Offset(
                        size.width * 0.62f,
                        size.height * 0.84f
                    ),
                    strokeWidth = 2.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
        }

        Spacer(modifier = Modifier.height(13.dp))

        // THẺ NHẮC NHỞ
        Text(
            text = "Ôn bài Toán lúc 19:00",
            fontSize = 9.sp,
            color = DarkText,
            modifier = Modifier
                .background(
                    Color.White,
                    RoundedCornerShape(8.dp)
                )
                .padding(
                    horizontal = 9.dp,
                    vertical = 8.dp
                )
        )
    }
}
