package com.example.midterm

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.midterm.ui.theme.PizzaRed

/** Phần đầu màn hình: nền tối bo cong phía dưới, ở giữa là hình pizza. */
@Composable
fun PizzaHeader(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(260.dp)
            .clip(RoundedCornerShape(bottomStart = 120.dp, bottomEnd = 40.dp))
            .background(
                Brush.verticalGradient(listOf(Color(0xFF2A1A12), Color(0xFF5A3420)))
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.pizza),
            contentDescription = null,
            modifier = Modifier.size(190.dp)
        )
    }
}

/** Ô nhập viền đỏ bo tròn như ảnh trong tài liệu. */
@Composable
fun PizzaTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    isPassword: Boolean = false,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        visualTransformation = if (isPassword) PasswordVisualTransformation()
        else androidx.compose.ui.text.input.VisualTransformation.None,
        keyboardOptions = KeyboardOptions(
            keyboardType = if (isPassword) KeyboardType.Password else KeyboardType.Email
        ),
        trailingIcon = if (isPassword) {
            { Icon(Icons.Filled.Lock, contentDescription = null, tint = PizzaRed) }
        } else null,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = PizzaRed,
            unfocusedBorderColor = PizzaRed,
            focusedLabelColor = PizzaRed,
            unfocusedLabelColor = PizzaRed,
            cursorColor = PizzaRed,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
        ),
        modifier = modifier.fillMaxWidth()
    )
}
