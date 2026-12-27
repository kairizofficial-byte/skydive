package com.skydive.vault.core.security

import android.content.Context
import android.util.Base64

class SecureStorage(private val context: Context) {

    private val prefs = context.getSharedPreferences(CryptoConstants.PREFS_NAME, Context.MODE_PRIVATE)
    private val argon2Kdf = Argon2Kdf()
    private val aesGcm = AesGcmEncryption()

    fun storeMasterKey(encryptedDekBase64: String) {
        prefs.edit()
            .putString("encrypted_dek", encryptedDekBase64)
            .apply()
    }

    fun edit(): android.content.SharedPreferences.Editor {
        return prefs.edit()
    }

    fun retrieveMasterKey(): String? {
        return prefs.getString("encrypted_dek", null)
    }

    fun storeSalt(saltBase64: String) {
        prefs.edit()
            .putString("salt", saltBase64)
            .apply()
    }

    fun retrieveSalt(): String? {
        return prefs.getString("salt", null)
    }

    fun storeUserId(userId: String) {
        prefs.edit()
            .putString("user_id", userId)
            .apply()
    }

    fun retrieveUserId(): String? {
        return prefs.getString("user_id", null)
    }

    fun storeRecoveryCode(code: String) {
        prefs.edit()
            .putString("recovery_code", code)
            .apply()
    }

    fun retrieveRecoveryCode(): String? {
        return prefs.getString("recovery_code", null)
    }

    fun storeEncryptedApiKey(providerId: String, encryptedKeyBase64: String) {
        prefs.edit()
            .putString("api_key_$providerId", encryptedKeyBase64)
            .apply()
    }

    fun retrieveEncryptedApiKey(providerId: String): String? {
        return prefs.getString("api_key_$providerId", null)
    }

    fun clearSecureStorage() {
        prefs.edit().clear().apply()
    }

    fun isEmpty(): Boolean {
        return prefs.all.isEmpty()
    }

    fun getBoolean(key: String, default: Boolean = false): Boolean {
        return prefs.getBoolean(key, default)
    }
}