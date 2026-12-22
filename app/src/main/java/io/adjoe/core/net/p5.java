package io.adjoe.core.net;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class p5 {
    public static final boolean a(Throwable th2, Class expected) {
        Intrinsics.checkNotNullParameter(expected, "expected");
        if (th2 != null) {
            return expected.isInstance(th2) || a(th2.getCause(), expected);
        }
        return false;
    }
}
