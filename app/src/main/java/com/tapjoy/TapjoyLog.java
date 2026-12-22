package com.tapjoy;

import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.WebView;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.internal.w1;
import com.tapjoy.internal.z6;

/* JADX INFO: loaded from: classes6.dex */
public class TapjoyLog {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f22294b = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f22293a = 6;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f22295c = f22293a;

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            TapjoyLog.a();
            TapjoyLog.d("TapjoyLog", "Enabling WebView debugging");
            WebView.setWebContentsDebuggingEnabled(true);
        }
    }

    public static /* synthetic */ String a() {
        return "TapjoyLog";
    }

    public static void d(String str, String str2) {
        a(3, str, str2);
    }

    public static void e(String str, String str2) {
        e(str, new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTERNAL_ERROR, str2));
    }

    public static void i(String str, String str2) {
        a(4, str, str2);
    }

    public static boolean isLoggingEnabled() {
        return f22294b;
    }

    public static void setDebugEnabled(boolean z10) {
        f22294b = z10;
        z6.f23466r.a(z10);
        if (f22294b) {
            a(TapjoyConstants.LOG_LEVEL_DEBUG_ON, false);
        } else {
            a(TapjoyConstants.LOG_LEVEL_DEBUG_OFF, false);
        }
    }

    public static void setInternalLogging(boolean z10) {
        if (z10) {
            a(TapjoyConstants.LOG_LEVEL_INTERNAL, true);
        }
    }

    public static void v(String str, String str2) {
        a(2, str, str2);
    }

    public static void w(String str, String str2) {
        a(5, str, str2);
    }

    @TargetApi(19)
    public static void a(String str, boolean z10) {
        if (!z10 && TapjoyAppSettings.getInstance() != null && TapjoyAppSettings.getInstance().a() != null) {
            d("TapjoyLog", "setLoggingLevel -- log setting already persisted");
            return;
        }
        if (str.equals(TapjoyConstants.LOG_LEVEL_INTERNAL)) {
            f22295c = 2;
            new Handler(Looper.getMainLooper()).post(new a());
        } else if (str.equals(TapjoyConstants.LOG_LEVEL_DEBUG_ON)) {
            f22295c = 4;
        } else if (str.equals(TapjoyConstants.LOG_LEVEL_DEBUG_OFF)) {
            f22295c = 6;
        } else {
            d("TapjoyLog", "unrecognized loggingLevel: " + str);
            f22295c = 6;
        }
        StringBuilder sbA = w1.a("logThreshold=");
        sbA.append(f22295c);
        d("TapjoyLog", sbA.toString());
    }

    public static void e(String str, TapjoyErrorMessage tapjoyErrorMessage) {
        if (tapjoyErrorMessage != null) {
            if (f22295c == 2 || tapjoyErrorMessage.getType() != TapjoyErrorMessage.ErrorType.INTERNAL_ERROR) {
                a(6, str, tapjoyErrorMessage.toString());
            }
        }
    }

    public static void a(int i10, String str, String str2) {
        String str3 = "TapjoyLog:" + str;
        if (f22295c <= i10) {
            if (str2.length() > 4096) {
                int i11 = 0;
                while (i11 <= str2.length() / 4096) {
                    int i12 = i11 * 4096;
                    i11++;
                    int length = i11 * 4096;
                    if (length > str2.length()) {
                        length = str2.length();
                    }
                    Log.println(i10, str3, str2.substring(i12, length));
                }
                return;
            }
            Log.println(i10, str3, str2);
        }
    }
}
