package com.example.data.local

import android.content.Context
import android.content.SharedPreferences

class AppPreferencesStore(context: Context) {

    private val prefs: SharedPreferences = context.applicationContext.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    fun isDarkMode(): Boolean = prefs.getBoolean(KEY_DARK_MODE, false)

    fun setDarkMode(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_MODE, enabled).apply()
    }

    fun getOrInitTrialFirstOpenMillis(nowMillis: Long = System.currentTimeMillis()): Long {
        val stored = prefs.getLong(KEY_TRIAL_FIRST_OPEN_MILLIS, -1L)
        if (stored > 0L) {
            return stored
        }
        val safeNow = nowMillis.coerceAtLeast(1L)
        prefs.edit().putLong(KEY_TRIAL_FIRST_OPEN_MILLIS, safeNow).apply()
        return safeNow
    }

    fun getTrialSessionsUsed(): Int = prefs.getInt(KEY_TRIAL_SESSIONS_USED, 0).coerceAtLeast(0)

    fun incrementTrialSessionsUsed(): Int {
        val next = getTrialSessionsUsed() + 1
        prefs.edit().putInt(KEY_TRIAL_SESSIONS_USED, next).apply()
        return next
    }

    fun isLicenseActivated(): Boolean = prefs.getBoolean(KEY_LICENSE_ACTIVATED, false)

    fun getActivatedLicenseCode(): String? = prefs.getString(KEY_LICENSE_CODE, null)

    fun saveActivatedLicense(code: String) {
        prefs.edit()
            .putBoolean(KEY_LICENSE_ACTIVATED, true)
            .putString(KEY_LICENSE_CODE, code)
            .apply()
    }

    companion object {
        private const val PREFS_NAME = "cat_cpns_prefs"
        private const val KEY_DARK_MODE = "pref_dark_mode"
        private const val KEY_TRIAL_FIRST_OPEN_MILLIS = "pref_trial_first_open_millis"
        private const val KEY_TRIAL_SESSIONS_USED = "pref_trial_sessions_used"
        private const val KEY_LICENSE_ACTIVATED = "pref_license_activated"
        private const val KEY_LICENSE_CODE = "pref_license_code"
    }
}
