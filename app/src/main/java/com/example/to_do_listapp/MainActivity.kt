package com.example.to_do_listapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import com.example.to_do_listapp.screen.TaskScreen
import com.example.to_do_listapp.ui.theme.ToDoListAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF673AB7), // Deep Purple
                    secondary = Color(0xFFFF9800), // Orange
                    surface = Color(0xFFF3E5F5),   // Light Lavender
                    background = Color(0xFFEDE7F6) // Soft Background
                )
            ) {
                ToDoListAppTheme {
                    Surface {
                        TaskScreen()
                    }

                }
            }
        }
    }
}

