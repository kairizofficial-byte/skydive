package com.skydive.vault.core.datastore

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.skydive.vault.core.domain.FaithProfile
import com.skydive.vault.core.domain.RoutineProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "user_preferences")

class UserPreferences(private val context: Context) {

    companion object {
        private val FAITH_PROFILE_KEY = stringPreferencesKey("faith_profile")
        private val ROUTINE_PROFILE_KEY = stringPreferencesKey("routine_profile")
        private val ONBOARDING_COMPLETED_KEY = booleanPreferencesKey("onboarding_completed")
    }

    val faithProfile: Flow<FaithProfile> = context.dataStore.data
        .map { preferences ->
            val id = preferences[FAITH_PROFILE_KEY] ?: "neutral"
            FaithProfile.fromId(id)
        }

    val routineProfile: Flow<RoutineProfile> = context.dataStore.data
        .map { preferences ->
            val id = preferences[ROUTINE_PROFILE_KEY] ?: "standard"
            RoutineProfile.fromId(id)
        }

    val onboardingCompleted: Flow<Boolean> = context.dataStore.data
        .map { it[ONBOARDING_COMPLETED_KEY] ?: false }

    suspend fun saveFaithProfile(profile: FaithProfile) {
        context.dataStore.edit { it[FAITH_PROFILE_KEY] = profile.id }
    }

    suspend fun saveRoutineProfile(profile: RoutineProfile) {
        context.dataStore.edit { it[ROUTINE_PROFILE_KEY] = profile.id }
    }

    suspend fun completeOnboarding() {
        context.dataStore.edit { it[ONBOARDING_COMPLETED_KEY] = true }
    }
}