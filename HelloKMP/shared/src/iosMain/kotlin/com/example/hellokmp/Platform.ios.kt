package com.example.hellokmp

import platform.UIKit.UIDevice

// Kotlin/Native can call Apple frameworks (UIKit, Foundation...) directly.
actual fun platformName(): String =
    UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
actual fun deviceFamily(): String =
    UIDevice.currentDevice.model()