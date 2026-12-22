package org.bouncycastle.jce.provider;

/* JADX INFO: loaded from: classes7.dex */
public class e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e0 f35502b = new e0(33023);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35503a;

    public e0() {
        this(0);
    }

    public void a(e0 e0Var) {
        this.f35503a = e0Var.b() | this.f35503a;
    }

    public int b() {
        return this.f35503a;
    }

    public boolean c(e0 e0Var) {
        return ((e0Var.b() ^ this.f35503a) | this.f35503a) != 0;
    }

    public e0 d(e0 e0Var) {
        e0 e0Var2 = new e0();
        e0Var2.a(new e0(e0Var.b() & this.f35503a));
        return e0Var2;
    }

    public boolean e() {
        return this.f35503a == f35502b.f35503a;
    }

    public e0(int i10) {
        this.f35503a = i10;
    }

    public e0(wf.c0 c0Var) {
        this.f35503a = c0Var.intValue();
    }
}
