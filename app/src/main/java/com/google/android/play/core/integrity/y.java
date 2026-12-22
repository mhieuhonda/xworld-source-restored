package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
final class y implements ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f18692a;

    private y() {
        throw null;
    }

    public final y a(Context context) {
        context.getClass();
        this.f18692a = context;
        return this;
    }

    @Override // com.google.android.play.core.integrity.ae
    public final z b() {
        com.google.android.play.integrity.internal.ay.a(this.f18692a, Context.class);
        return new z(this.f18692a);
    }

    public /* synthetic */ y(aa aaVar) {
    }
}
