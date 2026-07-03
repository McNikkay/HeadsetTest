package com.example.headsettest

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            MainScreen(this)
        }
    }
}

@Composable
fun MainScreen(activity: MainActivity) {

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Column {

            Button(
                onClick = {

                    ContextCompat.startForegroundService(
                        activity,
                        Intent(activity, HeadsetService::class.java)
                    )

                }
            ) {
                Text("START SERVICE")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {

                    activity.stopService(
                        Intent(activity, HeadsetService::class.java)
                    )

                }
            ) {
                Text("STOP SERVICE")
            }
        }
    }
}