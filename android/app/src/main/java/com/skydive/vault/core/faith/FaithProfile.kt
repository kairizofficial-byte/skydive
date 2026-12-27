package com.skydive.vault.core.faith

enum class FaithProfile(val displayName: String, val showPrayerTimes: Boolean) {
    ISLAM("Islam (Kemenag RI)", true),
    CHRISTIAN("Christian", false),
    CATHOLIC("Catholic", false),
    HINDU("Hindu", false),
    BUDDHIST("Buddhist", false),
    CONFUCIAN("Confucian", false),
    NEUTRAL_OFF("Neutral / Off", false);

    companion object {
        fun fromString(value: String?): FaithProfile {
            return entries.find { it.name.equals(value, ignoreCase = true) } ?: ISLAM
        }
    }
}
