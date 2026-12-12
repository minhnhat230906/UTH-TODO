
package com.example.uthtodo.ui.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Canvas
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke

private val AuthBlue = Color(0xFF315CEB)
private val AuthText = Color(0xFF171717)
private val AuthGray = Color(0xFF888888)

@Composable
fun AuthScreen(
    onGoogleSignIn: () -> Unit = {},
    onGuestContinue: () -> Unit = {},
    onEmailLogin: () -> Unit = {},
    onRegister: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Spacer(modifier = Modifier.weight(1.15f))

        // Logo ứng dụng
        Canvas(modifier = Modifier.size(64.dp)) {
            drawRoundRect(
                color = AuthBlue,
                cornerRadius = CornerRadius(16.dp.toPx())
            )

            val white = Color.White
            val strokeWidth = 2.5.dp.toPx()

            drawCircle(
                color = white,
                radius = 5.dp.toPx(),
                center = Offset(size.width * 0.29f, size.height * 0.31f),
                style = Stroke(strokeWidth)
            )

            drawLine(
                color = white,
                start = Offset(size.width * 0.25f, size.height * 0.31f),
                end = Offset(size.width * 0.28f, size.height * 0.34f),
                strokeWidth = strokeWidth,
                cap = StrokeCap.Round
            )

            drawLine(
                color = white,
                start = Offset(size.width * 0.28f, size.height * 0.34f),
                end = Offset(size.width * 0.34f, size.height * 0.27f),
                strokeWidth = strokeWidth,
                cap = StrokeCap.Round
            )

            drawLine(
                color = white,
                start = Offset(size.width * 0.43f, size.height * 0.31f),
                end = Offset(size.width * 0.72f, size.height * 0.31f),
                strokeWidth = 4.dp.toPx(),
                cap = StrokeCap.Round
            )

            drawCircle(
                color = white,
                radius = 5.dp.toPx(),
                center = Offset(size.width * 0.29f, size.height * 0.60f),
                style = Stroke(strokeWidth)
            )

            drawLine(
                color = white,
                start = Offset(size.width * 0.43f, size.height * 0.60f),
                end = Offset(size.width * 0.72f, size.height * 0.60f),
                strokeWidth = 4.dp.toPx(),
                cap = StrokeCap.Round
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Chào mừng đến với\nUTH Todo",
            fontSize = 26.sp,
            lineHeight = 31.sp,
            fontWeight = FontWeight.Bold,
            color = AuthText
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Đăng nhập để lưu công việc và đồng bộ\ntrên mọi thiết bị của bạn.",
            fontSize = 14.sp,
            lineHeight = 21.sp,
            color = AuthGray
        )

        Spacer(modifier = Modifier.weight(0.85f))

        // Đăng nhập bằng Email
        Button(
            onClick = onEmailLogin,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AuthBlue
            )
        ) {
            Text(
                text = "Đăng nhập bằng Email",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Đăng ký
        OutlinedButton(
            onClick = onRegister,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, Color(0xFFE7E7E7)),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.White,
                contentColor = AuthText
            )
        ) {
            Text(
                text = "Tạo tài khoản mới",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Hoặc
        Text(
            text = "hoặc",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontSize = 12.sp,
            color = AuthGray
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Google
        OutlinedButton(
            onClick = onGoogleSignIn,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, Color(0xFFE7E7E7)),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.White,
                contentColor = AuthText
            )
        ) {
            Text(
                text = "G",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4285F4)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = "Tiếp tục với Google",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Dùng thử
        TextButton(
            onClick = onGuestContinue,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Dùng thử không cần tài khoản",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF5571B9)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Khi tiếp tục, bạn đồng ý với Điều khoản sử dụng và Chính sách quyền riêng tư của UTH Todo.",
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            fontSize = 9.sp,
            lineHeight = 14.sp,
            color = Color(0xFF999999),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(22.dp))
    }
}
