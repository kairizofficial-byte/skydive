package com.skydive.di

import com.android.build.api.variant.ApplicationVariantsListener
import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidApplicationPlugin : Plugin<Project>, ApplicationVariantsListener {
    override fun apply(project: Project) {
        // Plugin application handled by settings
    }

    override fun fromVariant(variant: com.android.build.api.variant.Variant) {
        // Configure application variants
    }
}
