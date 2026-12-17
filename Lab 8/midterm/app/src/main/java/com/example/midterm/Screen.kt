package com.example.midterm

// Bước 1. Tạo class điều hướng
sealed class Screen(val rout: String) {
    object Home : Screen("home")
    object Signin : Screen("signin")
    object Signup : Screen("signup")
}
