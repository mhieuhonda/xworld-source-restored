package com.fasterxml.jackson.databind.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public class c implements Iterator, Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f18224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18225b = 0;

    public c(Object[] objArr) {
        this.f18224a = objArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f18225b < this.f18224a.length;
    }

    @Override // java.lang.Iterable
    public Iterator<Object> iterator() {
        return this;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i10 = this.f18225b;
        Object[] objArr = this.f18224a;
        if (i10 >= objArr.length) {
            throw new NoSuchElementException();
        }
        this.f18225b = i10 + 1;
        return objArr[i10];
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
