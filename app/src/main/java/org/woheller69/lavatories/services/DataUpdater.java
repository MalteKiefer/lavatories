package org.woheller69.lavatories.services;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

import org.woheller69.lavatories.R;
import org.woheller69.lavatories.api.IHttpRequest;
import org.woheller69.lavatories.api.openstreetmap.OSMHttpRequestForToilets;
import org.woheller69.lavatories.database.CityToWatch;
import org.woheller69.lavatories.database.Lavatory;
import org.woheller69.lavatories.database.SQLiteHelper;
import org.woheller69.lavatories.ui.util.UiUtils;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Triggers a background fetch of the lavatories for a single city.
 *
 * <p>Replaces the deprecated JobIntentService. This is immediate, user-triggered
 * fire-and-forget work (not deferrable/guaranteed), so a small single-thread executor is the
 * right tool rather than WorkManager. The connectivity check and database reads run off the
 * main thread; the actual HTTP request is handed to the shared Volley queue.
 */
public final class DataUpdater {

    private static final long MIN_UPDATE_INTERVAL = 20; // seconds
    private static final ExecutorService EXECUTOR = Executors.newSingleThreadExecutor();

    private DataUpdater() {
    }

    public static void refresh(Context context, int cityId) {
        final Context app = context.getApplicationContext();
        EXECUTOR.execute(() -> {
            if (!isOnline(app)) {
                UiUtils.showErrorToast(app, R.string.error_no_internet);
                return;
            }
            if (cityId == -1) {
                return;
            }

            final SQLiteHelper dbHelper = SQLiteHelper.getInstance(app);
            final CityToWatch city = dbHelper.getCityToWatch(cityId);

            long timestamp = 0;
            final long systemTime = System.currentTimeMillis() / 1000;
            final List<Lavatory> lavatories = dbHelper.getLavatoriesByCityId(cityId);
            if (!lavatories.isEmpty()) {
                timestamp = lavatories.get(0).getTimestamp();
            }

            // Never update if less than MIN_UPDATE_INTERVAL seconds have passed since the last fetch.
            if ((timestamp + MIN_UPDATE_INTERVAL - systemTime) <= 0) {
                final IHttpRequest request = new OSMHttpRequestForToilets(app);
                request.perform(city.getLatitude(), city.getLongitude(), cityId);
            }
        });
    }

    private static boolean isOnline(Context context) {
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm == null) return false;
        Network network = cm.getActiveNetwork();
        if (network == null) return false;
        NetworkCapabilities caps = cm.getNetworkCapabilities(network);
        return caps != null
                && caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
                && caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED);
    }
}
