package li;

import org.bouncycastle.crypto.o;
import org.bouncycastle.pqc.legacy.math.linearalgebra.n;

/* JADX INFO: loaded from: classes7.dex */
public class e implements org.bouncycastle.crypto.f {
    public static final int DEFAULT_M = 11;
    public static final int DEFAULT_T = 50;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o f33005e;

    public e() {
        this(11, 50);
    }

    public int getFieldPoly() {
        return this.f33004d;
    }

    public int getM() {
        return this.f33001a;
    }

    public int getN() {
        return this.f33003c;
    }

    public int getT() {
        return this.f33002b;
    }

    public e(int i10) {
        this(i10, (o) null);
    }

    public e(int i10, int i11) {
        this(i10, i11, (o) null);
    }

    public e(int i10, int i11, int i12) {
        this(i10, i11, i12, null);
    }

    public e(int i10, int i11, int i12, o oVar) {
        this.f33001a = i10;
        if (i10 < 1) {
            throw new IllegalArgumentException("m must be positive");
        }
        if (i10 > 32) {
            throw new IllegalArgumentException(" m is too large");
        }
        int i13 = 1 << i10;
        this.f33003c = i13;
        this.f33002b = i11;
        if (i11 < 0) {
            throw new IllegalArgumentException("t must be positive");
        }
        if (i11 > i13) {
            throw new IllegalArgumentException("t must be less than n = 2^m");
        }
        if (n.degree(i12) != i10 || !n.isIrreducible(i12)) {
            throw new IllegalArgumentException("polynomial is not a field polynomial for GF(2^m)");
        }
        this.f33004d = i12;
        this.f33005e = oVar;
    }

    public e(int i10, int i11, o oVar) {
        if (i10 < 1) {
            throw new IllegalArgumentException("m must be positive");
        }
        if (i10 > 32) {
            throw new IllegalArgumentException("m is too large");
        }
        this.f33001a = i10;
        int i12 = 1 << i10;
        this.f33003c = i12;
        if (i11 < 0) {
            throw new IllegalArgumentException("t must be positive");
        }
        if (i11 > i12) {
            throw new IllegalArgumentException("t must be less than n = 2^m");
        }
        this.f33002b = i11;
        this.f33004d = n.getIrreduciblePolynomial(i10);
        this.f33005e = oVar;
    }

    public e(int i10, o oVar) {
        if (i10 < 1) {
            throw new IllegalArgumentException("key size must be positive");
        }
        this.f33001a = 0;
        this.f33003c = 1;
        while (true) {
            int i11 = this.f33003c;
            if (i11 >= i10) {
                int i12 = i11 >>> 1;
                this.f33002b = i12;
                int i13 = this.f33001a;
                this.f33002b = i12 / i13;
                this.f33004d = n.getIrreduciblePolynomial(i13);
                this.f33005e = oVar;
                return;
            }
            this.f33003c = i11 << 1;
            this.f33001a++;
        }
    }

    public e(o oVar) {
        this(11, 50, oVar);
    }
}
