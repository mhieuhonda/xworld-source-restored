package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class bu implements com.google.android.play.integrity.internal.aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.az f18648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.az f18649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.az f18650c;

    private bu(com.google.android.play.integrity.internal.az azVar, com.google.android.play.integrity.internal.az azVar2, com.google.android.play.integrity.internal.az azVar3, com.google.android.play.integrity.internal.az azVar4) {
        this.f18648a = azVar;
        this.f18649b = azVar2;
        this.f18650c = azVar3;
    }

    public static bu b(com.google.android.play.integrity.internal.az azVar, com.google.android.play.integrity.internal.az azVar2, com.google.android.play.integrity.internal.az azVar3, com.google.android.play.integrity.internal.az azVar4) {
        return new bu(azVar, azVar2, azVar3, azVar4);
    }

    @Override // com.google.android.play.integrity.internal.bb, com.google.android.play.integrity.internal.ba
    public final /* bridge */ /* synthetic */ Object a() {
        return new bs((Context) this.f18648a.a(), (com.google.android.play.integrity.internal.s) this.f18649b.a(), ((az) this.f18650c).a(), new s());
    }
}
