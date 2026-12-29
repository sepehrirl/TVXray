package com.sepehrirl.phonexray.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AppPreferencesTest {
    @Test fun unknownLanguageFallsBackToPersian() {
        assertEquals(AppLanguage.PERSIAN, AppPreferences.languageFromStored("UNKNOWN"))
        assertEquals(AppLanguage.PERSIAN, AppPreferences.languageFromStored(null))
        assertEquals(AppLanguage.PERSIAN, AppPreferences().language)
    }

    @Test fun newInstallDefaultsToDarkBlueTheme() {
        assertEquals(AppThemeMode.DARK, AppPreferences.themeFromStored("UNKNOWN"))
        assertEquals(AppThemeMode.DARK, AppPreferences.themeFromStored(null))
        assertEquals(AppThemeMode.DARK, AppPreferences().themeMode)
    }

    @Test fun rtlIsEnabledOnlyForPersian() {
        assertTrue(AppPreferences(language = AppLanguage.PERSIAN).usesRtl)
        assertFalse(AppPreferences(language = AppLanguage.ENGLISH).usesRtl)
    }
}
