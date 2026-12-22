package io.adjoe.foundation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.adjoe.foundation.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC1105b {
    public static String a(String str, int i10, String str2) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, str2);
        return string;
    }
}
