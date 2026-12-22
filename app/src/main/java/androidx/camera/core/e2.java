package androidx.camera.core;

import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f2519a = 3;

    public static boolean a(String str, int i10) {
        return f2519a <= i10 || Log.isLoggable(str, i10);
    }

    public static void b() {
        f2519a = 3;
    }

    public static void c(int i10) {
        f2519a = i10;
    }

    public static void d(String str, String str2) {
        a(f(str), 3);
    }

    public static void e(String str, String str2) {
        String strF = f(str);
        if (a(strF, 6)) {
            Log.e(strF, str2);
        }
    }

    public static String f(String str) {
        return (Build.VERSION.SDK_INT > 25 || 23 >= str.length()) ? str : str.substring(0, 23);
    }

    public static void i(String str, String str2) {
        String strF = f(str);
        if (a(strF, 4)) {
            Log.i(strF, str2);
        }
    }

    public static boolean isDebugEnabled(String str) {
        return a(f(str), 3);
    }

    public static boolean isErrorEnabled(String str) {
        return a(f(str), 6);
    }

    public static boolean isInfoEnabled(String str) {
        return a(f(str), 4);
    }

    public static boolean isVerboseEnabled(String str) {
        return a(f(str), 2);
    }

    public static boolean isWarnEnabled(String str) {
        return a(f(str), 5);
    }

    public static void w(String str, String str2) {
        String strF = f(str);
        if (a(strF, 5)) {
            Log.w(strF, str2);
        }
    }

    public static void d(String str, String str2, Throwable th2) {
        a(f(str), 3);
    }

    public static void e(String str, String str2, Throwable th2) {
        String strF = f(str);
        if (a(strF, 6)) {
            Log.e(strF, str2, th2);
        }
    }

    public static void i(String str, String str2, Throwable th2) {
        String strF = f(str);
        if (a(strF, 4)) {
            Log.i(strF, str2, th2);
        }
    }

    public static void w(String str, String str2, Throwable th2) {
        String strF = f(str);
        if (a(strF, 5)) {
            Log.w(strF, str2, th2);
        }
    }
}
