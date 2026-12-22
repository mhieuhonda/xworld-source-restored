package com.google.common.math;

import java.util.function.ObjDoubleConsumer;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements ObjDoubleConsumer {
    @Override // java.util.function.ObjDoubleConsumer
    public final void accept(Object obj, double d10) {
        ((StatsAccumulator) obj).add(d10);
    }
}
