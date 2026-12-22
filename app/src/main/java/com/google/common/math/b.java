package com.google.common.math;

import java.util.function.ObjLongConsumer;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements ObjLongConsumer {
    @Override // java.util.function.ObjLongConsumer
    public final void accept(Object obj, long j10) {
        ((StatsAccumulator) obj).add(j10);
    }
}
