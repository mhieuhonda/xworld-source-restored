package com.tapjoy.internal;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import j$.util.DesugarCollections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class w2 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static w2 f23296d = new w2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f23297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f23299c;

    public interface a {
    }

    public void a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        View viewC;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        boolean z10 = false;
        boolean z11 = runningAppProcessInfo.importance != 100;
        boolean z12 = true;
        for (q2 q2Var : DesugarCollections.unmodifiableCollection(v2.f23250c.f23252b)) {
            if (q2Var.d() && (viewC = q2Var.c()) != null && viewC.hasWindowFocus()) {
                z12 = false;
            }
        }
        if (z11 && z12) {
            z10 = true;
        }
        a(z10);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        a(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    public final void a(boolean z10) {
        if (this.f23298b != z10) {
            this.f23298b = z10;
            if (this.f23297a) {
                a();
                a aVar = this.f23299c;
                if (aVar != null) {
                    ((b3) aVar).a(!z10);
                }
            }
        }
    }

    public final void a() {
        boolean z10 = this.f23298b;
        Iterator it = DesugarCollections.unmodifiableCollection(v2.f23250c.f23251a).iterator();
        while (it.hasNext()) {
            k3 k3Var = ((q2) it.next()).f23091e;
            if (k3Var.f22858a.get() != null) {
                a3.f22331a.a(k3Var.e(), "setState", !z10 ? "foregrounded" : "backgrounded");
            }
        }
    }
}
