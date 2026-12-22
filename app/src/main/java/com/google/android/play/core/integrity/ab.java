package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
final class ab implements ba {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f18549a;

    private ab() {
        throw null;
    }

    public final ab a(Context context) {
        context.getClass();
        this.f18549a = context;
        return this;
    }

    @Override // com.google.android.play.core.integrity.ba
    public final ac b() {
        com.google.android.play.integrity.internal.ay.a(this.f18549a, Context.class);
        return new ac(this.f18549a);
    }

    public /* synthetic */ ab(ad adVar) {
    }
}
