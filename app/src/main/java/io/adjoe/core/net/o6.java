package io.adjoe.core.net;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class o6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o6 f26380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o6 f26381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ o6[] f26382c;

    static {
        o6 o6Var = new o6("FATAL", 0);
        f26380a = o6Var;
        o6 o6Var2 = new o6("ERROR", 1);
        f26381b = o6Var2;
        o6[] o6VarArr = {o6Var, o6Var2, new o6("WARN", 2), new o6(nd.e.LEVEL_NAME_INFO, 3), new o6(nd.e.LEVEL_NAME_DEBUG, 4)};
        f26382c = o6VarArr;
        kotlin.enums.b.enumEntries(o6VarArr);
    }

    public o6(String str, int i10) {
    }

    public static o6 valueOf(String str) {
        return (o6) Enum.valueOf(o6.class, str);
    }

    public static o6[] values() {
        return (o6[]) f26382c.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        String lowerCase = name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
