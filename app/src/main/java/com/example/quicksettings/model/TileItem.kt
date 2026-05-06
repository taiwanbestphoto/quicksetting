package com.example.quicksettings.model

import android.content.Intent

data class SettingsItem(
    val id: String,
    val name: String,
    val iconResId: Int,
    val action: String
)
