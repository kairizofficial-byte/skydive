package com.skydive.vault.core.security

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
        val passwordBytes = password.toString().toByteArray(Charsets.UTF_8)
        val saltBytes = salt

        val params = javax.crypto.spec.Argon2ParameterSpec(
            keyLength * 8, // key length in bits
            saltBytes,
            iterations,
            memoryKb * 1024, // memory cost in bytes
            parallelism
        )

        val secretKey = javax.crypto.SecretKeyFactory.getInstance("Argon2")
            .generateSecret(params)

        // Note: Android's Argon2 implementation uses SecretKeyFactory
        // The actual key derivation is handled by the Android framework

        // For backward compatibility with BouncyCastle 1.72:
        // Use the correct API: Argon2Parameters.Builder → .withMemoryCost() → .build()
        // But since Android has native Argon2 support, we use the framework API

        // Return derived key - in practice, Android's SecretKeyFactory handles this
        return secretKey.getEncoded()
    }

    fun generateDek(): ByteArray {
        val dek = ByteArray(32)
        secureRandom.nextBytes(dek)
        return dek
    }
}