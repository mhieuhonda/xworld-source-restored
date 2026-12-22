package com.tapjoy.internal;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes6.dex */
public final class h4<T> extends AbstractList<T> implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<T> f22713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<T> f22714b;

    public h4(List<T> list) {
        this.f22713a = list;
        this.f22714b = list;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, T t10) {
        List<T> list = this.f22714b;
        List<T> list2 = this.f22713a;
        if (list == list2) {
            this.f22714b = new ArrayList(list2);
        }
        this.f22714b.add(i10, t10);
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i10) {
        return this.f22714b.get(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public T remove(int i10) {
        List<T> list = this.f22714b;
        List<T> list2 = this.f22713a;
        if (list == list2) {
            this.f22714b = new ArrayList(list2);
        }
        return this.f22714b.remove(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public T set(int i10, T t10) {
        List<T> list = this.f22714b;
        List<T> list2 = this.f22713a;
        if (list == list2) {
            this.f22714b = new ArrayList(list2);
        }
        return this.f22714b.set(i10, t10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f22714b.size();
    }
}
