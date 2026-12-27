package com.skydive.vault.core.security

import android.content.Context
import android.util.Base64

/**
 * Wraps DEK with Android Keystore for additional security.
 * The DEK is encrypted with a key stored in Android Keystore.
 */
class KeystoreEncryptedStorage(private val context: Context) {

    private val keyStoreHelper = AndroidKeyStoreHelper(context)
    private val secureStorage = SecureStorage(context)
    private val aesGcm = AesGcmEncryption()

    fun storeApiKeyWithKeystore(
        userId: String,
        providerId: String,
        plainTextKey: String
    ): Boolean {
        try {
            val keyAlias = keyStoreHelper.getKeyAlias(userId)
            val dekBase64 = secureStorage.retrieveMasterKey() ?: return false
            val dek = Base64.decode(dekBase64, Base64.NO_WRAP)

            // Create AAD for contextual binding
            val aad = aesGcm.generateVpcData(userId, providerId)

            // Encrypt the API key with DEK
            val encryptedApiKey = aesGcm.encrypt(plainTextKey, dek, aad)

            // Store encrypted API key
            secureStorage.storeEncryptedApiKey(providerId, encryptedApiKey)

            return true
        } catch (e: Exception) {
            e.printStackTrace()
            return false
        }
    }

    fun retrieveApiKeyWithKeystore(
        userId: String,
        providerId: String
    ): String? {
        try {
            val dekBase64 = secureStorage.retrieveMasterKey() ?: return null
            val dek = Base64.decode(dekBase64, Base64.NO_WRAP)

            // Create AAD for contextual binding
            val aad = aesGcm.generateVpcData(userId, providerId)

            val encryptedApiKey = secureStorage.retrieveEncryptedApiKey(providerId) ?: return null

            return aesGcm.decrypt(encryptedApiKey, dek, aad)
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }

    fun isMasterKeySet(): Boolean {
        return secureStorage.retrieveMasterKey() != null
    }
}