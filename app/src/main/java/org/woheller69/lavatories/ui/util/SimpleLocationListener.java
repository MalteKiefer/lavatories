package org.woheller69.lavatories.ui.util;

import android.location.LocationListener;
import android.os.Bundle;

import androidx.annotation.NonNull;

/**
 * A {@link LocationListener} with no-op defaults for the callbacks the app does not use, so
 * callers only need to implement {@link #onLocationChanged}. Avoids repeating the empty
 * onStatusChanged/onProviderEnabled/onProviderDisabled stubs at every listener site.
 */
public abstract class SimpleLocationListener implements LocationListener {

    @Deprecated
    @Override
    public void onStatusChanged(String provider, int status, Bundle extras) {
    }

    @Override
    public void onProviderEnabled(@NonNull String provider) {
    }

    @Override
    public void onProviderDisabled(@NonNull String provider) {
    }
}
