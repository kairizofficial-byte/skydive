package com.skydive.vault.core.domain

/**
 * Represents user's routine/day pattern for personalized AI scheduling.
 * Maps to work/rest/sleep cycles for optimal reminder timing.
 */
enum class RoutineProfile(val id: String, val displayName: String) {
    MORNING_PERSON("morning", "Pagi — Bangun 6 pagi"),
    NIGHT_OWL("night", "Malam — Bangun 9 pagi"),
    STANDARD("standard", "Standar — Bangun 7 pagi"),
    RELAXED("relaxed", "Relaksasi — Bangun 8 pagi"),
    PRODUCTIVE("productive", "Produktif — Bangun 6 pagi");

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