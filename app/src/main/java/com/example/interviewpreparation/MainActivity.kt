package com.example.interviewpreparation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.interviewpreparation.navigation.AppNavigation
import com.example.interviewpreparation.ui.theme.InterviewPreparationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            InterviewPreparationTheme {
                AppNavigation()
            }
        }
    }
}
