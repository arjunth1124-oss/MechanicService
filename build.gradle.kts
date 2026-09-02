
plugins {
    alias(libs.plugins.android.application) apply false

    // KEEP ONLY ONE INSTANCE OF THIS PLUGIN
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.0" apply false
}