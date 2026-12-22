package com.vk.id.internal.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface a {

    /* JADX INFO: renamed from: com.vk.id.internal.util.a$a, reason: collision with other inner class name */
    public static final class C0345a {
        public static <T> T getValue(@NotNull a aVar, Object obj, @NotNull m property) {
            Intrinsics.checkNotNullParameter(property, "property");
            return (T) aVar.get();
        }
    }

    Object get();

    Object getValue(Object obj, @NotNull m mVar);
}
