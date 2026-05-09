package com.moataz.chat.murmurai

import android.app.Activity
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun App() {
    val context = LocalContext.current as Activity

    // Correct way to observe StateFlow in Compose
    val isModelLoaded by LeapManager.isModelLoaded.collectAsState()
    val loadingProgress by LeapManager.loadingProgress.collectAsState()

    var status by remember { mutableStateOf("Tap the button to load the AI model") }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "MurmurAI",
                style = MaterialTheme.typography.headlineLarge
            )

            Spacer(modifier = Modifier.height(48.dp))

            if (isModelLoaded) {
                Text(
                    text = "✅ AI Model Loaded Successfully!",
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.titleMedium
                )
            } else {
                Text(
                    text = "Loading progress: ${(loadingProgress * 100).toInt()}%",
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    status = "Loading model... (this may take 30-90 seconds)"
                    LeapManager.loadModel(context)
                },
                modifier = Modifier
                    .height(56.dp)
                    .fillMaxWidth(0.8f)
            ) {
                Text("Load AI Model")
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = status,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}