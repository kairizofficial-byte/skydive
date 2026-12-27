package com.skydive.vault.core.security

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import java.security.KeyStore
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey

class AndroidKeyStoreHelper(private val context: Context) {

    private val keyStore = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }

    fun getKeyAlias(userId: String): String {
        return "${CryptoConstants.ANDROID_KEYSTORE_ALIAS_PREFIX}${userId}"
    }

    fun isKeyExists(userId: String): Boolean {
        val alias = getKeyAlias(userId)
        return try {
            keyStore.getKey(alias, null) != null
        } catch (e: Exception) {
            false
        }
    }

    fun generateOrRetrieveKey(userId: String): SecretKey {
        val alias = getKeyAlias(userId)

        // Check if key already exists
        if (isKeyExists(userId)) {
            return (keyStore.getKey(alias, null) as SecretKey).apply {
                // Store public key or DEK encrypted with this key
            }
        }

        // Generate new key
        val spec = KeyGenParameterSpec.Builder(
            alias,
            KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
        )
            .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
            .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
            .setKeySize(256)
            .setUserAuthenticationRequired(false)
            .build()

        val keyGenerator = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore")
        keyGenerator.init(spec)
        return keyGenerator.generateKey()
    }

    fun deleteKey(userId: String): Boolean {
        val alias = getKeyAlias(userId)
        return try {
            keyStore.deleteEntry(alias)
            true
        } catch (e: Exception) {
            false
        }
    }
}