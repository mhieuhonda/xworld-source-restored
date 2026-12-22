package com.google.firebase.datastorage;

import androidx.datastore.preferences.core.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {o5.a.GPS_DIRECTION_TRUE, "Landroidx/datastore/preferences/core/c;", "Landroidx/datastore/preferences/core/c$a;", v8.a.DID_METHOD_KEY, "defaultValue", "getOrDefault", "(Landroidx/datastore/preferences/core/c;Landroidx/datastore/preferences/core/c$a;Ljava/lang/Object;)Ljava/lang/Object;", "com.google.firebase-firebase-common"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class JavaDataStorageKt {
    public static final <T> T getOrDefault(@NotNull c cVar, @NotNull c.a key, T t10) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        T t11 = (T) cVar.get(key);
        return t11 == null ? t10 : t11;
    }
}
