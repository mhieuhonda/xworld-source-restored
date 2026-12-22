package io.adjoe.executor;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements Cancellable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f26863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AsyncCall f26864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f26865c;

    public c(AtomicBoolean atomicBoolean, AsyncCall asyncCall, Runnable runnable) {
        this.f26863a = atomicBoolean;
        this.f26864b = asyncCall;
        this.f26865c = runnable;
    }

    @Override // io.adjoe.executor.Cancellable
    public final void cancel() {
        if (this.f26863a.compareAndSet(false, true)) {
            this.f26864b.f26848a.getCpu().remove(this.f26865c);
        }
    }
}
