package com.tapjoy.internal;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class m1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<T> f22907a;

    public T a() {
        WeakReference<T> weakReference = this.f22907a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public void a(T t10) {
        this.f22907a = new WeakReference<>(t10);
    }
}
