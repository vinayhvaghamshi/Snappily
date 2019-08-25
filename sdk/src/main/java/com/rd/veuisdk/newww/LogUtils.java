package com.rd.veuisdk.newww;

import android.util.Log;

import com.rd.veuisdk.BuildConfig;

public class LogUtils {
    public static void debug(final String tag, String message) {
        if (BuildConfig.DEBUG) {
            Log.d(tag, message);
        }
    }
}
