
package com.aisdorzd.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF101010)
private val CardColor = Color(0xFF1D1D1D)
private val Red = Color(0xFFE53935)
private val White = Color(0xFFFFFFFF)
private val Gray = Color(0xFFAAAAAA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    var question by remember { mutableStateOf("") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(35.dp))

            Text(
                text = "AI SDO RZD",
                color = Red,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "ТВОЙ УЧЕБНЫЙ ПОМОЩНИК",
                color = Gray,
                fontSize = 12.sp,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(45.dp))

            Text(
                text = "Чем могу помочь?",
                color = White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Задай вопрос по обучению РЖД",
                color = Gray,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(25.dp))

            OutlinedTextField(
                value = question,
                onValueChange = { question = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                placeholder = {
                    Text(
                        "Например: что такое наведённое напряжение?",
                        color = Gray
                    )
                },
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = White,
                    unfocusedTextColor = White,
                    focusedBorderColor = Red,
                    unfocusedBorderColor = Color.DarkGray,
                    cursorColor = Red,
                    focusedContainerColor = CardColor,
                    unfocusedContainerColor = CardColor
                )
            )

            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = {
                    // Подключим Gemini на следующем этапе
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Red
                ),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(
                    text = "ОТПРАВИТЬ ВОПРОС",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "AI SDO RZD • Версия 1.0",
                color = Gray,
                fontSize = 12.sp
            )
        }
    }
}
