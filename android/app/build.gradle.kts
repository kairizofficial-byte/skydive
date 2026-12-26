plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("kotlin-kapt")
    id("dagger.hilt.android.plugin")
    id("com.google.gms.google-services") apply false
}

android {
    namespace = "com.skydive.vault"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.skydive.vault"
        minSdk = 29
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"

        testInstrumentationRunner = "com.skydive.vault.custom.SkyDiveTestRunner"
        vectorDrawables {
            useSupportLibrary = true
        }

        // Enable Java 17 for Kotlin 2.1+
        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_17
            targetCompatibility = JavaVersion.VERSION_17
        }
        kotlinOptions {
            jvmTarget = "17"
        }

        // Build config for environment variables
        buildConfig {
            createField("String", "API_BASE_URL", "\"https://api.skydive.vault\"")
            createField("boolean", "IS_DEBUG", "true")
        }
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = Versions.compose
    }

    packagingOptions {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    testOptions {
        execution = "ANDROIDX_TEST_ORCHESTRATOR"
    }

    kotlin {
        jvmToolchain(17)
    }
}

dependencies {
    implementation(AndroidLibs.Ktx.coreKtx)
    implementation(AndroidLibs.Ktx.lifecycleRuntimeKtx)
    implementation(AndroidLibs.Ktx.activityCompose)

    // Compose
    implementation(AndroidLibs.Compose.ui)
    implementation(AndroidLibs.Compose.uiTooling)
    implementation(AndroidLibs.Compose.uiToolingPreview)
    implementation(AndroidLibs.Compose.material3)

    // Navigation
    implementation(AndroidLibs.Navigation.compose)

    // Hilt DI
    implementation(AndroidLibs.Hilt.hilt)
    implementation(AndroidLibs.Hilt.hiltNavigation)

    // Room Database
    implementation(AndroidLibs.Room.roomRuntime)
    kapt(AndroidLibs.Room.roomCompiler)
    implementation(AndroidLibs.Room.roomKtx)

    // Retrofit & Networking
    implementation(AndroidLibs.Retrofit.retrofit)
    implementation(AndroidLibs.Retrofit.okHttp)
    implementation(AndroidLibs.Retrofit.okHttpLogging)

    // Coroutines
    implementation(AndroidLibs.Coroutines.coroutine)

    // Security (Android Security Crypto)
    implementation(AndroidLibs.Security.security)

    // Testing
    testImplementation(AndroidLibs.Test.junit)
    androidTestImplementation(AndroidLibs.Test.junit)
    androidTestImplementation(AndroidLibs.Test.espresso)
    androidTestImplementation(AndroidLibs.Test.mockito)
    androidTestImplementation(AndroidLibs.Test.turbine)
    androidTestImplementation("androidx.test:runner:1.6.1")
    androidTestUtil("androidx.test:orchestrator:1.6.1")

    // Debug
    debugImplementation(AndroidLibs.Compose.uiTooling)
}

kapt {
    correctErrorTypes = true
}

hilt {
    enableManifestInjection = true
}
