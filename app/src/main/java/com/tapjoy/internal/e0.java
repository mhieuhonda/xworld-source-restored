package com.tapjoy.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class e0<K, V> implements h0<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0<K, V> f22559a;

    public e0(f0<K, V> f0Var) {
        this.f22559a = f0Var;
    }

    @Override // com.tapjoy.internal.d0
    public V get(K k10) {
        c0 c0VarA;
        V v10;
        synchronized (this.f22559a) {
            c0VarA = this.f22559a.a(k10, false);
        }
        if (c0VarA == null) {
            return null;
        }
        synchronized (c0VarA) {
            v10 = (V) c0VarA.f22449a;
        }
        return v10;
    }

    @Override // com.tapjoy.internal.d0
    public void put(K k10, V v10) {
        c0 c0VarA;
        synchronized (this.f22559a) {
            c0VarA = this.f22559a.a(k10, true);
        }
        synchronized (c0VarA) {
            c0VarA.f22449a = v10;
        }
    }
}
