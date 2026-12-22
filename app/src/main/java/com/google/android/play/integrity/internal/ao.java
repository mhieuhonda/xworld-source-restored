package com.google.android.play.integrity.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import j$.util.Objects;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class ao extends ap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient int f18724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient int f18725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ap f18726c;

    public ao(ap apVar, int i10, int i11) {
        Objects.requireNonNull(apVar);
        this.f18726c = apVar;
        this.f18724a = i10;
        this.f18725b = i11;
    }

    @Override // com.google.android.play.integrity.internal.am
    public final int b() {
        return this.f18726c.c() + this.f18724a + this.f18725b;
    }

    @Override // com.google.android.play.integrity.internal.am
    public final int c() {
        return this.f18726c.c() + this.f18724a;
    }

    @Override // com.google.android.play.integrity.internal.am
    public final Object[] e() {
        return this.f18726c.e();
    }

    @Override // com.google.android.play.integrity.internal.ap
    /* JADX INFO: renamed from: f */
    public final ap subList(int i10, int i11) {
        aj.c(i10, i11, this.f18725b);
        int i12 = this.f18724a;
        return this.f18726c.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        aj.a(i10, this.f18725b, FirebaseAnalytics.Param.INDEX);
        return this.f18726c.get(i10 + this.f18724a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18725b;
    }

    @Override // com.google.android.play.integrity.internal.ap, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
