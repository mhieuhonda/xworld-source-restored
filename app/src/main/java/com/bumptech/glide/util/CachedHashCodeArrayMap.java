package com.bumptech.glide.util;

import androidx.collection.a;
import androidx.collection.l0;

/* JADX INFO: loaded from: classes3.dex */
public final class CachedHashCodeArrayMap<K, V> extends a {
    private int hashCode;

    @Override // androidx.collection.l0, java.util.Map
    public void clear() {
        this.hashCode = 0;
        super.clear();
    }

    @Override // androidx.collection.l0, java.util.Map
    public int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = super.hashCode();
        }
        return this.hashCode;
    }

    @Override // androidx.collection.l0, java.util.Map
    public V put(K k10, V v10) {
        this.hashCode = 0;
        return (V) super.put(k10, v10);
    }

    @Override // androidx.collection.l0
    public void putAll(l0 l0Var) {
        this.hashCode = 0;
        super.putAll(l0Var);
    }

    @Override // androidx.collection.l0
    public V removeAt(int i10) {
        this.hashCode = 0;
        return (V) super.removeAt(i10);
    }

    @Override // androidx.collection.l0
    public V setValueAt(int i10, V v10) {
        this.hashCode = 0;
        return (V) super.setValueAt(i10, v10);
    }
}
