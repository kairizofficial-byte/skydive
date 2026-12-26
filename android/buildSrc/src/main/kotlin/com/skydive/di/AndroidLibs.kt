package com.skydive.di

object AndroidLibs {
    object Ktx {
        const val coreKtx = "androidx.core:core-ktx:${Versions.core}"
        const val lifecycleRuntimeKtx = "androidx.lifecycle:lifecycle-runtime-ktx:${Versions.lifecycle}"
        const val activityCompose = "androidx.activity:activity-compose:${Versions.activity}"
    }

    object Compose {
        const val ui = "androidx.compose.ui:ui:${Versions.compose}"
        const val uiTooling = "androidx.compose.ui:ui-tooling:${Versions.compose}"
        const val uiToolingPreview = "androidx.compose.ui:ui-tooling-preview:${Versions.compose}"
        const val material3 = "androidx.compose.material3:material3:${Versions.material}"
        const val materialDynamic = "${Versions.material}:material-dynamic-colors:${Versions.material}"
    }

    object Navigation {
        const val compose = "androidx.navigation:navigation-compose:${Versions.navigation}"
    }

    object Hilt {
        const val hilt = "com.google.dagger:hilt-android:${Versions.hilt}"
        const val hiltNavigation = "androidx.hilt:hilt-navigation-compose:${Versions.hiltNavigation}"
    }

    object Room {
        const val roomRuntime = "androidx.room:room-runtime:${Versions.room}"
        const val roomCompiler = "androidx.room:room-compiler:${Versions.room}"
        const val roomKtx = "androidx.room:room-ktx:${Versions.room}"
    }

    object Retrofit {
        const val retrofit = "com.squareup.retrofit2:retrofit:${Versions.retrofit}"
        const val converterKotlinx = "com.squareup.retrofit2:converter-kotlinx-serialization:${Versions.retrofit}"
        const val okHttp = "com.squareup.okhttp3:okhttp:${Versions.okHttp}"
        const val okHttpLogging = "com.squareup.okhttp3:logging-interceptor:${Versions.okHttp}"
    }

    object Coroutines {
        const val coroutine = "org.jetbrains.kotlinx:kotlinx-coroutines-android:${Versions.coroutine}"
    }

    object Security {
        const val security = "androidx.security:security-crypto:${Versions.security}"
    }

    object Test {
        const val junit = "androidx.test.ext:junit:${Versions.junit}"
        const val espresso = "androidx.test.espresso:espresso-core:${Versions.test}"
        const val mockito = "org.mockito:mockito-core:${Versions.mockito}"
        const val turbine = "app.cash.turbine:turbine:${Versions.turbine}"
    }
}