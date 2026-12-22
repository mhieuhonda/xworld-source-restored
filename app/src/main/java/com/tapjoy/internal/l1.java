package com.tapjoy.internal;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes6.dex */
public class l1<N, T> extends ReferenceQueue<T> implements j1<N, T> {
    public k1<N, T> a(N n10, T t10) {
        return new k1<>(n10, t10, this);
    }

    @Override // java.lang.ref.ReferenceQueue
    public k1<N, T> poll() {
        return (k1) super.poll();
    }
}
