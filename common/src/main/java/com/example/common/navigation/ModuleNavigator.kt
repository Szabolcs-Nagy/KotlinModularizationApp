package com.example.common.navigation

import android.content.Context
import android.content.Intent

object ModuleNavigator {
    const val ACTION_HOME = "com.example.home.HOME"
    const val ACTION_DASHBOARD = "com.example.dashboard.DASHBOARD"
    const val ACTION_SETTINGS = "com.example.settings.SETTINGS"
    const val ACTION_PROFILE = "com.example.profile.PROFILE"

    fun navigateToHome(context: Context) {
        val intent = Intent(ACTION_HOME).apply {
            addCategory(Intent.CATEGORY_DEFAULT)
        }
        context.startActivity(intent)
    }

    fun navigateToDashboard(context: Context) {
        val intent = Intent(ACTION_DASHBOARD).apply {
            addCategory(Intent.CATEGORY_DEFAULT)
        }
        context.startActivity(intent)
    }

    fun navigateToSettings(context: Context) {
        val intent = Intent(ACTION_SETTINGS).apply {
            addCategory(Intent.CATEGORY_DEFAULT)
        }
        context.startActivity(intent)
    }

    fun navigateToProfile(context: Context) {
        val intent = Intent(ACTION_PROFILE).apply {
            addCategory(Intent.CATEGORY_DEFAULT)
        }
        context.startActivity(intent)
    }
}

