package com.google.common.collect;

import com.google.common.base.Preconditions;
import j$.lang.Iterable;
import j$.util.function.Consumer$CC;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class d5 {
    public static void a(Multimap multimap, final BiConsumer biConsumer) {
        Preconditions.checkNotNull(biConsumer);
        Iterable.EL.forEach(multimap.entries(), new Consumer() { // from class: com.google.common.collect.c5
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Map.Entry entry = (Map.Entry) obj;
                biConsumer.accept(entry.getKey(), entry.getValue());
            }

            public /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }
}
