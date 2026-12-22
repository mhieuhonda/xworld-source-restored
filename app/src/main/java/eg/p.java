package eg;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class p implements org.bouncycastle.math.ec.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.bouncycastle.math.ec.e f24484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f24485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.bouncycastle.math.ec.i f24486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BigInteger f24487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BigInteger f24488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BigInteger f24489f;

    public p(org.bouncycastle.asn1.x9.g gVar) {
        this(gVar.getCurve(), gVar.getG(), gVar.getN(), gVar.getH(), gVar.getSeed());
    }

    public static org.bouncycastle.math.ec.i a(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.i iVar) {
        if (iVar == null) {
            throw new NullPointerException("Point cannot be null");
        }
        org.bouncycastle.math.ec.i iVarNormalize = org.bouncycastle.math.ec.c.importPoint(eVar, iVar).normalize();
        if (iVarNormalize.isInfinity()) {
            throw new IllegalArgumentException("Point at infinity");
        }
        if (iVarNormalize.isValid()) {
            return iVarNormalize;
        }
        throw new IllegalArgumentException("Point not on curve");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f24484a.equals(pVar.f24484a) && this.f24486c.equals(pVar.f24486c) && this.f24487d.equals(pVar.f24487d);
    }

    public org.bouncycastle.math.ec.e getCurve() {
        return this.f24484a;
    }

    public org.bouncycastle.math.ec.i getG() {
        return this.f24486c;
    }

    public BigInteger getH() {
        return this.f24488e;
    }

    public synchronized BigInteger getHInv() {
        try {
            if (this.f24489f == null) {
                this.f24489f = org.bouncycastle.util.b.modOddInverseVar(this.f24487d, this.f24488e);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f24489f;
    }

    public BigInteger getN() {
        return this.f24487d;
    }

    public byte[] getSeed() {
        return org.bouncycastle.util.a.clone(this.f24485b);
    }

    public int hashCode() {
        return ((((this.f24484a.hashCode() ^ 1028) * androidx.constraintlayout.core.widgets.i.OPTIMIZATION_STANDARD) ^ this.f24486c.hashCode()) * androidx.constraintlayout.core.widgets.i.OPTIMIZATION_STANDARD) ^ this.f24487d.hashCode();
    }

    public BigInteger validatePrivateScalar(BigInteger bigInteger) {
        if (bigInteger == null) {
            throw new NullPointerException("Scalar cannot be null");
        }
        if (bigInteger.compareTo(org.bouncycastle.math.ec.d.ONE) < 0 || bigInteger.compareTo(getN()) >= 0) {
            throw new IllegalArgumentException("Scalar is not in the interval [1, n - 1]");
        }
        return bigInteger;
    }

    public org.bouncycastle.math.ec.i validatePublicPoint(org.bouncycastle.math.ec.i iVar) {
        return a(getCurve(), iVar);
    }

    public p(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.i iVar, BigInteger bigInteger) {
        this(eVar, iVar, bigInteger, org.bouncycastle.math.ec.d.ONE, null);
    }

    public p(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.i iVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this(eVar, iVar, bigInteger, bigInteger2, null);
    }

    public p(org.bouncycastle.math.ec.e eVar, org.bouncycastle.math.ec.i iVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f24489f = null;
        if (eVar == null) {
            throw new NullPointerException("curve");
        }
        if (bigInteger == null) {
            throw new NullPointerException("n");
        }
        this.f24484a = eVar;
        this.f24486c = a(eVar, iVar);
        this.f24487d = bigInteger;
        this.f24488e = bigInteger2;
        this.f24485b = org.bouncycastle.util.a.clone(bArr);
    }
}
