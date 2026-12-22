package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface Function<F, T> extends java.util.function.Function<F, T> {
    @Override // java.util.function.Function
    @CanIgnoreReturnValue
    @ParametricNullness
    T apply(@ParametricNullness F f10);

    boolean equals(Object obj);
}
