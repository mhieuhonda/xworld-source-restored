package com.tapjoy.internal;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class k1<N, T> extends WeakReference<T> implements i1<N, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f22853a;

    public k1(N n10, T t10, ReferenceQueue<? super T> referenceQueue) {
        super(t10, referenceQueue);
        this.f22853a = n10;
    }
}
