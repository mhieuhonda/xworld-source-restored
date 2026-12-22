package com.google.common.math;

import java.util.function.ObjIntConsumer;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements ObjIntConsumer {
    @Override // java.util.function.ObjIntConsumer
    public final void accept(Object obj, int i10) {
        ((StatsAccumulator) obj).add(i10);
    }
}
