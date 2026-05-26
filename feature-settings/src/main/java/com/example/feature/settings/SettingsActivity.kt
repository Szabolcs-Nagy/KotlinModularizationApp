package com.example.feature.settings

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
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.common.navigation.ModuleNavigator
import com.example.common.ui.theme.KotlinModularizationAppTheme

@Immutable
data class SettingsUiModel(
    val title: String,
    val description: String,
    val homeLabel: String,
    val dashboardLabel: String,
    val profileLabel: String
)

private val defaultSettingsUiModel = SettingsUiModel(
    title = "Settings Module",
    description = "Manage your app preferences here!",
    homeLabel = "Go to Home",
    dashboardLabel = "Go to Dashboard",
    profileLabel = "Go to Profile"
)

class SettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinModularizationAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SettingsScreen(
                        uiModel = defaultSettingsUiModel,
                        modifier = Modifier.padding(innerPadding),
                        onNavigateToHome = {
                            ModuleNavigator.navigateToHome(this@SettingsActivity)
                        },
                        onNavigateToDashboard = {
                            ModuleNavigator.navigateToDashboard(this@SettingsActivity)
                        },
                        onNavigateToProfile = {
                            ModuleNavigator.navigateToProfile(this@SettingsActivity)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun SettingsScreen(
    uiModel: SettingsUiModel,
    modifier: Modifier = Modifier,
    onNavigateToHome: () -> Unit = {},
    onNavigateToDashboard: () -> Unit = {},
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
                text = uiModel.title,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(uiModel.description)
            Spacer(modifier = Modifier.height(32.dp))
            Button(onClick = onNavigateToHome) {
                Text(uiModel.homeLabel)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = onNavigateToDashboard) {
                Text(uiModel.dashboardLabel)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = onNavigateToProfile) {
                Text(uiModel.profileLabel)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsScreenPreview() {
    KotlinModularizationAppTheme {
        SettingsScreen(uiModel = defaultSettingsUiModel)
    }
}

