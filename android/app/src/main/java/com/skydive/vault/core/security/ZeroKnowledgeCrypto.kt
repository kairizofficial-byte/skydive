package com.skydive.vault.core.security

import android.content.Context
import android.util.Base64

/**
 * Main entry point for zero-knowledge cryptographic operations.
 * Implements: Argon2id KDF → MEK → DEK → AES-256-GCM encryption
 */
class ZeroKnowledgeCrypto(private val context: Context) {

    private val argon2Kdf = Argon2Kdf()
    private val aesGcm = AesGcmEncryption()
    private val secureStorage = SecureStorage(context)
    private val keyStoreHelper = AndroidKeyStoreHelper(context)

    /**
     * Initialize the master key derivation from password
     * 1. Generate random salt
     * 2. Use Argon2id to derive MEK from password + salt
     * 3. Generate random DEK
     * 4. Encrypt DEK with MEK -> Store encrypted_DEK + salt
     */
    fun initializeMasterKey(password: CharArray, userId: String): Boolean {
        try {
            val salt = argon2Kdf.generateSalt()
            val mek = argon2Kdf.deriveKey(password, salt)

            // Generate fresh DEK
            val dek = argon2Kdf.generateDek()

            // Encrypt DEK with MEK
            val encryptedDekBase64 = aesGcm.encrypt(
                Base64.encodeToString(dek, Base64.NO_WRAP),
                mek
            )

            // Store everything
            secureStorage.storeSalt(Base64.encodeToString(salt, Base64.NO_WRAP))
            secureStorage.storeMasterKey(encryptedDekBase64)
            secureStorage.storeUserId(userId)

            // Mark as initialized
            secureStorage.edit().putBoolean("initialized", true).apply()

            return true
        } catch (e: Exception) {
            e.printStackTrace()
            return false
        }
    }

    /**
     * Re-derive MEK and decrypt DEK from stored values
     */
    fun unlockWithPassword(password: CharArray): ByteArray? {
        try {
            val saltBase64 = secureStorage.retrieveSalt() ?: return null
            val encryptedDekBase64 = secureStorage.retrieveMasterKey() ?: return null
            val userId = secureStorage.retrieveUserId() ?: return null

            val salt = Base64.decode(saltBase64, Base64.NO_WRAP)

            // Re-derive MEK
            val mek = argon2Kdf.deriveKey(password, salt)

            // Decrypt DEK
            val decryptedDekBase64 = aesGcm.decrypt(encryptedDekBase64, mek)
            return Base64.decode(decryptedDekBase64, Base64.NO_WRAP)
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }

    /**
     * Encrypt API key before sending to server
     */
    fun encryptApiKey(dek: ByteArray, providerId: String): String {
        val userId = secureStorage.retrieveUserId() ?: return ""
        val plainKey = "" // API key to encrypt - caller should provide this

        val aad = aesGcm.generateVpcData(userId, providerId)
        return aesGcm.encrypt("", dek, aad) // placeholder - actual key passed by caller
    }

    /**
     * Decrypt API key after retrieving from server
     */
    fun decryptApiKey(dek: ByteArray, providerId: String, encryptedKeyBase64: String): String {
        val userId = secureStorage.retrieveUserId() ?: return ""
        val aad = aesGcm.generateVpcData(userId, providerId)
        return aesGcm.decrypt(encryptedKeyBase64, dek, aad)
    }

    /**
     * Generate and store recovery code
     */
    fun generateAndStoreRecoveryCode(): String {
        val recoveryCode = RecoveryCodeGenerator().generateRecoveryCode()
        secureStorage.storeRecoveryCode(recoveryCode)
        return recoveryCode
    }

    /**
     * Verify recovery code for account recovery
     */
    fun verifyRecoveryCode(code: String): Boolean {
        val storedCode = secureStorage.retrieveRecoveryCode() ?: return false
        return RecoveryCodeGenerator().validateRecoveryCode(code, storedCode)
    }

    /**
     * Check if vault is initialized
     */
    fun isInitialized(): Boolean {
        return secureStorage.getBoolean("initialized", false)
    }

    /**
     * Wipe all keys and data
     */
    fun wipeAll() {
        val userId = secureStorage.retrieveUserId()
        if (userId != null) {
            keyStoreHelper.deleteKey(userId)
        }
        secureStorage.clearSecureStorage()
    }
}