package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
final class bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ac f18609a;

    public static synchronized ac a(Context context, boolean z10) {
        try {
            if (f18609a == null) {
                ab abVar = new ab(null);
                abVar.a(com.google.android.play.integrity.internal.ag.a(context));
                f18609a = abVar.b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f18609a;
    }
}
