package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
final class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static z f18561a;

    public static synchronized z a(Context context) {
        try {
            if (f18561a == null) {
                y yVar = new y(null);
                yVar.a(com.google.android.play.integrity.internal.ag.a(context));
                f18561a = yVar.b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f18561a;
    }
}
