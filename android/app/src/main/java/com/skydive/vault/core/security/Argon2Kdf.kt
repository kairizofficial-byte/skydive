package com.skydive.vault.core.security

import android.util.Base64
import org.bouncycastle.crypto.generators.Argon2BytesGenerator
import org.bouncycastle.crypto.params.Argon2Parameters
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
        val params = Argon2Parameters.Builder(Argon2Parameters.ARGON2_id)
            .withSalt(salt)
            .withMemory(memoryKb)
            .withIterations(iterations)
            .withParallelism(parallelism)
            .build()

        val generator = Argon2BytesGenerator()
        generator.init(params)

        val passwordBytes = password.toString().toByteArray(Charsets.UTF_8)
        val derived = ByteArray(keyLength)
        generator.generateBytes(passwordBytes, derived)

        return derived
    }

    fun generateDek(): ByteArray {
        val dek = ByteArray(32)
        secureRandom.nextBytes(dek)
        return dek
    }
}