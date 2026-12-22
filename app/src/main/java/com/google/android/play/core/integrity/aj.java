package com.google.android.play.core.integrity;

/* JADX INFO: loaded from: classes4.dex */
public final class aj implements com.google.android.play.integrity.internal.aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.az f18563a;

    private aj(com.google.android.play.integrity.internal.az azVar) {
        this.f18563a = azVar;
    }

    public static aj b(com.google.android.play.integrity.internal.az azVar) {
        return new aj(azVar);
    }

    @Override // com.google.android.play.integrity.internal.bb, com.google.android.play.integrity.internal.ba
    public final /* bridge */ /* synthetic */ Object a() {
        return new ai((ar) this.f18563a.a());
    }
}
