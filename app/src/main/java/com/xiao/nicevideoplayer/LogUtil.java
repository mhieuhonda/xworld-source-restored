package com.xiao.nicevideoplayer;

import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class LogUtil {
    private static final String TAG = "NiceVideoPlayer";

    public static void d(String str) {
    }

    public static void e(String str, Throwable th2) {
        Log.e(TAG, str, th2);
    }

    public static void i(String str) {
        Log.i(TAG, str);
    }
}
