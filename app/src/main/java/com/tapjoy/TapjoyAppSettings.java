package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.tapjoy.internal.w1;

/* JADX INFO: loaded from: classes6.dex */
public class TapjoyAppSettings {
    public static final String TAG = "TapjoyAppSettings";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static TapjoyAppSettings f22193d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f22194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SharedPreferences f22195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f22196c;

    public TapjoyAppSettings(Context context) {
        this.f22194a = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
        this.f22195b = sharedPreferences;
        String string = sharedPreferences.getString(TapjoyConstants.PREF_LOG_LEVEL, null);
        this.f22196c = string;
        if (TextUtils.isEmpty(string)) {
            return;
        }
        String str = TAG;
        StringBuilder sbA = w1.a("restoreLoggingLevel from sharedPref -- loggingLevel=");
        sbA.append(this.f22196c);
        TapjoyLog.d(str, sbA.toString());
        a(this.f22196c);
    }

    public static TapjoyAppSettings getInstance() {
        return f22193d;
    }

    public static void init(Context context) {
        TapjoyLog.d(TAG, "initializing app settings");
        f22193d = new TapjoyAppSettings(context);
    }

    public final void a(String str) {
        TapjoyLog.a(str, true);
    }

    public void clearLoggingLevel() {
        SharedPreferences.Editor editorEdit = this.f22195b.edit();
        editorEdit.remove(TapjoyConstants.PREF_LOG_LEVEL);
        editorEdit.apply();
        this.f22196c = null;
        boolean zIsLoggingEnabled = TapjoyLog.isLoggingEnabled();
        String str = TAG;
        StringBuilder sbA = w1.a("Tapjoy remote device debugging 'Disabled'. The SDK Debug-setting is: ");
        sbA.append(zIsLoggingEnabled ? "'Enabled'" : "'Disabled'");
        TapjoyLog.i(str, sbA.toString());
        TapjoyLog.setDebugEnabled(zIsLoggingEnabled);
    }

    public String getConnectResult(String str, long j10) {
        String string = this.f22195b.getString(TapjoyConstants.PREF_LAST_CONNECT_RESULT, null);
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(str) && str.equals(this.f22195b.getString(TapjoyConstants.PREF_LAST_CONNECT_PARAMS_HASH, null))) {
            long j11 = this.f22195b.getLong(TapjoyConstants.PREF_LAST_CONNECT_RESULT_EXPIRES, -1L);
            if (j11 < 0 || j11 >= j10) {
                return string;
            }
        }
        return null;
    }

    public void removeConnectResult() {
        if (this.f22195b.getString(TapjoyConstants.PREF_LAST_CONNECT_PARAMS_HASH, null) != null) {
            SharedPreferences.Editor editorEdit = this.f22195b.edit();
            editorEdit.remove(TapjoyConstants.PREF_LAST_CONNECT_RESULT);
            editorEdit.remove(TapjoyConstants.PREF_LAST_CONNECT_PARAMS_HASH);
            editorEdit.remove(TapjoyConstants.PREF_LAST_CONNECT_RESULT_EXPIRES);
            TapjoyLog.i(TAG, "Removed connect result");
            editorEdit.apply();
        }
    }

    public void saveConnectResultAndParams(String str, String str2, long j10) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f22195b.edit();
        editorEdit.putString(TapjoyConstants.PREF_LAST_CONNECT_RESULT, str);
        editorEdit.putString(TapjoyConstants.PREF_LAST_CONNECT_PARAMS_HASH, str2);
        if (j10 >= 0) {
            editorEdit.putLong(TapjoyConstants.PREF_LAST_CONNECT_RESULT_EXPIRES, j10);
        } else {
            editorEdit.remove(TapjoyConstants.PREF_LAST_CONNECT_RESULT_EXPIRES);
        }
        TapjoyLog.i(TAG, "Stored connect result");
        editorEdit.apply();
    }

    public void saveLoggingLevel(String str) {
        if (TextUtils.isEmpty(str)) {
            TapjoyLog.d(TAG, "saveLoggingLevel -- server logging level is NULL or Empty string");
            return;
        }
        String str2 = TAG;
        StringBuilder sbA = w1.a("saveLoggingLevel -- currentLevel=");
        sbA.append(this.f22196c);
        sbA.append(";newLevel=");
        sbA.append(str);
        TapjoyLog.d(str2, sbA.toString());
        if (TextUtils.isEmpty(this.f22196c) || !this.f22196c.equals(str)) {
            SharedPreferences.Editor editorEdit = this.f22195b.edit();
            editorEdit.putString(TapjoyConstants.PREF_LOG_LEVEL, str);
            editorEdit.apply();
            this.f22196c = str;
            TapjoyLog.a(str, true);
        }
        boolean zIsLoggingEnabled = TapjoyLog.isLoggingEnabled();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Tapjoy remote device debugging set to '");
        sb2.append(str);
        sb2.append("'. The SDK Debug-setting is: ");
        sb2.append(zIsLoggingEnabled ? "'Enabled'" : "'Disabled'");
        TapjoyLog.i(str2, sb2.toString());
    }

    public String a() {
        return this.f22196c;
    }
}
