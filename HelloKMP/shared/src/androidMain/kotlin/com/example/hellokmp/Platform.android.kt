package com.example.hellokmp

import android.os.Build

actual fun platformName(): String = "Android ${Build.VERSION.SDK_INT}"
actual fun deviceFamily(): String {
    val manufacturer = Build.MANUFACTURER.replaceFirstChar { it.uppercase() }
    val model = Build.MODEL
    // Some devices already include the brand in MODEL (e.g. "Xiaomi 13"), so don't repeat it
    return if (model.startsWith(manufacturer, ignoreCase = true)) model else "$manufacturer $model"
}