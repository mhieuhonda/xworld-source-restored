package io.adjoe.foundation;

import android.app.Activity;
import android.app.Application;
import io.adjoe.executor.JoExecutor;
import io.adjoe.foundation.y1;
import io.adjoe.utils.Time;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JoExecutor f27130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Application f27131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f27133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f27134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public x1 f27135f;

    public y1(Activity activity, JoExecutor executor) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f27130a = executor;
        this.f27131b = activity.getApplication();
        this.f27132c = System.identityHashCode(activity);
        this.f27133d = new AtomicBoolean(false);
    }

    public final y1 a(Time debounceTime, L onFallbackCancel) {
        Intrinsics.checkNotNullParameter(debounceTime, "debounceTime");
        Intrinsics.checkNotNullParameter(onFallbackCancel, "onFallbackCancel");
        final x1 x1Var = new x1(this, debounceTime, onFallbackCancel);
        this.f27130a.execute(new Runnable() { // from class: fb.g
            @Override // java.lang.Runnable
            public final void run() {
                y1.a(this.f24734a, x1Var);
            }
        });
        this.f27131b.registerActivityLifecycleCallbacks(x1Var);
        return this;
    }

    public static final void a(y1 this_apply, x1 listener) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(listener, "$listener");
        this_apply.f27135f = listener;
    }

    public final boolean a() {
        if (!this.f27133d.compareAndSet(false, true)) {
            return false;
        }
        Runnable runnable = this.f27134e;
        if (runnable != null) {
            this.f27130a.remove(runnable);
        }
        this.f27134e = null;
        x1 x1Var = this.f27135f;
        if (x1Var != null) {
            this.f27131b.unregisterActivityLifecycleCallbacks(x1Var);
        }
        this.f27135f = null;
        return true;
    }
}
