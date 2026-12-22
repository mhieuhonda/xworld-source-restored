package com.tapjoy.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyUtil;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes6.dex */
public class n5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n5 f22961d = new n5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Application f22962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Application.ActivityLifecycleCallbacks f22963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet<String> f22964c = new HashSet<>();

    public static void b(Context context) {
        if (context == null) {
            return;
        }
        f22961d.a(context.getApplicationContext());
    }

    public static void c() {
        f22961d.a();
    }

    public final void a(Context context) {
        if (this.f22962a == null) {
            try {
                if (context instanceof Application) {
                    this.f22962a = (Application) context;
                } else {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    TapjoyUtil.runOnMainThread(new l5(this, countDownLatch));
                    countDownLatch.await();
                }
            } catch (Exception e10) {
                TapjoyLog.w("Tapjoy.ActivityTracker", Log.getStackTraceString(e10));
            }
            if (this.f22962a == null) {
                return;
            }
        }
        synchronized (this) {
            try {
                if (this.f22963b == null) {
                    Activity activityA = b.a();
                    if (activityA != null) {
                        this.f22964c.add(a(activityA));
                    }
                    m5 m5Var = new m5(this, this.f22964c);
                    this.f22963b = m5Var;
                    this.f22962a.registerActivityLifecycleCallbacks(m5Var);
                    a.d();
                }
            } finally {
            }
        }
    }

    public static /* synthetic */ Application b() {
        return (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
    }

    public final void a() {
        if (this.f22962a == null) {
            return;
        }
        synchronized (this) {
            try {
                Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = this.f22963b;
                if (activityLifecycleCallbacks != null) {
                    this.f22962a.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
                    this.f22963b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static String a(Activity activity) {
        return activity.getClass().getName() + "@" + System.identityHashCode(activity);
    }
}
