package com.google.common.math;

import j$.util.function.BiConsumer$CC;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements BiConsumer {
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ((StatsAccumulator) obj).addAll((StatsAccumulator) obj2);
    }

    public /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }
}
