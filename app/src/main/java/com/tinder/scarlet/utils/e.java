package com.tinder.scarlet.utils;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e {
    @NotNull
    public static final Type getParameterUpperBound(@NotNull ParameterizedType parameterizedType, int i10) {
        Intrinsics.checkNotNullParameter(parameterizedType, "<this>");
        Type typeE = Utils.e(i10, parameterizedType);
        Intrinsics.checkNotNullExpressionValue(typeE, "getParameterUpperBound(index, this)");
        return typeE;
    }

    @NotNull
    public static final Class<?> getRawType(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        Class<?> clsF = Utils.f(type);
        Intrinsics.checkNotNullExpressionValue(clsF, "getRawType(this)");
        return clsF;
    }

    public static final boolean hasUnresolvableType(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        return Utils.g(type);
    }
}
