package io.adjoe.core.net;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class og {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final og f26394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final og f26395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ og[] f26396c;

    static {
        og ogVar = new og("TIME_BASED", 0);
        f26394a = ogVar;
        og ogVar2 = new og("EVENT_BASED", 1);
        f26395b = ogVar2;
        og[] ogVarArr = {ogVar, ogVar2};
        f26396c = ogVarArr;
        kotlin.enums.b.enumEntries(ogVarArr);
    }

    public og(String str, int i10) {
    }

    public static og valueOf(String str) {
        return (og) Enum.valueOf(og.class, str);
    }

    public static og[] values() {
        return (og[]) f26396c.clone();
    }
}
