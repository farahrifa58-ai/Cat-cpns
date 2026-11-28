package com.example

import com.example.domain.TrialLockReason
import com.example.domain.TrialPolicy
import com.example.viewmodel.AppUiState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TrialPolicyUnitTest {

    @Test
    fun `full version requires license activation until activated`() {
        val unactivated = AppUiState(
            isLoading = false,
            isTrialVersion = false,
            isLicenseActivated = false
        )
        assertTrue(unactivated.requiresLicenseActivation)
        assertFalse(unactivated.isTrialHardLocked)

        val activated = unactivated.copy(
            isLicenseActivated = true,
            activatedLicenseCode = "CPNS-ABCD-EFGH"
        )
        assertFalse(activated.requiresLicenseActivation)
        assertFalse(activated.isTrialHardLocked)
    }

    @Test
    fun `trial version does not require license and hard-locks after 1 completed session or 2 hours`() {
        val freshTrial = AppUiState(
            isLoading = false,
            isTrialVersion = true,
            trialSessionsUsed = 0,
            isTrialLocked = false,
            trialLockReason = TrialLockReason.NONE
        )
        assertFalse(freshTrial.requiresLicenseActivation)
        assertFalse(freshTrial.isTrialHardLocked)

        val completedOneSession = freshTrial.copy(
            trialSessionsUsed = 1,
            isTrialLocked = true,
            trialLockReason = TrialLockReason.SESSION_LIMIT_REACHED,
            activeExam = null
        )
        assertTrue(completedOneSession.isTrialHardLocked)

        val timeExpired = freshTrial.copy(
            isTrialLocked = true,
            trialLockReason = TrialLockReason.TIME_EXPIRED
        )
        assertTrue(timeExpired.isTrialHardLocked)
    }

    @Test
    fun `full version never locks regardless of elapsed time or sessions`() {
        val status = TrialPolicy.evaluate(
            isTrialVersion = false,
            firstOpenMillis = 1_000L,
            nowMillis = 1_000L + 100_000_000L,
            sessionsUsed = 999
        )

        assertFalse(status.isTrialVersion)
        assertFalse(status.isLockedForNewSession)
        assertFalse(status.isTimeExpired)
        assertFalse(status.isSessionLimitReached)
        assertEquals(TrialLockReason.NONE, status.lockReason)
    }

    @Test
    fun `trial version stays unlocked within 2 hours and 0 sessions used`() {
        val firstOpen = 10_000L
        val now = firstOpen + 30 * 60 * 1000L // 30 minutes elapsed
        val status = TrialPolicy.evaluate(
            isTrialVersion = true,
            firstOpenMillis = firstOpen,
            nowMillis = now,
            sessionsUsed = 0
        )

        assertTrue(status.isTrialVersion)
        assertFalse(status.isLockedForNewSession)
        assertFalse(status.isTimeExpired)
        assertFalse(status.isSessionLimitReached)
        assertEquals(90 * 60, status.remainingSeconds)
        assertEquals("01:30:00", TrialPolicy.formatTrialCountdown(status.remainingSeconds))
        assertEquals(TrialLockReason.NONE, status.lockReason)
    }

    @Test
    fun `trial version locks permanently when 2-hour timer expires`() {
        val firstOpen = 50_000L
        val now = firstOpen + TrialPolicy.TRIAL_DURATION_MILLIS
        val status = TrialPolicy.evaluate(
            isTrialVersion = true,
            firstOpenMillis = firstOpen,
            nowMillis = now,
            sessionsUsed = 0
        )

        assertTrue(status.isTimeExpired)
        assertTrue(status.isLockedForNewSession)
        assertEquals(0, status.remainingSeconds)
        assertEquals("00:00:00", TrialPolicy.formatTrialCountdown(status.remainingSeconds))
        assertEquals(TrialLockReason.TIME_EXPIRED, status.lockReason)
    }

    @Test
    fun `trial version locks for new sessions once 1 session limit is reached`() {
        val firstOpen = 100_000L
        val now = firstOpen + 60_000L
        val status = TrialPolicy.evaluate(
            isTrialVersion = true,
            firstOpenMillis = firstOpen,
            nowMillis = now,
            sessionsUsed = 1
        )

        assertFalse(status.isTimeExpired)
        assertTrue(status.isSessionLimitReached)
        assertTrue(status.isLockedForNewSession)
        assertEquals(TrialLockReason.SESSION_LIMIT_REACHED, status.lockReason)
    }

    @Test
    fun `upgrade mailto uri targets exact developer email and subject`() {
        val uri = TrialPolicy.buildUpgradeMailtoUri()
        assertTrue(uri.startsWith("mailto:rendykurniawan0311@gmail.com?"))
        assertTrue(
            uri.contains("subject=Upgrade%20Full%20Version%20Simulasi%20CAT%20CPNS")
        )
    }
}
