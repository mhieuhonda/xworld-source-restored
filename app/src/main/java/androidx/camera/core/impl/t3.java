package androidx.camera.core.impl;

import androidx.camera.core.t2;

/* JADX INFO: loaded from: classes.dex */
public final class t3 implements androidx.camera.core.t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.camera.core.t2 f2876b;

    public t3(long j10, androidx.camera.core.t2 t2Var) {
        androidx.core.util.i.checkArgument(j10 >= 0, "Timeout must be non-negative.");
        this.f2875a = j10;
        this.f2876b = t2Var;
    }

    @Override // androidx.camera.core.t2
    public long getTimeoutInMillis() {
        return this.f2875a;
    }

    @Override // androidx.camera.core.t2
    public t2.c onRetryDecisionRequested(t2.b bVar) {
        t2.c cVarOnRetryDecisionRequested = this.f2876b.onRetryDecisionRequested(bVar);
        return (getTimeoutInMillis() <= 0 || bVar.getExecutedTimeInMillis() < getTimeoutInMillis() - cVarOnRetryDecisionRequested.getRetryDelayInMillis()) ? cVarOnRetryDecisionRequested : t2.c.NOT_RETRY;
    }
}
