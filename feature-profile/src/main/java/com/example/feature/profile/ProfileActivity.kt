package com.example.feature.profile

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
data class ProfileUiModel(
    val title: String,
    val description: String,
    val homeLabel: String,
    val dashboardLabel: String,
    val settingsLabel: String
)

private val defaultProfileUiModel = ProfileUiModel(
    title = "Profile Module",
    description = "View and edit your profile information!",
    homeLabel = "Go to Home",
    dashboardLabel = "Go to Dashboard",
    settingsLabel = "Go to Settings"
)

class ProfileActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinModularizationAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ProfileScreen(
                        uiModel = defaultProfileUiModel,
                        modifier = Modifier.padding(innerPadding),
                        onNavigateToHome = {
                            ModuleNavigator.navigateToHome(this@ProfileActivity)
                        },
                        onNavigateToDashboard = {
                            ModuleNavigator.navigateToDashboard(this@ProfileActivity)
                        },
                        onNavigateToSettings = {
                            ModuleNavigator.navigateToSettings(this@ProfileActivity)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ProfileScreen(
    uiModel: ProfileUiModel,
    modifier: Modifier = Modifier,
    onNavigateToHome: () -> Unit = {},
    onNavigateToDashboard: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {}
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
            Button(onClick = onNavigateToSettings) {
                Text(uiModel.settingsLabel)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    KotlinModularizationAppTheme {
        ProfileScreen(uiModel = defaultProfileUiModel)
    }
}

