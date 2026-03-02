package com.example.prac3

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.prac3.ui.search.SearchScreen
import com.example.prac3.ui.theme.Prac3Theme


class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Prac3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    SearchScreen() // ✅ Убрали context параметр
                }
            }
        }
    }
}