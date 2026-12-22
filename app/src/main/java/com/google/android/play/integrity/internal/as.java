package com.google.android.play.integrity.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class as extends aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final as f18732a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object[] f18733d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient Object[] f18734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f18735c;

    static {
        Object[] objArr = new Object[0];
        f18733d = objArr;
        f18732a = new as(objArr, 0, objArr, 0, 0);
    }

    public as(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f18734b = objArr;
        this.f18735c = objArr2;
    }

    @Override // com.google.android.play.integrity.internal.am
    public final int a(Object[] objArr, int i10) {
        System.arraycopy(this.f18734b, 0, objArr, 0, 0);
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.f18735c.length;
        return false;
    }

    @Override // com.google.android.play.integrity.internal.aq, com.google.android.play.integrity.internal.am
    /* JADX INFO: renamed from: d */
    public final at iterator() {
        return f().listIterator(0);
    }

    @Override // com.google.android.play.integrity.internal.am
    public final Object[] e() {
        return this.f18734b;
    }

    @Override // com.google.android.play.integrity.internal.aq
    public final ap g() {
        int i10 = ap.f18728d;
        return ar.f18730a;
    }

    @Override // com.google.android.play.integrity.internal.aq, java.util.Collection, java.util.Set
    public final int hashCode() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.aq
    public final boolean i() {
        return true;
    }

    @Override // com.google.android.play.integrity.internal.aq, com.google.android.play.integrity.internal.am, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 0;
    }
}
