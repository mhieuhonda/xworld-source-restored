package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class at implements com.google.android.play.integrity.internal.aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.az f18586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.az f18587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.az f18588c;

    private at(com.google.android.play.integrity.internal.az azVar, com.google.android.play.integrity.internal.az azVar2, com.google.android.play.integrity.internal.az azVar3, com.google.android.play.integrity.internal.az azVar4) {
        this.f18586a = azVar;
        this.f18587b = azVar2;
        this.f18588c = azVar3;
    }

    public static at b(com.google.android.play.integrity.internal.az azVar, com.google.android.play.integrity.internal.az azVar2, com.google.android.play.integrity.internal.az azVar3, com.google.android.play.integrity.internal.az azVar4) {
        return new at(azVar, azVar2, azVar3, azVar4);
    }

    @Override // com.google.android.play.integrity.internal.bb, com.google.android.play.integrity.internal.ba
    public final /* bridge */ /* synthetic */ Object a() {
        return new ar((Context) this.f18586a.a(), (com.google.android.play.integrity.internal.s) this.f18587b.a(), ((az) this.f18588c).a(), new r());
    }
}
