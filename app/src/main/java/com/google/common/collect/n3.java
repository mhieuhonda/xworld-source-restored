package com.google.common.collect;

import java.util.function.IntFunction;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n3 implements IntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImmutableList f18896a;

    @Override // java.util.function.IntFunction
    public final Object apply(int i10) {
        return this.f18896a.get(i10);
    }
}
