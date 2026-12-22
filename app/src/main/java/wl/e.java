package wl;

import org.spongycastle.crypto.h;
import org.spongycastle.crypto.l;
import org.spongycastle.pqc.math.linearalgebra.n;

/* JADX INFO: loaded from: classes7.dex */
public class e implements h {
    public static final int DEFAULT_M = 11;
    public static final int DEFAULT_T = 50;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f47582e;

    public e() {
        this(11, 50);
    }

    public int getFieldPoly() {
        return this.f47581d;
    }

    public int getM() {
        return this.f47578a;
    }

    public int getN() {
        return this.f47580c;
    }

    public int getT() {
        return this.f47579b;
    }

    public e(l lVar) {
        this(11, 50, lVar);
    }

    public e(int i10) {
        this(i10, (l) null);
    }

    public e(int i10, l lVar) {
        if (i10 >= 1) {
            this.f47578a = 0;
            this.f47580c = 1;
            while (true) {
                int i11 = this.f47580c;
                if (i11 < i10) {
                    this.f47580c = i11 << 1;
                    this.f47578a++;
                } else {
                    int i12 = i11 >>> 1;
                    this.f47579b = i12;
                    int i13 = this.f47578a;
                    this.f47579b = i12 / i13;
                    this.f47581d = n.getIrreduciblePolynomial(i13);
                    this.f47582e = lVar;
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("key size must be positive");
        }
    }

    public e(int i10, int i11) {
        this(i10, i11, (l) null);
    }

    public e(int i10, int i11, l lVar) {
        if (i10 < 1) {
            throw new IllegalArgumentException("m must be positive");
        }
        if (i10 <= 32) {
            this.f47578a = i10;
            int i12 = 1 << i10;
            this.f47580c = i12;
            if (i11 < 0) {
                throw new IllegalArgumentException("t must be positive");
            }
            if (i11 <= i12) {
                this.f47579b = i11;
                this.f47581d = n.getIrreduciblePolynomial(i10);
                this.f47582e = lVar;
                return;
            }
            throw new IllegalArgumentException("t must be less than n = 2^m");
        }
        throw new IllegalArgumentException("m is too large");
    }

    public e(int i10, int i11, int i12) {
        this(i10, i11, i12, null);
    }

    public e(int i10, int i11, int i12, l lVar) {
        this.f47578a = i10;
        if (i10 < 1) {
            throw new IllegalArgumentException("m must be positive");
        }
        if (i10 <= 32) {
            int i13 = 1 << i10;
            this.f47580c = i13;
            this.f47579b = i11;
            if (i11 < 0) {
                throw new IllegalArgumentException("t must be positive");
            }
            if (i11 <= i13) {
                if (n.degree(i12) == i10 && n.isIrreducible(i12)) {
                    this.f47581d = i12;
                    this.f47582e = lVar;
                    return;
                }
                throw new IllegalArgumentException("polynomial is not a field polynomial for GF(2^m)");
            }
            throw new IllegalArgumentException("t must be less than n = 2^m");
        }
        throw new IllegalArgumentException(" m is too large");
    }
}
