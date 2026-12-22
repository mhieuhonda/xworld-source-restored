package io.adjoe.utils;

import io.adjoe.joshi.Joshi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"toJson", "", "Lio/adjoe/joshi/Joshi;", "type", "Ljava/lang/Class;", "value", "", "utils_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class JoshiKt {
    public static final String toJson(Joshi joshi, Class<?> type, Object value) {
        Intrinsics.checkNotNullParameter(joshi, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        return joshi.adapter((Class) type).toJson(value);
    }
}
