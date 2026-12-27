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
        const val AUTH_TAG_LENGTH_BITS = 128
    }

    fun encrypt(plainText: String, dek: ByteArray, aad: ByteArray? = null): String {
        val iv = ByteArray(IV_LENGTH)
        secureRandom.nextBytes(iv)

        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        val keySpec = SecretKeySpec(dek, "AES")
        val paramSpec = GCMParameterSpec(AUTH_TAG_LENGTH_BITS, iv)

        cipher.init(Cipher.ENCRYPT_MODE, keySpec, paramSpec)

        // Process AAD if provided
        aad?.let { cipher.updateAAD(it) }

        val plainBytes = plainText.toByteArray(Charsets.UTF_8)
        val cipherText = cipher.doFinal(plainBytes)

        // Prepend IV to cipher text: IV (12 bytes) + cipher text (includes auth tag at end)
        val result = ByteArray(IV_LENGTH + cipherText.size)
        System.arraycopy(iv, 0, result, 0, IV_LENGTH)
        System.arraycopy(cipherText, 0, result, IV_LENGTH, cipherText.size)

        return Base64.encodeToString(result, Base64.NO_WRAP)
    }

    fun decrypt(encryptedBase64: String, dek: ByteArray, aad: ByteArray? = null): String {
        val combined = Base64.decode(encryptedBase64, Base64.NO_WRAP)

        val iv = combined.copyOfRange(0, IV_LENGTH)
        val cipherText = combined.copyOfRange(IV_LENGTH, combined.size)

        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        val keySpec = SecretKeySpec(dek, "AES")
        val paramSpec = GCMParameterSpec(AUTH_TAG_LENGTH_BITS, iv)

        cipher.init(Cipher.DECRYPT_MODE, keySpec, paramSpec)

        // Process AAD if provided
        aad?.let { cipher.updateAAD(it) }

        val plainBytes = cipher.doFinal(cipherText)

        return String(plainBytes, 0, plainBytes.size, Charsets.UTF_8)
    }

    fun generateVpcData(userId: String, providerId: String): ByteArray {
        // AAD = user_id + provider_id for contextual binding
        return "$userId:$providerId".toByteArray(Charsets.UTF_8)
    }
}