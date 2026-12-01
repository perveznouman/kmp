package com.example.hellokmp.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.hellokmp.Counter

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme { App() }
        }
    }
}

private enum class Tab(val title: String, val icon: ImageVector) {
    Local("Local", Icons.Filled.Home),
    Remote("Remote", Icons.Filled.Refresh),
}

@Composable
private fun App() {
    var selectedTab by remember { mutableStateOf(Tab.Local) }

    // State lives here (not inside LocalScreen) so it survives switching tabs.
    val counter = remember { Counter() }
    var name by remember { mutableStateOf("") }
    var count by remember { mutableIntStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                Tab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        icon = { Icon(tab.icon, contentDescription = tab.title) },
                        label = { Text(tab.title) },
                    )
                }
            }
        }
    ) { innerPadding ->
        val modifier = Modifier.padding(innerPadding)
        when (selectedTab) {
            Tab.Local -> LocalScreen(
                name = name,
                onNameChange = { name = it },
                count = count,
                onIncrement = { count = counter.increment() },
                modifier = modifier,
            )
            Tab.Remote -> RemoteScreen(modifier)
        }
    }
}
