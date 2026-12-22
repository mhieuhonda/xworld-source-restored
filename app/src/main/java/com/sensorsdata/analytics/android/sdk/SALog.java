package com.sensorsdata.analytics.android.sdk;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class SALog {
    private static final int CHUNK_SIZE = 4000;
    private static boolean debug;
    private static boolean disableSDK;
    private static boolean enableLog;

    public static void d(String str, String str2) {
        if (!debug || disableSDK) {
            return;
        }
        info(str, str2, null);
    }

    public static void i(String str, String str2) {
        if (!enableLog || disableSDK) {
            return;
        }
        info(str, str2, null);
    }

    public static void info(String str, String str2, Throwable th2) {
        try {
            if (str2 == null) {
                Log.i(str, null, th2);
                return;
            }
            byte[] bytes = str2.getBytes();
            int length = bytes.length;
            if (length <= CHUNK_SIZE) {
                Log.i(str, str2, th2);
                return;
            }
            int i10 = 0;
            while (i10 < length - 4000) {
                int iLastIndexOfLF = lastIndexOfLF(bytes, i10);
                int i11 = iLastIndexOfLF - i10;
                Log.i(str, new String(bytes, i10, i11), null);
                if (i11 < CHUNK_SIZE) {
                    iLastIndexOfLF++;
                }
                i10 = iLastIndexOfLF;
            }
            if (length > i10) {
                Log.i(str, new String(bytes, i10, length - i10), th2);
            }
        } catch (Exception e10) {
            printStackTrace(e10);
        }
    }

    public static boolean isDebug() {
        return debug;
    }

    public static boolean isLogEnabled() {
        return enableLog;
    }

    private static int lastIndexOfLF(byte[] bArr, int i10) {
        int iMin = Math.min(i10 + CHUNK_SIZE, bArr.length - 1);
        for (int i11 = iMin; i11 > iMin - 4000; i11--) {
            if (bArr[i11] == 10) {
                return i11;
            }
        }
        return iMin;
    }

    public static void printStackTrace(Exception exc) {
        if (!enableLog || disableSDK || exc == null) {
            return;
        }
        Log.e("SA.Exception", "", exc);
    }

    public static void setDebug(boolean z10) {
        debug = z10;
    }

    public static void setDisableSDK(boolean z10) {
        disableSDK = z10;
    }

    public static void setEnableLog(boolean z10) {
        enableLog = z10;
    }

    public static void d(String str, String str2, Throwable th2) {
        if (!debug || disableSDK) {
            return;
        }
        info(str, str2, th2);
    }

    public static void i(String str, Throwable th2) {
        if (!enableLog || disableSDK) {
            return;
        }
        info(str, "", th2);
    }

    public static void i(String str, String str2, Throwable th2) {
        if (!enableLog || disableSDK) {
            return;
        }
        info(str, str2, th2);
    }

    public static void i(String str, String str2, Object... objArr) {
        if (!enableLog || disableSDK) {
            return;
        }
        info(str, String.format(str2, objArr), null);
    }
}
