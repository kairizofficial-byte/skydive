package com.skydive.vault.core.domain

/**
 * Represents user's faith/religious profile for personalized scheduling.
 * Determines which prayer times, religious events, and reminders to show.
 */
enum class FaithProfile(val id: String, val displayName: String, val showsPrayerTimes: Boolean) {
    ISLAM("islamic", "Islam", true),
    CHRISTIAN("christian", "Christian", false),
    CATHOLIC("catholic", "Catholic", false),
    HINDU("hindu", "Hindu", false),
    BUDDHIST("buddhist", "Buddhist", false),
    CONFUCIAN("confucian", "Confucian", false),
    NEUTRAL_OFF("neutral", "Neutral/Agnostic", false);

    companion object {
        fun fromString(value: String?): FaithProfile = when (value?.lowercase()) {
            "islamic" -> ISLAM
            "christian" -> CHRISTIAN
            "catholic" -> CATHOLIC
            "hindu" -> HINDU
            "buddhist" -> BUDDHIST
            "confucian" -> CONFUCIAN
            else -> NEUTRAL_OFF
        }

        fun fromId(id: String): FaithProfile = when (id) {
            "islamic" -> ISLAM
            "christian" -> CHRISTIAN
            "catholic" -> CATHOLIC
            "hindu" -> HINDU
            "buddhist" -> BUDDHIST
            "confucian" -> CONFUCIAN
            else -> NEUTRAL_OFF
        }
    }
}