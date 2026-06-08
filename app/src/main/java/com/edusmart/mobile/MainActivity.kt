package com.edusmart.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.edusmart.mobile.ui.screens.auth.LoginScreen
import com.edusmart.mobile.ui.theme.EduSmartTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            EduSmartTheme {
                LoginScreen()
            }
        }
    }
}