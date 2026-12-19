plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.composeHotReload)
    alias(libs.plugins.androidBuiltInKotlin)

}


dependencies {
    implementation(projects.kore)
    implementation(projects.composeApp)
    implementation(libs.compose.uiToolingPreview)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.viewmodelCompose)
    implementation(libs.androidx.lifecycle.runtimeCompose)

}

val releaseKeystore = file("keyStore.jks")
val releaseStorePassword = providers.gradleProperty("KORE_KEYSTORE_PASSWORD").orNull
val releaseKeyAlias = providers.gradleProperty("KORE_KEY_ALIAS").orNull
val releaseKeyPassword = providers.gradleProperty("KORE_KEY_PASSWORD").orNull
val hasAsciiReleaseSigning = listOf(
    releaseStorePassword,
    releaseKeyAlias,
    releaseKeyPassword,
).all { value ->
    value != null && value.isNotEmpty() && value.all { char -> char.code in 32..126 }
}
val useReleaseSigning = releaseKeystore.exists() && hasAsciiReleaseSigning

android {
    namespace = "com.dev.kore.app"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "com.dev.kore.app"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    signingConfigs {
        create("release") {
            storeFile = releaseKeystore
            storePassword = releaseStorePassword
            keyAlias = releaseKeyAlias
            keyPassword = releaseKeyPassword
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
            signingConfig = if (useReleaseSigning) {
                signingConfigs.getByName("release")
            } else {
                logger.warn(
                    "Release signing credentials are missing or not ASCII; using debug signing for the release APK.",
                )
                signingConfigs.getByName("debug")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

}
