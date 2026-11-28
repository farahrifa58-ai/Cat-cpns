package com.example

import com.example.domain.LicenseManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LicenseManagerUnitTest {

    @Test
    fun `generated license codes match CPNS-XXXX-YYYY format and pass validation`() {
        val codes = (1..25).map { LicenseManager.generateCode() }.toSet()
        assertTrue(codes.size >= 20) // unique random payloads

        val formatRegex = Regex("^CPNS-[A-Z0-9]{4}-[A-Z0-9]{4}$")
        codes.forEach { code ->
            assertTrue("Format mismatch: $code", formatRegex.matches(code))
            assertTrue("Generated code failed validation: $code", LicenseManager.validate(code))
        }
    }

    @Test
    fun `validation normalizes lowercase and whitespace`() {
        val validCode = LicenseManager.generateCode()
        val messyInput = "  ${validCode.lowercase()}  "
        assertTrue(LicenseManager.validate(messyInput))
    }

    @Test
    fun `tampered or malformed license codes fail validation`() {
        val validCode = LicenseManager.generateCode()
        val lastChar = validCode.last()
        val alteredChar = if (lastChar == 'A') 'B' else 'A'
        val tampered = validCode.dropLast(1) + alteredChar

        assertNotEquals(validCode, tampered)
        assertFalse(LicenseManager.validate(tampered))
        assertFalse(LicenseManager.validate("CPNS-1234-5678"))
        assertFalse(LicenseManager.validate("INVALID-CODE"))
        assertFalse(LicenseManager.validate(""))
    }

    @Test
    fun `admin PIN check accepts only 031126`() {
        assertTrue(LicenseManager.verifyAdminPin("031126"))
        assertFalse(LicenseManager.verifyAdminPin("031125"))
        assertFalse(LicenseManager.verifyAdminPin(""))
    }

    @Test
    fun `permanent master admin code CPNS-0311-2026 is always valid`() {
        assertTrue(LicenseManager.validate("CPNS-0311-2026"))
        assertTrue(LicenseManager.validate(" cpns-0311-2026 "))
    }

    @Test
    fun `order license mailto uri uses exact developer email and subject`() {
        val uri = LicenseManager.buildOrderLicenseMailtoUri()
        assertTrue(uri.startsWith("mailto:rendykurniawan0311@gmail.com?"))
        assertTrue(
            uri.contains("subject=Pesan%20Kode%20Lisensi%20Simulasi%20CAT%20CPNS%20Full%20Version")
        )
        assertEquals("Pesan Kode Lisensi Simulasi CAT CPNS Full Version", LicenseManager.ORDER_LICENSE_SUBJECT)
    }
}
