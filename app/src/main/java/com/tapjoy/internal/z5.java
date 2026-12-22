package com.tapjoy.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.tapjoy.TapjoyConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class z5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z5 f23461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static z5 f23462d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w5 f23463a = new w5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f23464b;

    static {
        z5 z5Var = new z5();
        f23461c = z5Var;
        f23462d = z5Var;
    }

    public static w5 b() {
        return f23462d.f23463a;
    }

    /* JADX WARN: Finally extract failed */
    public synchronized void a(Context context) {
        if (context != null) {
            if (this.f23464b == null) {
                this.f23464b = context;
                SharedPreferences sharedPreferencesA = a();
                String string = a().getString(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS, null);
                if (string != null) {
                    try {
                        z0 z0VarB = z0.b(string);
                        try {
                            Map<String, Object> mapD = z0VarB.d();
                            ((a1) z0VarB).close();
                            this.f23463a.a((Map) mapD);
                        } catch (Throwable th2) {
                            ((a1) z0VarB).close();
                            throw th2;
                        }
                    } catch (Exception unused) {
                        sharedPreferencesA.edit().remove(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS).apply();
                    }
                }
            }
        }
    }

    public final SharedPreferences a() {
        return this.f23464b.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
    }

    public void a(Object obj) {
        if (obj instanceof Map) {
            try {
                this.f23463a.a((Map) obj);
                a().edit().putString(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS, t0.a(obj)).apply();
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (obj == null) {
            this.f23463a.a((Map) null);
            a().edit().remove(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS).apply();
        }
    }
}
