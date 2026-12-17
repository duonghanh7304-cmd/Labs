package com.example.midterm

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.midterm.ui.theme.PizzaDark
import com.example.midterm.ui.theme.PizzaRed
import com.example.midterm.ui.theme.PizzaYellow
import com.google.firebase.auth.FirebaseAuth

// Đăng nhập thành công chuyển qua HomeScreen
@Composable
fun HomeScreen(navController: NavController) {
    val context = LocalContext.current
    val email = FirebaseAuth.getInstance().currentUser?.email ?: ""

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PizzaYellow)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(48.dp))
        Text(
            "P I Z Z E R I A",
            fontSize = 34.sp,
            fontWeight = FontWeight.ExtraBold,
            color = PizzaRed
        )
        Spacer(Modifier.height(24.dp))
        Text(
            "Delivering Deliciousness right to your door!",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = PizzaDark,
            textAlign = TextAlign.Center,
            lineHeight = 34.sp
        )
        Spacer(Modifier.height(12.dp))
        if (email.isNotEmpty()) {
            Text("Xin chào, $email", color = PizzaDark)
        }
        Spacer(Modifier.height(16.dp))
        // chấm chỉ trang
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            listOf(false, true, false).forEach { active ->
                Box(
                    Modifier
                        .size(width = if (active) 18.dp else 14.dp, height = 6.dp)
                        .background(
                            if (active) Color.Black else Color(0xFFE0E0E0),
                            RoundedCornerShape(3.dp)
                        )
                )
            }
        }
        Spacer(Modifier.height(28.dp))

        Button(
            onClick = { Toast.makeText(context, "Start order!", Toast.LENGTH_SHORT).show() },
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = PizzaRed),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
        ) {
            Text("START ORDER", fontWeight = FontWeight.Bold, modifier = Modifier.padding(8.dp))
        }
        Spacer(Modifier.height(20.dp))

        // Code cho button SignOut (theo tài liệu)
        Button(
            onClick = {
                val firebaseAuth = FirebaseAuth.getInstance()
                firebaseAuth.signOut()
                navController.navigate(Screen.Signin.rout) {
                    popUpTo(0) { inclusive = true }
                }
            },
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = PizzaRed),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
        ) {
            Text("SignOut", fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp))
        }

        Spacer(Modifier.weight(1f))
        Image(
            painter = painterResource(R.drawable.pizza),
            contentDescription = null,
            modifier = Modifier.size(220.dp)
        )
    }
}
