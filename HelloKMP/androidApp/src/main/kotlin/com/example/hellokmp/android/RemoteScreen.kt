package com.example.hellokmp.android

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

// Placeholder until the Remote requirements are defined.
@Composable
fun RemoteScreen(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Remote: coming soon", style = MaterialTheme.typography.titleMedium)
    }
}
