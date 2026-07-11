package org.woheller69.lavatories.ui.util;

import android.content.Context;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.toolbox.StringRequest;

import org.woheller69.lavatories.http.RequestQueueSingleton;

/**
 * Created by MG on 04-03-2018.
 *
 * Taken from https://github.com/Truiton/AutoSuggestTextViewAPICall
 * Modified by woheller69
 */

public class geocodingApiCall {
    private static Context mCtx;

    public geocodingApiCall(Context ctx) {
        mCtx = ctx.getApplicationContext();
    }

    public RequestQueue getRequestQueue() {
        // Share the single application-wide queue instead of creating a second one.
        return RequestQueueSingleton.get(mCtx);
    }

    public <T> void addToRequestQueue(Request<T> req) {
        getRequestQueue().add(req);
    }

    public static void make(Context ctx, String query, String url, String lang, Response.Listener<String>
            listener, Response.ErrorListener errorListener) {
        url = url + query + "&language=" + lang;
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                listener, errorListener);
        RequestQueueSingleton.get(ctx).add(stringRequest);
    }
}
