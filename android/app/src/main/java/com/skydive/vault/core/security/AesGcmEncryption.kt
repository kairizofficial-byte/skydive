package com.skydive.vault.core.security

import android.util.Base64
import javax.crypto.Cipher
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec
import java.security.SecureRandom

class AesGcmEncryption {

    private val secureRandom = SecureRandom()

    companion object {
        const val IV_LENGTH = 12
        const val AUTH_TAG_LENGTH = 16
    }

    fun encrypt(plainText: String, dek: ByteArray, aad: ByteArray? = null): String {
        val iv = ByteArray(IV_LENGTH)
        secureRandom.nextBytes(iv)

        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        val keySpec = SecretKeySpec(dek, "AES")
        val paramSpec = GCMParameterSpec(AUTH_TAG_LENGTH * 8, iv, 0, IV_LENGTH)

        cipher.init(Cipher.ENCRYPT_MODE, keySpec, paramSpec)

        // Process AAD if provided
        aad?.let { cipher.updateAAD(0, aad.size, it) }

        val plainBytes = plainText.toByteArray(Charsets.UTF_8)
        cipher.doFinal(plainBytes) // Initialize output buffer

        val cipherText = cipher.doFinal(plainBytes)

        // Prepend IV to cipher text: IV (12 bytes) + cipher text + auth tag (automatically appended)
        val result = ByteArray(IV_LENGTH + cipherText.size + AUTH_TAG_LENGTH)
        System.arraycopy(iv, 0, result, 0, IV_LENGTH)
        System.arraycopy(cipherText, 0, result, IV_LENGTH, cipherText.size)

        // Note: Android's GCM automatically appends the auth tag after doFinal()
        // The total result is: IV || cipherText || authTag

        return Base64.encodeToString(result, Base64.NO_WRAP)
    }

    fun decrypt(encryptedBase64: String, dek: ByteArray, aad: ByteArray? = null): String {
        val combined = Base64.decode(encryptedBase64, Base64.NO_WRAP)

        val iv = combined.copyOfRange(0, IV_LENGTH)
        val authTag = combined.copyOfRange(
            IV_LENGTH + combined.size - AUTH_TAG_LENGTH,
            combined.size
        )
        val cipherText = combined.copyOfRange(IV_LENGTH, combined.size - AUTH_TAG_LENGTH)

        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        val keySpec = SecretKeySpec(dek, "AES")
        val paramSpec = GCMParameterSpec(AUTH_TAG_LENGTH * 8, iv, 0, IV_LENGTH)

        cipher.init(Cipher.DECRYPT_MODE, keySpec, paramSpec)

        // Process AAD if provided
        aad?.let { cipher.updateAAD(0, aad.size, it) }

        // Set the expected auth tag length before doFinal
        // In Android, we need to handle this differently
        // The cipherText already excludes the auth tag, so we just decrypt

        val plainBytes = cipher.doFinal(cipherText)

        return String(plainBytes, 0, plainBytes.size, Charsets.UTF_8)
    }

    fun generateVpcData(userId: String, providerId: String): ByteArray {
        // AAD = user_id + provider_id for contextual binding
        return "$userId:$providerId".toByteArray(Charsets.UTF_8)
    }
}