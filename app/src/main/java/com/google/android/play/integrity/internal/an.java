package com.google.android.play.integrity.internal;

/* JADX INFO: loaded from: classes4.dex */
final class an extends al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ap f18723a;

    public an(ap apVar, int i10) {
        super(apVar.size(), i10);
        this.f18723a = apVar;
    }

    @Override // com.google.android.play.integrity.internal.al
    public final Object a(int i10) {
        return this.f18723a.get(i10);
    }
}
