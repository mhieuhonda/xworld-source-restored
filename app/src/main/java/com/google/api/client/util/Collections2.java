package com.google.api.client.util;

import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class Collections2 {
    private Collections2() {
    }

    public static <T> Collection<T> cast(Iterable<T> iterable) {
        return (Collection) iterable;
    }
}
