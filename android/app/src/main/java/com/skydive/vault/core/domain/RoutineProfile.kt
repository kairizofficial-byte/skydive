package com.skydive.vault.core.domain

/**
 * Represents user's routine/day pattern for personalized AI scheduling.
 * Maps to work/rest/sleep cycles for optimal reminder timing.
 */
enum class RoutineProfile(val id: String, val displayName: String) {
    MORNING_PERSON("morning", "Morning Person", sleepStartHour = 22, wakeHour = 6),
    NIGHT_OWL("night", "Night Owl", sleepStartHour = 1, wakeHour = 9),
    STANDARD("standard", "Standard Schedule", sleepStartHour = 23, wakeHour = 7),
    RELAXED("relaxed", "Relaxed Pace", sleepStartHour = 0, wakeHour = 8),
    PRODUCTIVE("productive", "Productive Focus", sleepStartHour = 23, wakeHour = 6);

    private constructor(
        val id: String,
        val displayName: String,
        private val sleepStartHour: Int,
        private val wakeHour: Int
    ) {
        val sleepDuration = 24 - (wakeHour - sleepStartHour)
    }

    companion object {
        fun fromId(id: String): RoutineProfile = when (id) {
            "morning" -> MORNING_PERSON
            "night" -> NIGHT_OWL
            "relaxed" -> RELAXED
            "productive" -> PRODUCTIVE
            else -> STANDARD
        }
    }
}