package com.example.midterm

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.firebase.auth.FirebaseAuth

// Bước 2. Tạo hàm Mynavigation()
@Composable
fun Mynavigation() {
    val navController = rememberNavController()

    // Nếu đã đăng nhập (và email đã xác minh) thì mở thẳng HomeScreen
    val currentUser = FirebaseAuth.getInstance().currentUser
    val start = if (currentUser != null && currentUser.isEmailVerified) {
        Screen.Home.rout
    } else {
        Screen.Signin.rout
    }

    NavHost(
        navController = navController,
        startDestination = start
    ) {
        composable(Screen.Signin.rout) {
            SignIn(navController = navController)
        }
        composable(Screen.Home.rout) {
            HomeScreen(navController = navController)
        }
        composable(Screen.Signup.rout) {
            SignUp(navController = navController)
        }
    }
}
