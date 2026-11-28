package com.example.domain

import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import java.security.SecureRandom
import java.util.Locale
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

object LicenseManager {
    const val ADMIN_PIN: String = "031126"
    const val MASTER_ADMIN_CODE: String = "CPNS-0311-2026"
    const val CODE_PREFIX: String = "CPNS"
    const val ORDER_EMAIL: String = "rendykurniawan0311@gmail.com"
    const val ORDER_LICENSE_SUBJECT: String = "Pesan Kode Lisensi Simulasi CAT CPNS Full Version"

    private const val SECRET_KEY = "RAFLINE_DEV#CAT_CPNS_031126_OFFLINE_HMAC_SECRET_V1"
    private const val ALPHABET = "23456789ABCDEFGHJKLMNPQRSTUVWXYZ" // 32 unambiguous chars
    private val CODE_REGEX = Regex("^CPNS-([A-Z0-9]{4})-([A-Z0-9]{4})$")
    private val secureRandom = SecureRandom()

    fun normalize(raw: String): String {
        val cleaned = raw.trim()
            .uppercase(Locale.US)
            .replace(" ", "")
        return cleaned
    }

    fun validate(rawCode: String): Boolean {
        val normalized = normalize(rawCode)
        if (constantTimeEquals(normalized, MASTER_ADMIN_CODE)) return true
        val match = CODE_REGEX.matchEntire(normalized) ?: return false
        val payload = match.groupValues[1]
        val providedChecksum = match.groupValues[2]
        val expectedChecksum = computeChecksum(payload)
        return constantTimeEquals(providedChecksum, expectedChecksum)
    }

    fun generateCode(): String {
        val payload = buildString(4) {
            repeat(4) {
                append(ALPHABET[secureRandom.nextInt(ALPHABET.length)])
            }
        }
        val checksum = computeChecksum(payload)
        return "$CODE_PREFIX-$payload-$checksum"
    }

    fun verifyAdminPin(pin: String): Boolean {
        return constantTimeEquals(pin.trim(), ADMIN_PIN)
    }

    fun buildOrderLicenseMailtoUri(): String {
        val encodedSubject = encodeQueryValue(ORDER_LICENSE_SUBJECT)
        val encodedBody = encodeQueryValue(
            "Halo Admin Rafline Dev,\n\nSaya ingin memesan Kode Lisensi untuk mengaktifkan Aplikasi Simulasi CAT CPNS Full Version."
        )
        return "mailto:$ORDER_EMAIL?subject=$encodedSubject&body=$encodedBody"
    }

    internal fun computeChecksum(payload: String): String {
        val mac = Mac.getInstance("HmacSHA256")
        val keySpec = SecretKeySpec(SECRET_KEY.toByteArray(StandardCharsets.UTF_8), "HmacSHA256")
        mac.init(keySpec)
        val digest = mac.doFinal("$CODE_PREFIX:$payload".toByteArray(StandardCharsets.UTF_8))

        return buildString(4) {
            for (i in 0 until 4) {
                val index = (digest[i].toInt() and 0xFF) % ALPHABET.length
                append(ALPHABET[index])
            }
        }
    }

    private fun constantTimeEquals(a: String, b: String): Boolean {
        if (a.length != b.length) return false
        var diff = 0
        for (i in a.indices) {
            diff = diff or (a[i].code xor b[i].code)
        }
        return diff == 0
    }

    private fun encodeQueryValue(value: String): String {
        return URLEncoder.encode(value, StandardCharsets.UTF_8.name()).replace("+", "%20")
    }
}
