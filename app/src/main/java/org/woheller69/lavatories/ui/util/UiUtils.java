package org.woheller69.lavatories.ui.util;

import android.content.Context;
import android.os.Handler;
import android.widget.Toast;

import org.woheller69.lavatories.activities.NavigationActivity;

/** Small UI helpers shared across the app. */
public final class UiUtils {

    private UiUtils() {
    }

    /**
     * Shows a long toast for the given string resource, but only while the app is in the
     * foreground. Safe to call from any thread: the toast is posted to the main looper.
     */
    public static void showErrorToast(Context context, int messageResId) {
        final Context appContext = context.getApplicationContext();
        new Handler(appContext.getMainLooper()).post(() -> {
            if (NavigationActivity.isVisible) {
                Toast.makeText(appContext, appContext.getString(messageResId), Toast.LENGTH_LONG).show();
            }
        });
    }
}
