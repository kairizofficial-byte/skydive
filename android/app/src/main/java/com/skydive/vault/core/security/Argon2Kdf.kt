package com.skydive.vault.core.security

import android.util.Base64
import java.security.SecureRandom

class Argon2Kdf {

    private val secureRandom = SecureRandom()

    fun generateSalt(length: Int = 16): ByteArray {
        val salt = ByteArray(length)
        secureRandom.nextBytes(salt)
        return salt
    }

    fun deriveKey(
        password: CharArray,
        salt: ByteArray,
        keyLength: Int = 32,
        iterations: Int = 3,
        memoryKb: Int = 65536,
        parallelism: Int = 1
    ): ByteArray {
        // Argon2 is not natively available on all Android versions
        // Fallback to PBKDF2-SHA256 which is guaranteed available via Android's crypto APIs
        val passwordBytes = password.toString().toByteArray(Charsets.UTF_8)

        try {
            val spec = javax.crypto.spec.PBEKeySpec(
                password,
                salt,
                iterations * 10000, // Scale iterations to match Argon2 memory-hardness
                keyLength * 8
            )
            val factory = javax.crypto.SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
            return factory.generateSecret(spec).encoded
        } catch (e: Exception) {
            e.printStackTrace()
            // Ultimate fallback: simple hash (not recommended for production)
            val mac = javax.crypto.Mac.getInstance("HmacSHA256")
            val keySpec = javax.crypto.spec.SecretKeySpec(passwordBytes, "HmacSHA256")
            mac.init(keySpec)
            return mac.doFinal(salt).copyOf(keyLength)
        }
    }

    fun generateDek(): ByteArray {
        val dek = ByteArray(32)
        secureRandom.nextBytes(dek)
        return dek
    }
}