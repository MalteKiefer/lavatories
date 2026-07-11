package org.woheller69.lavatories.ui.util;

import org.woheller69.lavatories.BuildConfig;

/**
 * Thin logging wrapper that only emits in debug builds, so no diagnostic output
 * (request details, GPS events, ...) reaches logcat in release builds.
 */
public final class AppLog {

    private AppLog() {
    }

    public static void d(String tag, String message) {
        if (BuildConfig.DEBUG) {
            android.util.Log.d(tag, message);
        }
    }
}
