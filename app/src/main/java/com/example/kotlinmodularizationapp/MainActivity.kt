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
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.common.navigation.ModuleNavigator
import com.example.common.ui.theme.KotlinModularizationAppTheme

@Immutable
data class MainUiModel(
    val title: String,
    val subtitle: String,
    val selectionPrompt: String,
    val homeLabel: String,
    val dashboardLabel: String,
    val settingsLabel: String,
    val profileLabel: String
)

private val defaultMainUiModel = MainUiModel(
    title = "Modular App",
    subtitle = "Multi-Module Architecture",
    selectionPrompt = "Select a Module to Navigate:",
    homeLabel = "Go to Home Module",
    dashboardLabel = "Go to Dashboard Module",
    settingsLabel = "Go to Settings Module",
    profileLabel = "Go to Profile Module"
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinModularizationAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        uiModel = defaultMainUiModel,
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
    uiModel: MainUiModel,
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
                text = uiModel.title,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = uiModel.subtitle,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(40.dp))
            Text(
                text = uiModel.selectionPrompt,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onNavigateToHome,
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                Text(uiModel.homeLabel)
            }
            Button(
                onClick = onNavigateToDashboard,
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                Text(uiModel.dashboardLabel)
            }
            Button(
                onClick = onNavigateToSettings,
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                Text(uiModel.settingsLabel)
            }
            Button(
                onClick = onNavigateToProfile,
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                Text(uiModel.profileLabel)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    KotlinModularizationAppTheme {
        MainScreen(uiModel = defaultMainUiModel)
    }
}