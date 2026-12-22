package com.tapjoy.internal;

import android.app.Activity;
import android.content.Context;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tapjoy.internal.i5;
import com.tapjoy.internal.w4;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes6.dex */
public class z6 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final z6 f23465q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static z6 f23466r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static Handler f23467s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static File f23468t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i7 f23470b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f23473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c7 f23474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public x6 f23475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m7 f23476h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w6 f23477i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f23478j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f23479k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f23480l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f23481m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f23483o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23471c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f23472d = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f23482n = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a7 f23484p = a7.a((m6) null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h7 f23469a = new h7(this);

    static {
        z6 z6Var = new z6();
        f23465q = z6Var;
        f23466r = z6Var;
    }

    public static z6 d(Context context) {
        z6 z6Var = f23466r;
        z6Var.a(context);
        return z6Var;
    }

    public void a(boolean z10) {
        if (a.f22314b != z10) {
            a.f22314b = z10;
            if (z10) {
                a.e("The debug mode has been enabled");
            } else {
                a.e("The debug mode has been disabled");
            }
            if (z10 && this.f23479k) {
                this.f23477i.a();
            }
        }
    }

    public final boolean b(String str) {
        if ((this.f23479k || this.f23478j != null) && this.f23473e != null) {
            return true;
        }
        if (!a.f22314b) {
            return false;
        }
        a.d(str + ": Should be called after initializing the SDK");
        return false;
    }

    public synchronized void c(String str) {
        String str2;
        try {
            if (this.f23479k) {
                if (str == null && (str2 = this.f23483o) != null) {
                    str = str2;
                }
                this.f23483o = null;
                if (str != null) {
                    c5 c5VarA = this.f23474f.a();
                    a.b("GCM registration id of device %s updated: %s", c5VarA.f22462c.f22405d, str);
                    new m8(c5VarA, str).a(new y6(this, str), n1.f22941b);
                }
            } else if (str != null) {
                this.f23483o = str;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean e() {
        m7 m7Var = this.f23476h;
        return m7Var != null && m7Var.f22927b.get();
    }

    public boolean d() {
        if (!a("isPushNotificationDisabled")) {
            return false;
        }
        boolean zD = this.f23474f.d();
        a.b("isPushNotificationDisabled = %b", Boolean.valueOf(zD));
        return zD;
    }

    public void b(Activity activity) {
        if (a.m4366b((Object) activity, "onActivityStop: The given activity was null")) {
            a.c("onActivityStop");
            b.f22374b--;
            b.f22375c.f22907a = null;
            b.f22376d.remove(activity);
            if (b.f22374b < 0) {
                b.f22374b = 0;
            }
            if (b("onActivityStop") && b.f22374b <= 0) {
                this.f23476h.a();
            }
        }
    }

    public void a(Context context, String str) {
        if (str != null) {
            z6 z6Var = f23466r;
            z6Var.a(context);
            if (TextUtils.isEmpty(z6Var.f23474f.b())) {
                z6Var.f23474f.b(str);
                if (str.length() > 0) {
                    z6Var.f23475g.b();
                }
            }
        }
    }

    public Set<String> c() {
        if (!a("getUserTags")) {
            return new HashSet();
        }
        return this.f23474f.c();
    }

    public static File c(Context context) {
        return new File(b(context), "install");
    }

    public synchronized void a(Context context) {
        try {
            if (this.f23473e == null) {
                Context applicationContext = context.getApplicationContext();
                this.f23473e = applicationContext;
                z5.f23462d.a(applicationContext);
                this.f23474f = c7.a(applicationContext);
                File file = new File(b(applicationContext), "events2");
                if (this.f23477i == null) {
                    this.f23477i = new w6(file);
                }
                x6 x6Var = new x6(this.f23474f, this.f23477i);
                this.f23475g = x6Var;
                this.f23476h = new m7(x6Var);
                this.f23470b = new i7(applicationContext);
                u7.f23238f.a(applicationContext);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public a7 b() {
        return this.f23484p;
    }

    public static synchronized File b(Context context) {
        try {
            if (f23468t == null) {
                f23468t = context.getDir("fiverocks", 0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f23468t;
    }

    public void b(boolean z10) {
        this.f23482n = z10;
    }

    public void a(String str, boolean z10) {
        c7 c7Var = this.f23474f;
        String strB = c7Var.f22499e.f22848z.b();
        i5.a aVar = c7Var.f22497c;
        aVar.f22787q = str;
        aVar.f22788r = Boolean.valueOf(z10);
        j jVar = c7Var.f22499e.f22848z;
        jVar.f22733a.edit().putString(jVar.f22734b, str).apply();
        c7Var.f22499e.A.a(z10);
        n7.f22968d = str;
        n7.f22969e = z10;
        n7.f22970f.countDown();
        if (TextUtils.isEmpty(strB) || str.equals(strB)) {
            return;
        }
        c7Var.f22499e.a(false);
    }

    public boolean a(Context context, String str, boolean z10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        a(context);
        if (!this.f23474f.a(str, jCurrentTimeMillis, z10)) {
            return false;
        }
        this.f23475g.b(str);
        return true;
    }

    public void a(GLSurfaceView gLSurfaceView) {
        if (a.m4366b((Object) gLSurfaceView, "setGLSurfaceView: The given GLSurfaceView was null")) {
            p6.f23071b.a(gLSurfaceView);
            gLSurfaceView.queueEvent(new q6());
        }
    }

    public void a(Set<String> set) {
        if (a("setUserTags")) {
            if (set != null && !set.isEmpty()) {
                HashSet hashSet = new HashSet();
                for (String str : set) {
                    if (str != null) {
                        String strTrim = str.trim();
                        if (!strTrim.isEmpty() && strTrim.length() <= 200) {
                            hashSet.add(strTrim);
                            if (hashSet.size() >= 200) {
                                break;
                            }
                        }
                    }
                }
                set = hashSet;
            }
            this.f23474f.a(set);
        }
    }

    public synchronized void a(Context context, String str, String str2, String str3, String str4, String str5) {
        try {
            if (this.f23479k) {
                return;
            }
            a(context);
            if (a.b(this.f23473e != null, "The given context was null")) {
                if (str4 != null && str4.length() == 24 && str4.matches("[0-9a-f]{24}")) {
                    if (str5 != null && str5.length() == 20 && str5.matches("[0-9A-Za-z\\-_]{20}")) {
                        this.f23480l = str;
                        this.f23481m = str2;
                        try {
                            r1 r1Var = new r1("TapjoySDK " + str2 + " (" + Build.MODEL + "; Android " + Build.VERSION.RELEASE + "; " + Locale.getDefault() + ")", new URL(str3));
                            n1.f22942c = r1Var;
                            n1.f22941b = Executors.newCachedThreadPool();
                            w6 w6Var = this.f23477i;
                            w6Var.f23360d = r1Var;
                            w6Var.a();
                            this.f23479k = true;
                            d7 d7Var = new d7(c(this.f23473e));
                            if (d7Var.b() == null && d7Var.a()) {
                                this.f23475g.a();
                            }
                            this.f23474f.a(str4);
                            return;
                        } catch (MalformedURLException e10) {
                            throw new IllegalArgumentException(e10);
                        }
                    }
                    a.a("Invalid App Key: %s", str5);
                    return;
                }
                a.a("Invalid App ID: %s", str4);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final boolean a(String str) {
        if (this.f23473e != null) {
            return true;
        }
        if (!a.f22314b) {
            return false;
        }
        a.d(str + ": Should be called after initializing the SDK");
        return false;
    }

    public void a(Activity activity) {
        s6 s6Var;
        if (a.m4366b((Object) activity, "onActivityStart: The given activity was null")) {
            a.c("onActivityStart");
            b.a(activity.getApplication());
            b.f22374b++;
            b.f22375c.a(activity);
            b.f22376d.add(activity);
            if (b("onActivityStart") && a() && (s6Var = s6.f23176a) != null) {
                s6Var.a(activity);
            }
        }
    }

    public final boolean a() {
        m7 m7Var = this.f23476h;
        ScheduledFuture<?> scheduledFuture = m7Var.f22929d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            m7Var.f22929d = null;
        }
        if (!m7Var.f22927b.compareAndSet(false, true)) {
            return false;
        }
        a.e("New session started");
        x6 x6Var = m7Var.f22926a;
        d5 d5VarG = x6Var.f23391a.g();
        x6Var.f23391a.h();
        w4.a aVarA = x6Var.a(z4.APP, "bootup");
        x6Var.f23395e = SystemClock.elapsedRealtime();
        if (d5VarG != null) {
            aVarA.f23343s = d5VarG;
        }
        x6Var.a(aVarA);
        s5.f23173c.notifyObservers();
        this.f23469a.a();
        u7 u7Var = u7.f23238f;
        u7Var.f23243e.submit(new s7(u7Var));
        return true;
    }

    public void a(Map<String, Object> map, long j10) {
        this.f23475g.a(map, j10);
    }

    public void a(m6 m6Var) {
        this.f23484p = a7.a(m6Var);
    }

    public static synchronized void a(Runnable runnable) {
        try {
            if (f23467s == null) {
                f23467s = new Handler(Looper.getMainLooper());
            }
            f23467s.post(runnable);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
