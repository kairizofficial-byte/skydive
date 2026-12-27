package com.skydive.vault.core.security

import android.util.Base64
import org.bouncycastle.crypto.CipherParameters
import org.bouncycastle.crypto.engines.AESEngine
import org.bouncycastle.crypto.modes.GCMBlockCipher
import org.bouncycastle.crypto.params.KeyParameter
import org.bouncycastle.crypto.params.ParametersWithIV
import java.nio.ByteBuffer
import java.security.SecureRandom

class AesGcmEncryption {

    private val secureRandom = SecureRandom()

    fun encrypt(plainText: String, dek: ByteArray, aad: ByteArray? = null): String {
        val iv = ByteArray(CryptoConstants.IV_LENGTH)
        secureRandom.nextBytes(iv)

        val cipher = GCMBlockCipher(AESEngine())

        val keyParam: CipherParameters = KeyParameter(dek)
        val paramsWithIV: CipherParameters = ParametersWithIV(keyParam, iv, 0, iv.size)
        cipher.init(true, paramsWithIV)

        // Add AAD if provided (update takes: input, inOff, outLen)
        aad?.let { cipher.update(it, 0, it.size) }

        val plainBytes = plainText.toByteArray(Charsets.UTF_8)
        // outputSize returns maximum cipher text length
        val cipherText = ByteArray(cipher.outputSize(plainBytes.size))

        // update takes (input, inOff, outLen): returns number of bytes written
        val offset = cipher.update(plainBytes, 0, plainBytes.size, cipherText)
        val total = offset + cipher.doFinal(cipherText, offset)

        // Prepend IV to cipher text: IV (12 bytes) + cipher text + auth tag
        val result = ByteArray(CryptoConstants.IV_LENGTH + total)
        System.arraycopy(iv, 0, result, 0, CryptoConstants.IV_LENGTH)
        System.arraycopy(cipherText, 0, result, CryptoConstants.IV_LENGTH, total)

        return Base64.encodeToString(result, Base64.NO_WRAP)
    }

    fun decrypt(encryptedBase64: String, dek: ByteArray, aad: ByteArray? = null): String {
        val combined = Base64.decode(encryptedBase64, Base64.NO_WRAP)

        val iv = combined.copyOfRange(0, CryptoConstants.IV_LENGTH)
        val cipherText = combined.copyOfRange(CryptoConstants.IV_LENGTH, combined.size)

        val cipher = GCMBlockCipher(AESEngine())

        val keyParam: CipherParameters = KeyParameter(dek)
        val paramsWithIV: CipherParameters = ParametersWithIV(keyParam, iv, 0, iv.size)
        cipher.init(false, paramsWithIV)

        // Add AAD if provided
        aad?.let { cipher.update(it, 0, it.size) }

        val plainText = ByteArray(cipher.outputSize(cipherText.size))

        // update takes (input, inOff, outLen): returns number of bytes written
        val offset = cipher.update(cipherText, 0, cipherText.size, plainText)
        val total = offset + cipher.doFinal(plainText, offset)

        return String(plainText, 0, total, Charsets.UTF_8)
    }

    fun generateVpcData(userId: String, providerId: String): ByteArray {
        // AAD = user_id + provider_id for contextual binding
        return "$userId:$providerId".toByteArray(Charsets.UTF_8)
    }
}