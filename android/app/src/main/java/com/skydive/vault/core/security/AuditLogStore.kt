package com.skydive.vault.core.security

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.File
import java.security.MessageDigest
import java.time.Instant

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

    private val gson = Gson()

    /** Actions that can be logged */
    enum class Action(val value: String) {
        ADD("ADD"),
        UPDATE("UPDATE"),
        DELETE("DELETE"),
        SYNC("SYNC"),
        PERMISSION_CHANGE("PERMISSION_CHANGE");
    }

    /** Log an audit entry with hash chaining */
    @Synchronized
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
            action = action.value,
            actor = actor,
            target = target,
            details = details,
            prevHash = prevHash
        )

        // Calculate entry hash (SHA-256 of the JSON representation)
        val entryHash = calculateEntryHash(entry)

        // Update entry with its own hash
        val finalEntry = entry.copy(entryHash = entryHash)

        // Append to file
        val file = File(LOG_FILE_PATH)
        val json = gson.toJson(finalEntry)

        // Ensure directory exists
        file.parentFile.mkdirs()

        // Append line (atomic append)
        file.appendText("$json\n")
    }

    /** Read the last entry from the log */
    @Synchronized
    fun readLastEntry(): AuditEntry? {
        val file = File(LOG_FILE_PATH)
        if (!file.exists() || file.length() == 0L) {
            return null
        }

        val lines = file.readLines()
        val lastLine = lines.lastOrNull() ?: return null
        return gson.fromJson(lastLine, AuditEntry::class.java)
    }

    /** Verify the entire audit log integrity */
    @Synchronized
    fun verifyIntegrity(): Boolean {
        val file = File(LOG_FILE_PATH)
        if (!file.exists() || file.length() == 0L) {
            return true // Empty log is valid
        }

        val lines = file.readLines()
        if (lines.isEmpty()) {
            return true
        }

        var expectedHash = GENESIS_HASH

        for (line in lines) {
            val entry = gson.fromJson(line, AuditEntry::class.java) ?: return false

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

    /** Calculate SHA-256 hash of an audit entry */
    @Synchronized
    private fun calculateEntryHash(entry: AuditEntry): String {
        val json = gson.toJson(entry)
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest(json.toByteArray())
        return bytesToHex(hashBytes)
    }

    /** Convert byte array to hex string */
    private fun bytesToHex(bytes: ByteArray): String {
        val hexChars = charArrayOf(
            '0', '1', '2', '3', '4', '5', '6', '7', '8', '9',
            'A', 'B', 'C', 'D', 'E', 'F'
        )
        val hex = StringBuilder(bytes.size * 2)
        for (byte in bytes) {
            hex.append(hexChars[(byte.toInt() and 0xF0) shr 4])
            hex.append(hexChars[byte.toInt() and 0x0F])
        }
        return hex.toString()
    }

    /** Calculate SHA-256 hash for an audit entry (used by AuditEntry.isGenesis) */
    fun calculateHash(entry: AuditEntry): String {
        val json = gson.toJson(entry.copy(entryHash = ""))
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest(json.toByteArray())
        return hashBytes.joinToString("") { "%02x".format(it) }
    }
}

/** Data class representing a single audit log entry */
data class AuditEntry(
    /** ISO 8601 timestamp */
    var timestamp: String = Instant.now().toString(),

    /** Action type: ADD, UPDATE, DELETE, SYNC, PERMISSION_CHANGE */
    var action: String = AuditLogStore.Action.ADD.value,

    /** Actor: user ID or system component */
    var actor: String = "",

    /** Target: API key ID or feature name */
    var target: String = "",

    /** Details: descriptive text (NO secret/API key plaintext) */
    var details: String = "",

    /** Previous entry's hash (or genesis hash for first entry) */
    var prevHash: String = "",

    /** This entry's SHA-256 hash */
    var entryHash: String = ""
) {
    /** Get the hash chain link for this entry */
    fun getChainLink(): String = "$prevHash->$entryHash"

    /** Check if this entry is the first (genesis) entry */
    fun isGenesis(): Boolean = entryHash == AuditLogStore.calculateHash(this) && prevHash == "0000000000000000000000000000000000000000000000000000000000000000"
}