package io.adjoe.core.net;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class q5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q5 f26482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q5 f26483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q5 f26484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q5 f26485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ q5[] f26486f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26487a;

    static {
        q5 q5Var = new q5("BASIC", 0, "basic");
        f26482b = q5Var;
        q5 q5Var2 = new q5("ADVANCED", 1, "advanced");
        f26483c = q5Var2;
        q5 q5Var3 = new q5("STUDIO", 2, "studio");
        f26484d = q5Var3;
        q5 q5Var4 = new q5("INITIALIZATION", 3, "init");
        f26485e = q5Var4;
        q5[] q5VarArr = {q5Var, q5Var2, q5Var3, q5Var4};
        f26486f = q5VarArr;
        kotlin.enums.b.enumEntries(q5VarArr);
    }

    public q5(String str, int i10, String str2) {
        this.f26487a = str2;
    }

    public static q5 valueOf(String str) {
        return (q5) Enum.valueOf(q5.class, str);
    }

    public static q5[] values() {
        return (q5[]) f26486f.clone();
    }
}
