package com.example.hellokmp.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.hellokmp.Counter
import com.example.hellokmp.Greeting

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val counter = Counter()
        setContent {
            MaterialTheme {
                var name by remember { mutableStateOf("") }
                var count by remember { mutableIntStateOf(0) }
                Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Your name") })
                    Text(Greeting().greet(name))
                    Button(onClick = { count = counter.increment() }) { Text("Tapped $count times") }
                }
            }
        }
    }
}
