
package com.example.uthtodo

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext

import com.example.uthtodo.data.auth.AuthRepository
import com.example.uthtodo.data.auth.GoogleAuthClient
import com.example.uthtodo.ui.auth.AuthScreen
import com.example.uthtodo.ui.login.LoginScreen
import com.example.uthtodo.ui.login.RegisterScreen
import com.example.uthtodo.ui.screens.onboarding.OnboardingScreen
import com.example.uthtodo.ui.screens.home.HomeScreen
import com.example.uthtodo.ui.screens.profile.ProfileScreen
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            var currentScreen by remember {
                mutableStateOf("onboarding")
            }

            val context = LocalContext.current
            val authRepository = remember { AuthRepository() }
            val scope = rememberCoroutineScope()

            when (currentScreen) {

                // Onboarding
                "onboarding" -> {
                    OnboardingScreen(
                        onGetStarted = {
                            currentScreen = "auth"
                        }
                    )
                }

                // Màn hình chào mừng
                "auth" -> {
                    AuthScreen(
                        onGoogleSignIn = {
                            scope.launch {
                                val result = GoogleAuthClient.signIn(context)

                                result.onSuccess { user ->
                                    Toast.makeText(
                                        context,
                                        "Đăng nhập thành công: ${user.email}",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    currentScreen = "home"
                                }

                                result.onFailure { error ->
                                    Toast.makeText(
                                        context,
                                        error.localizedMessage
                                            ?: "Đăng nhập Google thất bại",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                            }
                        },

                        onGuestContinue = {
                            currentScreen = "home"
                        },

                        onEmailLogin = {
                            currentScreen = "login"
                        },

                        onRegister = {
                            currentScreen = "register"
                        }
                    )
                }

                // Đăng nhập Email
                "login" -> {
                    LoginScreen(
                        onLoginSuccess = {
                            currentScreen = "home"
                        },
                        onNavigateToRegister = {
                            currentScreen = "register"
                        },
                        onBack = {
                            currentScreen = "auth"
                        }
                    )
                }

                // Đăng ký
                "register" -> {
                    RegisterScreen(
                        onRegisterSuccess = {
                            currentScreen = "home"
                        },
                        onNavigateToLogin = {
                            currentScreen = "login"
                        }
                    )
                }

                // Trang chủ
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

                // Thông tin cá nhân
                "profile" -> {
                    ProfileScreen(
                        onBack = {
                            currentScreen = "home"
                        },
                        onLogout = {
                            authRepository.logout()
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
