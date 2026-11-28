package com.example.domain

import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import java.util.Locale

enum class TrialLockReason {
    NONE,
    TIME_EXPIRED,
    SESSION_LIMIT_REACHED
}

data class TrialStatus(
    val isTrialVersion: Boolean,
    val remainingMillis: Long,
    val remainingSeconds: Int,
    val sessionsUsed: Int,
    val maxSessions: Int,
    val isTimeExpired: Boolean,
    val isSessionLimitReached: Boolean,
    val isLockedForNewSession: Boolean,
    val lockReason: TrialLockReason
)

object TrialPolicy {
    const val TRIAL_DURATION_MILLIS: Long = 7_200_000L // 2 jam (2 * 60 * 60 * 1000 ms)
    const val MAX_TRIAL_SESSIONS: Int = 1
    const val UPGRADE_EMAIL: String = "rendykurniawan0311@gmail.com"
    const val UPGRADE_SUBJECT: String = "Order Full Version Aplikasi Simulasi CAT CPNS"

    fun evaluate(
        isTrialVersion: Boolean,
        firstOpenMillis: Long,
        nowMillis: Long,
        sessionsUsed: Int,
        maxSessions: Int = MAX_TRIAL_SESSIONS
    ): TrialStatus {
        if (!isTrialVersion) {
            return TrialStatus(
                isTrialVersion = false,
                remainingMillis = 0L,
                remainingSeconds = 0,
                sessionsUsed = 0,
                maxSessions = Int.MAX_VALUE,
                isTimeExpired = false,
                isSessionLimitReached = false,
                isLockedForNewSession = false,
                lockReason = TrialLockReason.NONE
            )
        }

        val elapsedMillis = (nowMillis - firstOpenMillis).coerceAtLeast(0L)
        val remainingMillis = (TRIAL_DURATION_MILLIS - elapsedMillis).coerceAtLeast(0L)
        val remainingSeconds = ((remainingMillis + 999L) / 1000L).toInt().coerceAtLeast(0)
        val isTimeExpired = remainingMillis <= 0L
        val safeSessions = sessionsUsed.coerceAtLeast(0)
        val isSessionLimitReached = safeSessions >= maxSessions
        val isLocked = isTimeExpired || isSessionLimitReached

        val reason = when {
            isTimeExpired -> TrialLockReason.TIME_EXPIRED
            isSessionLimitReached -> TrialLockReason.SESSION_LIMIT_REACHED
            else -> TrialLockReason.NONE
        }

        return TrialStatus(
            isTrialVersion = true,
            remainingMillis = remainingMillis,
            remainingSeconds = remainingSeconds,
            sessionsUsed = safeSessions,
            maxSessions = maxSessions,
            isTimeExpired = isTimeExpired,
            isSessionLimitReached = isSessionLimitReached,
            isLockedForNewSession = isLocked,
            lockReason = reason
        )
    }

    fun formatTrialCountdown(totalSeconds: Int): String {
        val safe = totalSeconds.coerceAtLeast(0)
        val hours = safe / 3600
        val minutes = (safe % 3600) / 60
        val seconds = safe % 60
        return String.format(Locale.US, "%02d:%02d:%02d", hours, minutes, seconds)
    }

    fun buildUpgradeMailtoUri(): String {
        val encodedSubject = encodeQueryValue(UPGRADE_SUBJECT)
        val encodedBody = encodeQueryValue(
            "Halo, saya ingin memesan Full Version Aplikasi Simulasi CAT CPNS (500 Soal Offline)."
        )
        return "mailto:$UPGRADE_EMAIL?subject=$encodedSubject&body=$encodedBody"
    }

    private fun encodeQueryValue(value: String): String {
        return URLEncoder.encode(value, StandardCharsets.UTF_8.name()).replace("+", "%20")
    }
}
