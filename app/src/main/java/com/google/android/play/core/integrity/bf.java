package com.google.android.play.core.integrity;

/* JADX INFO: loaded from: classes4.dex */
public final class bf implements com.google.android.play.integrity.internal.aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.az f18614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.az f18615b;

    private bf(com.google.android.play.integrity.internal.az azVar, com.google.android.play.integrity.internal.az azVar2) {
        this.f18614a = azVar;
        this.f18615b = azVar2;
    }

    public static bf b(com.google.android.play.integrity.internal.az azVar, com.google.android.play.integrity.internal.az azVar2) {
        return new bf(azVar, azVar2);
    }

    @Override // com.google.android.play.integrity.internal.bb, com.google.android.play.integrity.internal.ba
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.play.integrity.internal.az azVar = this.f18615b;
        return new be((bs) this.f18614a.a(), (by) azVar.a());
    }
}
