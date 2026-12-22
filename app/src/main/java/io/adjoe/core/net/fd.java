package io.adjoe.core.net;

/* JADX INFO: loaded from: classes6.dex */
public final class fd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x5 f26094c;

    public fd(int i10, String str, x5 x5Var) {
        this.f26092a = i10;
        this.f26093b = str;
        this.f26094c = x5Var;
    }

    public final boolean a() {
        int i10 = this.f26092a;
        return i10 >= 200 && i10 < 300;
    }

    public final String toString() {
        return "Result{code=" + this.f26092a + ", response='" + this.f26093b + "', errorResponse=" + this.f26094c + ", headers=null}";
    }
}
