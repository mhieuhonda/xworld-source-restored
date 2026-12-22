package io.adjoe.core.net;

import android.app.Application;
import io.adjoe.internal.lifecycle.AppState;
import io.adjoe.internal.lifecycle.AppStateNotifier;
import io.adjoe.logger.JoeLogger;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 implements AppStateNotifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f26106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f26107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f26108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AppState f26109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f0 f26110e;

    public g0(Application app2) {
        Intrinsics.checkNotNullParameter(app2, "app");
        this.f26106a = app2;
        this.f26107b = new AtomicBoolean(false);
        this.f26108c = new LinkedHashSet();
        this.f26109d = AppState.BACKGROUND;
        this.f26110e = new f0(this);
    }

    public final void a() {
        if (this.f26107b.compareAndSet(false, true)) {
            this.f26106a.registerActivityLifecycleCallbacks(this.f26110e);
        }
    }

    public final void b() {
        if (this.f26107b.compareAndSet(true, false)) {
            try {
                this.f26106a.unregisterActivityLifecycleCallbacks(this.f26110e);
            } catch (Exception e10) {
                ((JoeLogger) e7.f26033a.getValue()).trace("Failed to unregister activity lifecycle callbacks: " + e10.getMessage()).withTag(f7.f26069k).log();
            }
            AppState appState = AppState.BACKGROUND;
            this.f26109d = appState;
            if (this.f26107b.get()) {
                Iterator it = this.f26108c.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(appState);
                }
            }
        }
    }

    @Override // io.adjoe.internal.lifecycle.AppStateNotifier
    public final AppState getState() {
        return this.f26109d;
    }

    @Override // io.adjoe.internal.lifecycle.AppStateNotifier
    public final void onStateChange(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.f26108c.add(listener)) {
            listener.invoke(this.f26109d);
        }
    }
}
