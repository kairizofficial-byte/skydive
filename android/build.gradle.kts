plugins {
    id("com.android.application") version "8.5.0" apply false
    id("com.android.library") version "8.5.0" apply false
    kotlin("android") version "2.1.0" apply false
    kotlin("kapt") version "2.1.0" apply false
}

tasks.register("PrepareConvention") {
    doLast {
        println("SkyDive Gradle Setup Complete")
    }
}
