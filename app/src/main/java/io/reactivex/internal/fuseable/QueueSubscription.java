package io.reactivex.internal.fuseable;

import gk.d;

/* JADX INFO: loaded from: classes6.dex */
public interface QueueSubscription<T> extends QueueFuseable<T>, d {
    @Override // gk.d
    /* synthetic */ void cancel();

    @Override // gk.d
    /* synthetic */ void request(long j10);
}
