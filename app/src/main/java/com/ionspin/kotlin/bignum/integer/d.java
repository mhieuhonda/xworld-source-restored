package com.ionspin.kotlin.bignum.integer;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    @NotNull
    public static final d INSTANCE = new d();

    public final boolean isSpecialHandlingForFloatNeeded(@NotNull Number number) {
        Intrinsics.checkNotNullParameter(number, "number");
        return false;
    }
}
