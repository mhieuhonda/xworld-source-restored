package io.adjoe.core.net;

import android.app.Activity;
import android.os.Bundle;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.utils.ActivityLifecycleCallbacksListener;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f0 implements ActivityLifecycleCallbacksListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0 f26045b;

    public f0(g0 g0Var) {
        this.f26045b = g0Var;
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        ActivityLifecycleCallbacksListener.DefaultImpls.onActivityCreated(this, activity, bundle);
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        ActivityLifecycleCallbacksListener.DefaultImpls.onActivityDestroyed(this, activity);
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        ActivityLifecycleCallbacksListener.DefaultImpls.onActivityPaused(this, activity);
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        ActivityLifecycleCallbacksListener.DefaultImpls.onActivityResumed(this, activity);
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        ActivityLifecycleCallbacksListener.DefaultImpls.onActivitySaveInstanceState(this, activity, bundle);
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        d0 t10 = new d0(this, this.f26045b);
        kotlin.i iVar = g9.f26138a;
        Intrinsics.checkNotNullParameter(t10, "t");
        ((JoExecutorScope) g9.f26138a.getValue()).cpu(t10);
    }

    @Override // io.adjoe.utils.ActivityLifecycleCallbacksListener, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        e0 t10 = new e0(this, this.f26045b);
        kotlin.i iVar = g9.f26138a;
        Intrinsics.checkNotNullParameter(t10, "t");
        ((JoExecutorScope) g9.f26138a.getValue()).cpu(t10);
    }
}
