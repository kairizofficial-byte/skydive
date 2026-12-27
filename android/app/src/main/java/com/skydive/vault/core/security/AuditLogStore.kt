package com.skydive.vault.core.security

import java.io.File
import java.security.MessageDigest
import java.time.Instant
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

/**
 * Append-only hash-chained audit log store.
 *
 * Each entry is written as a JSON line with the following fields:
 * - timestamp: ISO 8601 instant
 * - action: one of "ADD", "UPDATE", "DELETE", "SYNC", "PERMISSION_CHANGE"
 * - actor: the user or system component that performed the action
 * - target: the API key ID or feature that was affected
 * - details: descriptive text (NO secret/API key plaintext)
 * - prev_hash: SHA-256 hash of the previous entry (or genesis hash for first entry)
 * - entry_hash: SHA-256 hash of this complete entry
 *
 * The hash chain ensures: modifying any existing entry breaks the chain,
 * making tampering immediately detectable.
 */
object AuditLogStore {

    private const val GENESIS_HASH = "0000000000000000000000000000000000000000000000000000000000000000"

    /** Path to the audit log file (internal storage, not backed up) */
    private const val LOG_FILE_PATH = "/data/data/com.skydive.vault/files/audit_log.jsonl"

    /** Actions that can be logged */
    enum class Action {
        ADD("ADD"),
        UPDATE("UPDATE"),
        DELETE("DELETE"),
        SYNC("SYNC"),
        PERMISSION_CHANGE("PERMISSION_CHANGE");

        val value: String
        init { this.value = value }

        override fun toString(): String = value
    }

    /** Log an audit entry with hash chaining */
    @JvmSynchronized
    fun logAction(
        action: Action,
        actor: String,
        target: String,
        details: String
    ) {
        // Read previous entry to get its hash
        val prevEntry = readLastEntry()
        val prevHash = if (prevEntry == null) {
            GENESIS_HASH
        } else {
            prevEntry.entryHash
        }

        // Build the entry
        val timestamp = Instant.now().toString()
        val entry = AuditEntry(
            timestamp = timestamp,
            action = action,
            actor = actor,
            target = target,
            details = details,
            prevHash = prevHash
        )

        // Calculate entry hash
        val entryHash = calculateEntryHash(entry)

        // Update entry with its own hash
        val finalEntry = entry.copy(entryHash = entryHash)

        // Append to file
        val file = File(LOG_FILE_PATH)
        val line = gsonToJson(finalEntry)

        // Ensure directory exists
        file.parentFile.mkdirs()

        // Append line (atomic append)
        File(file.path).appendText("$line\n")

        // Maintain max 1000 entries (trim if needed)
        trimOldEntries(file)
    }

    /** Read the last entry from the log */
    @JvmSynchronized
    fun readLastEntry(): AuditEntry? {
        val file = File(LOG_FILE_PATH)
        if (!file.exists() || file.length() == 0) {
            return null
        }

        val lines = file.readLines()
        return lines.lastOrNull().let { line ->
            jsonToGson(line, AuditEntry::class.java)
        }
    }

    /** Verify the entire audit log integrity */
    @JvmSynchronized
    fun verifyIntegrity(): Boolean {
        val file = File(LOG_FILE_PATH)
        if (!file.exists() || file.length() == 0) {
            return true // Empty log is valid
        }

        val lines = file.readLines()
        if (lines.isEmpty()) {
            return true
        }

        var expectedHash = GENESIS_HASH

        for (line in lines) {
            val entry = jsonToGson(line, AuditEntry::class.java) ?: return false

            // Check that prevHash matches expected
            if (entry.prevHash != expectedHash) {
                return false
            }

            // Calculate and check entry hash
            val actualHash = calculateEntryHash(entry)
            if (entry.entryHash != actualHash) {
                return false
            }

            // Next expected hash is this entry's hash
            expectedHash = actualHash
        }

        return true
    }

    /** Trim old entries to keep file manageable */
    @JvmSynchronized
    private fun trimOldEntries(file: File) {
        val lines = file.readLines()
        val maxEntries = 1000

        if (lines.size <= maxEntries) {
            return
        }

        // Keep only the last maxEntries entries
        val trimmed = lines.drop(lines.size - maxEntries)
        file.writeText(trimmed.joinToString("\n") + "\n")
    }

    /** Calculate SHA-256 hash of an audit entry */
    @JvmSynchronized
    private fun calculateEntryHash(entry: AuditEntry): String {
        val json = gsonToJson(entry)
        val mac = Mac.getInstance("HmacSHA256")
        // Use a secret key for the HMAC - this is internal, not user-facing
        val secretKey = SecretKeySpec(
            "skydive-audit-internal-key".toByteArray(),
            "HmacSHA256"
        )
        mac.init(secretKey)
        val hashBytes = mac.doFinal(json.toByteArray())
        return bytesToHex(hashBytes)
    }

    /** Convert byte array to hex string */
    private fun bytesToHex(bytes: ByteArray): String = {
        val hexChars = charArrayOf(
            '0', '1', '2', '3', '4', '5', '6', '7', '8', '9',
            'A', 'B', 'C', 'D', 'E', 'F'
        )
        val hex = StringBuilder(bytes.size * 2)
        for (byte in bytes) {
            hex.append(hexChars[(byte and 0xF0) shr 4])
            hex.append(hexChars[byte and 0x0F])
        }
        return hex.toString()
    }

    /** Gson converter helpers */
    private val gson = java.text.JsonAdapterFactory()

    @JvmSynchronized
    private fun gsonToJson(obj: Any): String {
        return com.google.gson.Gson().toJson(obj)
    }

    @JvmSynchronized
    private fun jsonToGson(json: String, clazz: Class<AuditEntry>): AuditEntry? {
        return com.google.gson.Gson().fromJson(json, clazz)
    }
}

/** Data class representing a single audit log entry */
data class AuditEntry(
    /** ISO 8601 timestamp */
    var timestamp: String = Instant.now().toString(),

    /** Action type: ADD, UPDATE, DELETE, SYNC, PERMISSION_CHANGE */
    var action: AuditLogStore.Action = AuditLogStore.Action.ADD,

    /** Actor: user ID or system component */
    var actor: String = "",

    /** Target: API key ID or feature name */
    var target: String = "",

    /** Details: descriptive text (NO secret/API key plaintext) */
    var details: String = "",

    /** Previous entry's hash (or genesis hash for first entry) */
    var prevHash: String = GENESIS_HASH,

    /** This entry's SHA-256 hash */
    var entryHash: String = ""
) {
    /** Get the hash chain link for this entry */
    fun getChainLink(): String {
        "$prevHash->$entryHash"
    }

    /** Check if this entry is the first (genesis) entry */
    fun isGenesis(): Boolean {
        entryHash == calculateEntryHash(this) && prevHash == GENESIS_HASH
    }
}