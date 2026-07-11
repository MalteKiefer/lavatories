package org.woheller69.lavatories.http;

import android.content.Context;

import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;

/**
 * Holds a single, application-wide Volley {@link RequestQueue}.
 *
 * <p>Creating a new queue per request (as the code did before) spins up a fresh
 * cache dispatcher, network dispatcher thread pool and disk cache every time,
 * which is wasteful and prevents connection reuse. All HTTP requests should go
 * through this shared queue instead.
 */
public final class RequestQueueSingleton {

    private static RequestQueue queue;

    private RequestQueueSingleton() {
    }

    public static synchronized RequestQueue get(Context context) {
        if (queue == null) {
            // Always use the application context so the queue is not tied to an Activity.
            queue = Volley.newRequestQueue(context.getApplicationContext());
        }
        return queue;
    }
}
