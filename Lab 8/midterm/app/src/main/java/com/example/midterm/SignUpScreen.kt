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

@Composable
fun SignUp(navController: NavController) {
    val context = LocalContext.current
    val firebaseAuth = remember { FirebaseAuth.getInstance() }

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }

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
            Text("Join ", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = PizzaDark)
            Text("PIZZERIA!", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = PizzaRed)
        }
        Spacer(Modifier.height(24.dp))

        Column(
            modifier = Modifier.padding(horizontal = 32.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            PizzaTextField(value = email, onValueChange = { email = it.trim() }, label = "Email")
            PizzaTextField(
                value = password, onValueChange = { password = it },
                label = "Password", isPassword = true
            )
            PizzaTextField(
                value = confirmPassword, onValueChange = { confirmPassword = it },
                label = "Confirm Password", isPassword = true
            )
            Spacer(Modifier.height(4.dp))

            Button(
                onClick = {
                    if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                        Toast.makeText(context, "Empty Fields Are not Allowed !!", Toast.LENGTH_SHORT).show()
                    } else if (password != confirmPassword) {
                        Toast.makeText(context, "Password is not matching", Toast.LENGTH_SHORT).show()
                    } else if (password.length < 6) {
                        Toast.makeText(context, "Password phải có ít nhất 6 ký tự", Toast.LENGTH_SHORT).show()
                    } else {
                        loading = true
                        firebaseAuth.createUserWithEmailAndPassword(email, password)
                            .addOnCompleteListener {
                                if (it.isSuccessful) {
                                    // (Bổ sung) gửi email xác minh tới hộp thư vừa đăng ký
                                    firebaseAuth.currentUser?.sendEmailVerification()
                                        ?.addOnCompleteListener { verify ->
                                            loading = false
                                            val msg = if (verify.isSuccessful) {
                                                "Đăng ký thành công! Đã gửi email xác minh tới $email. " +
                                                    "Hãy xác minh rồi đăng nhập."
                                            } else {
                                                "Đăng ký thành công nhưng gửi email xác minh thất bại: " +
                                                    "${verify.exception?.message}"
                                            }
                                            Toast.makeText(context, msg, Toast.LENGTH_LONG).show()
                                            // Đăng xuất để người dùng đăng nhập lại sau khi xác minh
                                            firebaseAuth.signOut()
                                            navController.navigate(Screen.Signin.rout) {
                                                popUpTo(Screen.Signin.rout) { inclusive = true }
                                            }
                                        }
                                } else {
                                    loading = false
                                    Toast.makeText(context, it.exception.toString(), Toast.LENGTH_SHORT).show()
                                }
                            }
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
                    Text("Sign Up", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(Modifier.height(20.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Already have an account?", color = PizzaDark)
            Spacer(Modifier.width(12.dp))
            Text(
                "Sign In",
                color = PizzaRed,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { navController.popBackStack() }
            )
        }
        Spacer(Modifier.height(32.dp))
    }
}
