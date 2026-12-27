package com.skydive.vault.core.security

object CryptoConstants {
    const val SALT_LENGTH = 32
    const val MEK_LENGTH = 32
    const val KEY_LENGTH = 32
    const val IV_LENGTH = 12
    const val TAG_LENGTH = 16

    const val PBKDF2_ITERATIONS = 100000
    const val ARGON2_MEMORY_COST = 65536
    const val ARGON2_ITERATIONS = 3
    const val ARGON2_PARALLELISM = 4

    const val ANDROID_KEYSTORE_ALIAS_PREFIX = "skydive_"
    const val PREFS_NAME = "skydive_crypto_prefs"
}