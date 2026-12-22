package com.google.android.play.core.integrity;

/* JADX INFO: loaded from: classes4.dex */
public final class az implements com.google.android.play.integrity.internal.aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.az f18603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.az f18604b;

    private az(com.google.android.play.integrity.internal.az azVar, com.google.android.play.integrity.internal.az azVar2) {
        this.f18603a = azVar;
        this.f18604b = azVar2;
    }

    public static az c(com.google.android.play.integrity.internal.az azVar, com.google.android.play.integrity.internal.az azVar2) {
        return new az(azVar, azVar2);
    }

    @Override // com.google.android.play.integrity.internal.bb, com.google.android.play.integrity.internal.ba
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ay a() {
        return new ay(this.f18603a, this.f18604b);
    }
}
