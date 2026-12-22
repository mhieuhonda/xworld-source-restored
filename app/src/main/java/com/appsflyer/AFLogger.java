package com.appsflyer;

import android.util.Log;
import androidx.annotation.NonNull;
import com.appsflyer.internal.AFb1tSDK;
import com.facebook.internal.AnalyticsEvents;
import kotlinx.serialization.json.internal.b;
import o5.a;

/* JADX INFO: loaded from: classes3.dex */
public class AFLogger {
    private static final long values = System.currentTimeMillis();

    public enum LogLevel {
        NONE(0),
        ERROR(1),
        WARNING(2),
        INFO(3),
        DEBUG(4),
        VERBOSE(5);

        private int AFKeystoreWrapper;

        LogLevel(int i10) {
            this.AFKeystoreWrapper = i10;
        }

        public final int getLevel() {
            return this.AFKeystoreWrapper;
        }
    }

    @NonNull
    private static String AFInAppEventParameterName(String str, boolean z10) {
        if (str == null) {
            str = b.NULL;
        }
        if (!z10 && LogLevel.VERBOSE.getLevel() > AppsFlyerProperties.getInstance().getInt("logLevel", LogLevel.NONE.getLevel())) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(System.currentTimeMillis() - values);
        sb2.append(") [");
        sb2.append(Thread.currentThread().getName());
        sb2.append("] ");
        sb2.append(str);
        return sb2.toString();
    }

    private static boolean AFKeystoreWrapper() {
        return AppsFlyerProperties.getInstance().isLogsDisabledCompletely();
    }

    public static void afDebugLog(String str) {
        if (values(LogLevel.DEBUG)) {
            AFInAppEventParameterName(str, false);
        }
        AFb1tSDK.AFKeystoreWrapper().values().AFLogger$LogLevel().AFKeystoreWrapper("D", AFInAppEventParameterName(str, true));
    }

    public static void afErrorLog(String str, Throwable th2, boolean z10, boolean z11, boolean z12) {
        if (str == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(th2.getClass().getSimpleName());
            sb2.append(" at ");
            sb2.append(th2.getStackTrace()[0].toString());
            str = sb2.toString();
        }
        if (values(LogLevel.ERROR)) {
            String strAFInAppEventParameterName = AFInAppEventParameterName(str, false);
            if (z11) {
                Log.e("AppsFlyer_6.12.5", strAFInAppEventParameterName, th2);
            }
        }
        AFb1tSDK.AFKeystoreWrapper().values().AFLogger$LogLevel().AFInAppEventType(th2);
        if (z12) {
            AFb1tSDK.AFKeystoreWrapper().values().onResponseNative().AFInAppEventParameterName(th2, str);
        }
    }

    public static void afErrorLogForExcManagerOnly(String str, Throwable th2) {
        afErrorLogForExcManagerOnly(str, th2, false);
    }

    public static void afInfoLog(String str, boolean z10) {
        if (values(LogLevel.INFO)) {
            Log.i("AppsFlyer_6.12.5", AFInAppEventParameterName(str, false));
        }
        if (z10) {
            AFb1tSDK.AFKeystoreWrapper().values().AFLogger$LogLevel().AFKeystoreWrapper("I", AFInAppEventParameterName(str, true));
        }
    }

    public static void afRDLog(String str) {
        if (values(LogLevel.VERBOSE)) {
            AFInAppEventParameterName(str, false);
        }
        AFb1tSDK.AFKeystoreWrapper().values().AFLogger$LogLevel().AFKeystoreWrapper(a.GPS_MEASUREMENT_INTERRUPTED, AFInAppEventParameterName(str, true));
    }

    public static void afWarnLog(String str) {
        AFInAppEventParameterName(str);
    }

    private static boolean values(LogLevel logLevel) {
        return logLevel.getLevel() <= AppsFlyerProperties.getInstance().getInt("logLevel", LogLevel.NONE.getLevel());
    }

    public static void afErrorLogForExcManagerOnly(String str, Throwable th2, boolean z10) {
        afErrorLog(str, th2, false, false, !z10);
    }

    public static void values(String str) {
        if (!AFKeystoreWrapper()) {
            AFInAppEventParameterName(str, false);
        }
        AFb1tSDK.AFKeystoreWrapper().values().AFLogger$LogLevel().AFKeystoreWrapper("F", str);
    }

    public static void AFInAppEventParameterName(String str) {
        if (values(LogLevel.WARNING)) {
            Log.w("AppsFlyer_6.12.5", AFInAppEventParameterName(str, false));
        }
        AFb1tSDK.AFKeystoreWrapper().values().AFLogger$LogLevel().AFKeystoreWrapper(a.LONGITUDE_WEST, AFInAppEventParameterName(str, true));
    }

    public static void afInfoLog(String str) {
        afInfoLog(str, true);
    }

    public static void afErrorLog(String str, Throwable th2) {
        afErrorLog(str, th2, true, false, true);
    }

    public static void afErrorLog(String str, Throwable th2, boolean z10) {
        afErrorLog(str, th2, true, z10, true);
    }

    public static void afErrorLog(String str, Throwable th2, boolean z10, boolean z11) {
        afErrorLog(str, th2, true, z10, z11);
    }

    @Deprecated
    public static void afErrorLog(Throwable th2) {
        afErrorLogForExcManagerOnly(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN, th2);
    }
}
