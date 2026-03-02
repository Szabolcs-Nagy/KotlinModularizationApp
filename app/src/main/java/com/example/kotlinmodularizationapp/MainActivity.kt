package com.example.kotlinmodularizationapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.common.navigation.ModuleNavigator
import com.example.common.ui.theme.KotlinModularizationAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinModularizationAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding),
                        onNavigateToHome = {
                            ModuleNavigator.navigateToHome(this@MainActivity)
                        },
                        onNavigateToDashboard = {
                            ModuleNavigator.navigateToDashboard(this@MainActivity)
                        },
                        onNavigateToSettings = {
                            ModuleNavigator.navigateToSettings(this@MainActivity)
                        },
                        onNavigateToProfile = {
                            ModuleNavigator.navigateToProfile(this@MainActivity)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    onNavigateToHome: () -> Unit = {},
    onNavigateToDashboard: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Modular App",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Multi-Module Architecture",
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(40.dp))
            Text(
                text = "Select a Module to Navigate:",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onNavigateToHome,
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                Text("Go to Home Module")
            }
            Button(
                onClick = onNavigateToDashboard,
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                Text("Go to Dashboard Module")
            }
            Button(
                onClick = onNavigateToSettings,
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                Text("Go to Settings Module")
            }
            Button(
                onClick = onNavigateToProfile,
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                Text("Go to Profile Module")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    KotlinModularizationAppTheme {
        MainScreen()
    }
}