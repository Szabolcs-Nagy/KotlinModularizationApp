package com.example.feature.dashboard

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

class DashboardActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinModularizationAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DashboardScreen(
                        modifier = Modifier.padding(innerPadding),
                        onNavigateToHome = {
                            ModuleNavigator.navigateToHome(this@DashboardActivity)
                        },
                        onNavigateToSettings = {
                            ModuleNavigator.navigateToSettings(this@DashboardActivity)
                        },
                        onNavigateToProfile = {
                            ModuleNavigator.navigateToProfile(this@DashboardActivity)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun DashboardScreen(
    modifier: Modifier = Modifier,
    onNavigateToHome: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Dashboard Module",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text("This is your Analytics Dashboard!")
            Spacer(modifier = Modifier.height(32.dp))
            Button(onClick = onNavigateToHome) {
                Text("Back to Home")
            }
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = onNavigateToSettings) {
                Text("Go to Settings")
            }
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = onNavigateToProfile) {
                Text("Go to Profile")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenPreview() {
    KotlinModularizationAppTheme {
        DashboardScreen()
    }
}

