
package com.example.uthtodo.data.auth

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.tasks.await

class AuthRepository {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    // Lấy thông tin người dùng hiện tại
    fun getCurrentUser(): FirebaseUser? {
        return auth.currentUser
    }

    // Đăng ký tài khoản mới
    suspend fun register(
        email: String,
        password: String
    ): Result<FirebaseUser> {
        return try {
            val result = auth.createUserWithEmailAndPassword(
                email.trim(),
                password
            ).await()

            val user = result.user
                ?: throw Exception("Không thể tạo tài khoản")

            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Đăng nhập
    suspend fun login(
        email: String,
        password: String
    ): Result<FirebaseUser> {
        return try {
            val result = auth.signInWithEmailAndPassword(
                email.trim(),
                password
            ).await()

            val user = result.user
                ?: throw Exception("Không thể đăng nhập")

            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Đăng xuất
    fun logout() {
        auth.signOut()
    }
}
