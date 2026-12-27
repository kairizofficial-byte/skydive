package com.skydive.vault.core.security

import org.bouncycastle.crypto.generators.Argon2BytesGenerator
import org.bouncycastle.crypto.params.Argon2Parameters
import java.security.SecureRandom

class Argon2Kdf {

    private val secureRandom = SecureRandom()

    fun generateSalt(length: Int = CryptoConstants.SALT_LENGTH): ByteArray {
        val salt = ByteArray(length)
        secureRandom.nextBytes(salt)
        return salt
    }

    fun deriveKey(
        password: CharArray,
        salt: ByteArray,
        keyLength: Int = CryptoConstants.KEY_LENGTH
    ): ByteArray {
        val params = Argon2Parameters.Builder(Argon2Parameters.ARGON2_id)
            .withSalt(salt)
            .withMemoryCost(CryptoConstants.ARGON2_MEMORY_COST)
            .withIterations(CryptoConstants.ARGON2_ITERATIONS)
            .withParallelism(CryptoConstants.ARGON2_PARALLELISM)
            .build()

        val generator = Argon2BytesGenerator()
        generator.init(params)

        val derived = ByteArray(keyLength)
        generator.generateBytes(derived, 0, keyLength)
        return derived
    }

    fun generateDek(): ByteArray {
        val dek = ByteArray(CryptoConstants.KEY_LENGTH)
        secureRandom.nextBytes(dek)
        return dek
    }
}