package com.google.android.play.integrity.internal;

import j$.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class ab extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ac f18702a;

    public ab(ac acVar) {
        Objects.requireNonNull(acVar);
        this.f18702a = acVar;
    }

    @Override // com.google.android.play.integrity.internal.t
    public final void b() {
        ae aeVar = this.f18702a.f18703a;
        ae.t(aeVar);
        aeVar.f18718o = null;
        aeVar.f18711h = false;
    }
}
