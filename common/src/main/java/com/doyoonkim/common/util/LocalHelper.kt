package com.doyoonkim.common.util

import android.content.res.Resources
import android.os.Build
import java.util.Locale

object LocalHelper {

    fun getDeviceLocale(): Locale {
        val configuration = Resources.getSystem().configuration
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            configuration.locales[0]
        } else {
            @Suppress("DEPRECATION")
            configuration.locale
        }
    }
}
