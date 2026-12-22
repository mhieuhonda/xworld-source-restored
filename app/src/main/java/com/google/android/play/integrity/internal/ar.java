package com.google.android.play.integrity.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import j$.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class ar extends ap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ap f18730a = new ar(new Object[0], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient Object[] f18731b;

    public ar(Object[] objArr, int i10) {
        this.f18731b = objArr;
    }

    @Override // com.google.android.play.integrity.internal.ap, com.google.android.play.integrity.internal.am
    public final int a(Object[] objArr, int i10) {
        System.arraycopy(this.f18731b, 0, objArr, 0, 0);
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.am
    public final int b() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.am
    public final int c() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.am
    public final Object[] e() {
        return this.f18731b;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        aj.a(i10, 0, FirebaseAnalytics.Param.INDEX);
        Object obj = this.f18731b[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }
}
