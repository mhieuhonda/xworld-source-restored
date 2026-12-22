package com.tapjoy.internal;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f0<K, V> implements d0<K, V> {
    public abstract c0 a(Object obj, boolean z10);

    @Override // com.tapjoy.internal.d0
    public V get(K k10) {
        c0 c0VarA = a(k10, false);
        if (c0VarA != null) {
            return (V) c0VarA.f22449a;
        }
        return null;
    }
}
