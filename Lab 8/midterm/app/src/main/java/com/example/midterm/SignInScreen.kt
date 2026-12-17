package com.example.midterm

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.midterm.ui.theme.PizzaCream
import com.example.midterm.ui.theme.PizzaDark
import com.example.midterm.ui.theme.PizzaRed
import com.google.firebase.auth.FirebaseAuth

// Bước 3. Thiết kế giao diện SignIn
@Composable
fun SignIn(navController: NavController) {
    val context = LocalContext.current
    val firebaseAuth = remember { FirebaseAuth.getInstance() }

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }
    // Hiện nút "Gửi lại email xác minh" khi tài khoản chưa xác minh
    var needVerify by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PizzaCream)
            .verticalScroll(rememberScrollState())
            .imePadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        PizzaHeader()

        Spacer(Modifier.height(28.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Wellcome Back ", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = PizzaDark)
            Text("PIZZERIA!", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = PizzaRed)
        }
        Spacer(Modifier.height(24.dp))

        Column(
            modifier = Modifier.padding(horizontal = 32.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            PizzaTextField(value = username, onValueChange = { username = it.trim() }, label = "Email")
            PizzaTextField(
                value = password, onValueChange = { password = it },
                label = "Password", isPassword = true
            )
            Spacer(Modifier.height(4.dp))

            Button(
                onClick = {
                    // Code sự kiện Click (theo tài liệu)
                    if (username.isNotEmpty() && password.isNotEmpty()) {
                        loading = true
                        firebaseAuth.signInWithEmailAndPassword(username, password)
                            .addOnCompleteListener {
                                loading = false
                                if (it.isSuccessful) {
                                    // (Bổ sung) chỉ cho vào khi email đã được xác minh
                                    if (firebaseAuth.currentUser?.isEmailVerified == true) {
                                        navController.navigate(Screen.Home.rout) {
                                            popUpTo(Screen.Signin.rout) { inclusive = true }
                                        }
                                    } else {
                                        needVerify = true
                                        Toast.makeText(
                                            context,
                                            "Email chưa được xác minh. Hãy mở hộp thư và bấm vào link xác minh.",
                                            Toast.LENGTH_LONG
                                        ).show()
                                    }
                                } else {
                                    Toast.makeText(context, it.exception.toString(), Toast.LENGTH_SHORT).show()
                                }
                            }
                    } else {
                        Toast.makeText(context, "Empty Fields Are not Allowed !!", Toast.LENGTH_SHORT).show()
                    }
                },
                enabled = !loading,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PizzaRed),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                if (loading) {
                    CircularProgressIndicator(color = Color.White, strokeWidth = 2.dp)
                } else {
                    Text("Sign In", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }

            if (needVerify) {
                Text(
                    text = "Gửi lại email xác minh",
                    color = PizzaRed,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .clickable {
                            firebaseAuth.currentUser?.sendEmailVerification()
                                ?.addOnCompleteListener { task ->
                                    val msg = if (task.isSuccessful) "Đã gửi lại email xác minh tới $username"
                                    else "Gửi thất bại: ${task.exception?.message}"
                                    Toast.makeText(context, msg, Toast.LENGTH_LONG).show()
                                }
                        }
                        .padding(8.dp)
                )
            }
        }

        Spacer(Modifier.height(20.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Is it first for you?", color = PizzaDark)
            Spacer(Modifier.width(12.dp))
            Text(
                "Sign Up now!",
                color = PizzaRed,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { navController.navigate(Screen.Signup.rout) }
            )
        }
        Spacer(Modifier.height(32.dp))
    }
}
