package com.tapjoy.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class s implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterator f23163a;

    public s(Iterator it) {
        this.f23163a = it;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f23163a;
    }
}
