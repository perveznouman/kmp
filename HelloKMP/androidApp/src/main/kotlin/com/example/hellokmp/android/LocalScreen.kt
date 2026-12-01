package com.example.hellokmp.android

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.hellokmp.Greeting

// The original screen: greeting + counter from the shared Kotlin module.
@Composable
fun LocalScreen(
    name: String,
    onNameChange: (String) -> Unit,
    count: Int,
    onIncrement: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        OutlinedTextField(value = name, onValueChange = onNameChange, label = { Text("Your name") })
        Text(Greeting().greet(name))
        Button(onClick = onIncrement) { Text("Tapped $count times") }
    }
}
