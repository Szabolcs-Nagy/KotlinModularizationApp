package com.example.common.navigation

import android.content.Intent

/**
 * Extension functions for Intent navigation
 */

fun Intent.withDefaultCategory(): Intent {
    return this.apply {
        addCategory(Intent.CATEGORY_DEFAULT)
    }
}

fun Intent.startActivity(action: String): Intent {
    return Intent(action).withDefaultCategory()
}

