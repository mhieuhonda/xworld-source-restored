package io.adjoe.core.net;

/* JADX INFO: loaded from: classes6.dex */
public final class x5 extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26720b;

    public x5(String str, int i10, int i11) {
        super("Http Error");
        this.f26719a = i10;
        this.f26720b = str;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "HttpStatusException{code=" + this.f26719a + ", errorBody='" + this.f26720b + "'}'" + super.toString();
    }

    public x5(String str, int i10) {
        super(str);
        this.f26719a = i10;
    }

    public x5(q8 q8Var) {
        super(q8Var);
        this.f26719a = -998;
    }

    public x5(String str, Exception exc, int i10) {
        super(str, exc);
        this.f26719a = i10;
    }
}
