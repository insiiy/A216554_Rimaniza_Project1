package com.example.a216554_rimaniza_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.a216554_rimaniza_project1.navigation.KindFundNavigation
import com.example.a216554_rimaniza_project1.ui.theme.A216554_Rimaniza_Project1Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            A216554_Rimaniza_Project1Theme {
                KindFundNavigation()
            }
        }
    }
}