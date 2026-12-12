
package com.example.uthtodo

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext

import com.example.uthtodo.ui.screens.onboarding.OnboardingScreen
import com.example.uthtodo.ui.auth.AuthScreen
import com.example.uthtodo.ui.screens.home.HomeScreen
import com.example.uthtodo.ui.screens.profile.ProfileScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            var currentScreen by remember {
                mutableStateOf("onboarding")
            }

            val context = LocalContext.current

            when (currentScreen) {

                // UI 1: Onboarding
                "onboarding" -> {
                    OnboardingScreen(
                        onGetStarted = {
                            currentScreen = "auth"
                        }
                    )
                }

                // UI đăng nhập
                "auth" -> {
                    AuthScreen(
                        onGoogleSignIn = {
                            Toast.makeText(
                                context,
                                "Google Sign-In sẽ được tích hợp Firebase sau",
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        onGuestContinue = {
                            currentScreen = "home"
                        }
                    )
                }

                // UI 2: Trang chủ
                "home" -> {
                    HomeScreen(
                        onOpenProfile = {
                            currentScreen = "profile"
                        },
                        onOpenTasks = {
                            Toast.makeText(
                                context,
                                "Màn hình Danh sách công việc",
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        onOpenNotifications = {
                            Toast.makeText(
                                context,
                                "Màn hình Thông báo",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    )
                }

                // UI 3: Thông tin cá nhân
                "profile" -> {
                    ProfileScreen(
                        onBack = {
                            currentScreen = "home"
                        },
                        onLogout = {
                            currentScreen = "auth"

                            Toast.makeText(
                                context,
                                "Đã đăng xuất",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    )
                }
            }
        }
    }
}
