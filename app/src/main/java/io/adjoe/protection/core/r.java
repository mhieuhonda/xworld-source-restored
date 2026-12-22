package io.adjoe.protection.core;

/* JADX INFO: loaded from: classes6.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f27478c;

    public r(int i10, String str, l lVar) {
        this.f27476a = i10;
        this.f27477b = str;
        this.f27478c = lVar;
    }

    public final l a() {
        return this.f27478c;
    }

    public final String b() {
        return this.f27477b;
    }

    public final boolean c() {
        int i10 = this.f27476a;
        return i10 >= 200 && i10 < 300;
    }

    public final String toString() {
        return "Result{code=" + this.f27476a + ", response='" + this.f27477b + "', errorResponse=" + this.f27478c + ", headers=" + ((Object) null) + kotlinx.serialization.json.internal.b.END_OBJ;
    }
}
