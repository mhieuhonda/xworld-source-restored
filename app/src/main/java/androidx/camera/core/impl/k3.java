package androidx.camera.core.impl;

import androidx.camera.core.t2;

/* JADX INFO: loaded from: classes.dex */
public interface k3 extends androidx.camera.core.t2 {
    androidx.camera.core.t2 copy(long j10);

    @Override // androidx.camera.core.t2
    /* bridge */ /* synthetic */ long getTimeoutInMillis();

    @Override // androidx.camera.core.t2
    /* synthetic */ t2.c onRetryDecisionRequested(t2.b bVar);
}
