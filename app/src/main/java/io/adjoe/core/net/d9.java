package io.adjoe.core.net;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class d9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d9 f25990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d9 f25991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d9 f25992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d9[] f25993d;

    static {
        d9 d9Var = new d9("USER", 0);
        f25990a = d9Var;
        d9 d9Var2 = new d9("PUBLISHER", 1);
        f25991b = d9Var2;
        d9 d9Var3 = new d9("SYSTEM", 2);
        f25992c = d9Var3;
        d9[] d9VarArr = {d9Var, d9Var2, d9Var3};
        f25993d = d9VarArr;
        kotlin.enums.b.enumEntries(d9VarArr);
    }

    public d9(String str, int i10) {
    }

    public static d9 valueOf(String str) {
        return (d9) Enum.valueOf(d9.class, str);
    }

    public static d9[] values() {
        return (d9[]) f25993d.clone();
    }
}
