package io.adjoe.foundation;

import android.app.Activity;
import android.os.Bundle;
import io.adjoe.executor.JoExecutor;
import io.adjoe.foundation.x1;
import io.adjoe.utils.ActivityLifecycleCallbacksListener;
import io.adjoe.utils.Time;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class x1 implements ActivityLifecycleCallbacksListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y1 f27123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Time f27124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ L f27125c;

    public x1(y1 y1Var, Time time, L l10) {
        this.f27123a = y1Var;
        this.f27124b = time;
        this.f27125c = l10;
    }

    public static final void a(y1 this_apply) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Runnable runnable = this_apply.f27134e;
        if (runnable != null) {
            this_apply.f27130a.remove(runnable);
        }
        this_apply.f27134e = null;
    }

    public static final void b(y1 this_apply, Function0 onFallbackCancel) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(onFallbackCancel, "$onFallbackCancel");
        if (this_apply.f27133d.get()) {
            return;
        }
        this_apply.a();
        onFallbackCancel.invoke();
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        ActivityLifecycleCallbacksListener.DefaultImpls.onActivityCreated(this, activity, bundle);
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int iIdentityHashCode = System.identityHashCode(activity);
        y1 y1Var = this.f27123a;
        if (iIdentityHashCode != y1Var.f27132c || y1Var.f27133d.get() || activity.isChangingConfigurations()) {
            return;
        }
        final y1 y1Var2 = this.f27123a;
        JoExecutor joExecutor = y1Var2.f27130a;
        final L l10 = this.f27125c;
        joExecutor.execute(new Runnable() { // from class: fb.d
            @Override // java.lang.Runnable
            public final void run() {
                x1.a(y1Var2, l10);
            }
        });
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int iIdentityHashCode = System.identityHashCode(activity);
        final y1 y1Var = this.f27123a;
        if (iIdentityHashCode != y1Var.f27132c) {
            return;
        }
        y1Var.f27130a.execute(new Runnable() { // from class: fb.c
            @Override // java.lang.Runnable
            public final void run() {
                x1.a(y1Var);
            }
        });
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.f27123a.f27133d.get()) {
            return;
        }
        int iIdentityHashCode = System.identityHashCode(activity);
        final y1 y1Var = this.f27123a;
        if (iIdentityHashCode != y1Var.f27132c) {
            return;
        }
        final L l10 = this.f27125c;
        final Runnable runnable = new Runnable() { // from class: fb.e
            @Override // java.lang.Runnable
            public final void run() {
                x1.b(y1Var, l10);
            }
        };
        final y1 y1Var2 = this.f27123a;
        y1Var2.f27130a.execute(new Runnable() { // from class: fb.f
            @Override // java.lang.Runnable
            public final void run() {
                x1.a(y1Var2, runnable);
            }
        });
        this.f27123a.f27130a.schedule(runnable, this.f27124b.toMillis(), TimeUnit.MILLISECONDS);
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        ActivityLifecycleCallbacksListener.DefaultImpls.onActivitySaveInstanceState(this, activity, bundle);
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        ActivityLifecycleCallbacksListener.DefaultImpls.onActivityStarted(this, activity);
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        ActivityLifecycleCallbacksListener.DefaultImpls.onActivityStopped(this, activity);
    }

    public static final void a(y1 this_apply, Runnable task) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(task, "$task");
        this_apply.f27134e = task;
    }

    public static final void a(y1 this_apply, Function0 onFallbackCancel) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(onFallbackCancel, "$onFallbackCancel");
        this_apply.a();
        onFallbackCancel.invoke();
    }
}
