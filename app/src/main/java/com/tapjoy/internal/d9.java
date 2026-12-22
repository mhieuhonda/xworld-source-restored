package com.tapjoy.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class d9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f22551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d9 f22556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d9 f22557g;

    public d9() {
        this.f22551a = new byte[8192];
        this.f22555e = true;
        this.f22554d = false;
    }

    public d9 a() {
        d9 d9Var = this.f22556f;
        d9 d9Var2 = d9Var != this ? d9Var : null;
        d9 d9Var3 = this.f22557g;
        d9Var3.f22556f = d9Var;
        this.f22556f.f22557g = d9Var3;
        this.f22556f = null;
        this.f22557g = null;
        return d9Var2;
    }

    public d9(d9 d9Var) {
        this(d9Var.f22551a, d9Var.f22552b, d9Var.f22553c);
        d9Var.f22554d = true;
    }

    public d9 a(d9 d9Var) {
        d9Var.f22557g = this;
        d9Var.f22556f = this.f22556f;
        this.f22556f.f22557g = d9Var;
        this.f22556f = d9Var;
        return d9Var;
    }

    public d9(byte[] bArr, int i10, int i11) {
        this.f22551a = bArr;
        this.f22552b = i10;
        this.f22553c = i11;
        this.f22555e = false;
        this.f22554d = true;
    }

    public d9 a(int i10) {
        d9 d9VarA;
        if (i10 > 0 && i10 <= this.f22553c - this.f22552b) {
            if (i10 >= 1024) {
                d9VarA = new d9(this);
            } else {
                d9VarA = e9.a();
                System.arraycopy(this.f22551a, this.f22552b, d9VarA.f22551a, 0, i10);
            }
            d9VarA.f22553c = d9VarA.f22552b + i10;
            this.f22552b += i10;
            this.f22557g.a(d9VarA);
            return d9VarA;
        }
        throw new IllegalArgumentException();
    }

    public void a(d9 d9Var, int i10) {
        if (d9Var.f22555e) {
            int i11 = d9Var.f22553c;
            int i12 = i11 + i10;
            if (i12 > 8192) {
                if (!d9Var.f22554d) {
                    int i13 = d9Var.f22552b;
                    if (i12 - i13 <= 8192) {
                        byte[] bArr = d9Var.f22551a;
                        System.arraycopy(bArr, i13, bArr, 0, i11 - i13);
                        d9Var.f22553c -= d9Var.f22552b;
                        d9Var.f22552b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.f22551a, this.f22552b, d9Var.f22551a, d9Var.f22553c, i10);
            d9Var.f22553c += i10;
            this.f22552b += i10;
            return;
        }
        throw new IllegalArgumentException();
    }
}
