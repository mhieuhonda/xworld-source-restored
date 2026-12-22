package com.google.android.play.core.integrity;

/* JADX INFO: loaded from: classes4.dex */
public final class bz implements com.google.android.play.integrity.internal.aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.az f18660a;

    private bz(com.google.android.play.integrity.internal.az azVar) {
        this.f18660a = azVar;
    }

    public static bz b(com.google.android.play.integrity.internal.az azVar) {
        return new bz(azVar);
    }

    @Override // com.google.android.play.integrity.internal.bb, com.google.android.play.integrity.internal.ba
    public final /* bridge */ /* synthetic */ Object a() {
        return new by((bs) this.f18660a.a());
    }
}
