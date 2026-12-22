package com.tapjoy.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;
import com.tapjoy.TapjoyConstants;
import com.tapjoy.TapjoyUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class e6 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e6 f22604g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static e6 f22605h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f22606a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22607b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f22608c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f22609d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22610e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f22611f;

    static {
        e6 e6Var = new e6();
        f22604g = e6Var;
        f22605h = e6Var;
    }

    public synchronized void a(Context context) {
        if (context != null) {
            try {
                if (this.f22611f == null) {
                    this.f22611f = context;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        e6 e6Var = f22605h;
        Context context2 = e6Var.f22611f;
        if (context2 != null) {
            SharedPreferences sharedPreferences = context2.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
            if (e6Var.f22606a == null && sharedPreferences.contains("gdpr")) {
                e6Var.f22606a = Boolean.valueOf(sharedPreferences.getBoolean("gdpr", false));
            }
            if (e6Var.f22607b == null) {
                e6Var.f22607b = sharedPreferences.getString("cgdpr", "");
            }
            if (e6Var.f22608c == null && sharedPreferences.contains("below_consent_age")) {
                e6Var.f22608c = Boolean.valueOf(sharedPreferences.getBoolean("below_consent_age", false));
            }
            if (e6Var.f22609d == null) {
                e6Var.f22609d = sharedPreferences.getString("us_privacy", "");
            }
        }
        if (this.f22610e) {
            this.f22610e = false;
            e6 e6Var2 = f22605h;
            if (e6Var2.f22611f != null) {
                if (e6Var2.f22606a != null) {
                    e6Var2.c();
                }
                if (e6Var2.f22607b != null) {
                    e6Var2.e();
                }
                if (e6Var2.f22608c != null) {
                    e6Var2.b();
                }
                if (e6Var2.f22609d != null) {
                    e6Var2.d();
                }
            }
        }
    }

    public void b(boolean z10) {
        this.f22606a = Boolean.valueOf(z10);
        if (c()) {
            return;
        }
        this.f22610e = true;
    }

    public final boolean c() {
        Context context = this.f22611f;
        if (context == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0).edit();
        editorEdit.putBoolean("gdpr", this.f22606a.booleanValue());
        editorEdit.apply();
        return true;
    }

    public final boolean d() {
        Context context = this.f22611f;
        if (context == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0).edit();
        editorEdit.putString("us_privacy", this.f22609d);
        editorEdit.apply();
        return true;
    }

    public final boolean e() {
        Context context = this.f22611f;
        if (context == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0).edit();
        editorEdit.putString("cgdpr", this.f22607b);
        editorEdit.apply();
        return true;
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f22607b = str;
        if (e()) {
            return;
        }
        this.f22610e = true;
    }

    public final boolean b() {
        Context context = this.f22611f;
        if (context == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0).edit();
        editorEdit.putBoolean("below_consent_age", this.f22608c.booleanValue());
        editorEdit.apply();
        return true;
    }

    public Map<String, String> a() {
        HashMap map = new HashMap();
        Boolean bool = this.f22606a;
        String str = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        if (bool != null) {
            TapjoyUtil.safePut(map, "gdpr", bool.booleanValue() ? "1" : AppEventsConstants.EVENT_PARAM_VALUE_NO, true);
        }
        if (!TextUtils.isEmpty(this.f22607b)) {
            TapjoyUtil.safePut(map, "cgdpr", this.f22607b, true);
        }
        Boolean bool2 = this.f22608c;
        if (bool2 != null) {
            if (bool2.booleanValue()) {
                str = "1";
            }
            TapjoyUtil.safePut(map, "below_consent_age", str, true);
        }
        if (!TextUtils.isEmpty(this.f22609d)) {
            TapjoyUtil.safePut(map, "us_privacy", this.f22609d, true);
        }
        return map;
    }

    public void a(boolean z10) {
        this.f22608c = Boolean.valueOf(z10);
        if (b()) {
            return;
        }
        this.f22610e = true;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f22609d = str;
        if (d()) {
            return;
        }
        this.f22610e = true;
    }
}
