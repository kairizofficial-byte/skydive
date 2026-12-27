package com.skydive.vault.core.security

import java.security.SecureRandom

class RecoveryCodeGenerator {

    private val secureRandom = SecureRandom()

    fun generateRecoveryCode(length: Int = 12): String {
        val chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789" // No O, 0, I, 1 to avoid confusion
        val code = CharArray(length)

        for (i in 0 until length) {
            code[i] = chars[secureRandom.nextInt(chars.length)]
        }

        // Add groups for readability: XXXX-XXXX-XXXX
        return "${code.sliceArray(0..3).concatToString()}-${
            code.sliceArray(4..7).concatToString()
        }-${
            code.sliceArray(8 until length).concatToString()
        }"
    }

    fun validateRecoveryCode(code: String, expectedCode: String): Boolean {
        // Normalize codes: remove dashes, convert to uppercase
        val normalizedCode = code.uppercase().replace("-", "")
        val normalizedExpected = expectedCode.uppercase().replace("-", "")

        return normalizedCode == normalizedExpected && normalizedCode.length == 12
    }
}