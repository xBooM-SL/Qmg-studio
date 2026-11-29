plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

// version comes from the workflow: APP_VERSION (1.yymmdd.hhmm) and APP_CODE (always grows)
val verName: String = System.getenv("APP_VERSION") ?: "1.0"
val verCode: Int = System.getenv("APP_CODE")?.toIntOrNull() ?: 1000   // minutes since 2025-01-01, set by the workflow

// Private signing key: the workflow decodes it from GitHub Secrets into QMG_KEYSTORE. No key is stored in the repo.
val envKeystore: String? = System.getenv("QMG_KEYSTORE")?.takeIf { it.isNotBlank() }

android {
    namespace = "com.namal.qmgstudio"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.namal.qmgstudio"
        minSdk = 29
        targetSdk = 34
        versionCode = verCode
        versionName = verName
        ndk { abiFilters += listOf("arm64-v8a") }
    }

    externalNativeBuild {
        cmake {
            path = file("src/main/cpp/CMakeLists.txt")
            version = "3.22.1"
        }
    }

    signingConfigs {
        create("qmg") {
            if (envKeystore != null) {
                storeFile = file(envKeystore)
                storePassword = System.getenv("QMG_STORE_PASSWORD")
                keyAlias = System.getenv("QMG_KEY_ALIAS")
                keyPassword = System.getenv("QMG_KEY_PASSWORD")
            }
            enableV1Signing = true
            enableV2Signing = true
            enableV3Signing = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            if (envKeystore != null) signingConfig = signingConfigs.getByName("qmg")
        }
        debug {
            if (envKeystore != null) signingConfig = signingConfigs.getByName("qmg")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    lint {
        abortOnError = false
        checkReleaseBuilds = false
    }
    buildFeatures { compose = true }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.09.00"))
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-compose:1.9.2")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.material3:material3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
    implementation("androidx.work:work-runtime-ktx:2.9.1")
}
