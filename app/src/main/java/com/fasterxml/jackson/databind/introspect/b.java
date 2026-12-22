package com.fasterxml.jackson.databind.introspect;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public final a annotated;
    public final Object metadata;

    public b(a aVar, Object obj) {
        this.annotated = aVar;
        this.metadata = obj;
    }

    public static <A extends a, M> b of(A a10, M m10) {
        return new b(a10, m10);
    }
}
