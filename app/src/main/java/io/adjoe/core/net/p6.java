package io.adjoe.core.net;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class p6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f26405a;

    public p6() {
        this.f26405a = new HashMap();
    }

    public final p6 a(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key != null && key.length() != 0) {
            this.f26405a.put(key, String.valueOf(obj));
        }
        return this;
    }

    public p6(p6 loggerFields) {
        Intrinsics.checkNotNullParameter(loggerFields, "loggerFields");
        HashMap map = new HashMap();
        this.f26405a = map;
        map.putAll(loggerFields.f26405a);
    }

    public p6(HashMap newFields) {
        Intrinsics.checkNotNullParameter(newFields, "newFields");
        this.f26405a = new HashMap();
        for (Map.Entry entry : newFields.entrySet()) {
            a((String) entry.getKey(), entry.getValue());
        }
    }
}
