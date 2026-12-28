package com.skydive.vault.core.faith

import android.content.Context
import android.content.SharedPreferences
import com.skydive.vault.core.domain.FaithProfile

class FaithPreferenceManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("skydive_faith_prefs", Context.MODE_PRIVATE)

    fun getActiveProfile(): FaithProfile {
        val value = prefs.getString("active_faith_profile", FaithProfile.ISLAM.name)
        return FaithProfile.fromString(value)
    }

    fun setActiveProfile(profile: FaithProfile) {
        prefs.edit().putString("active_faith_profile", profile.name).apply()
    }
}
