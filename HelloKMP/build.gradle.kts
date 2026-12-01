// Versions declared once here; modules apply the plugins they need.
plugins {
    kotlin("multiplatform") version "2.2.20" apply false
    kotlin("android") version "2.2.20" apply false
    kotlin("plugin.compose") version "2.2.20" apply false
    id("com.android.application") version "8.11.1" apply false
    id("com.android.library") version "8.11.1" apply false
}
