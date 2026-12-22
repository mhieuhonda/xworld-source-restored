package qf;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.j0;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.w1;
import org.bouncycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class e extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f43498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f43499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f43500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f43501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BigInteger f43502e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BigInteger f43503g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BigInteger f43504h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BigInteger f43505i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public BigInteger f43506j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b0 f43507k;

    public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        this.f43507k = null;
        this.f43498a = BigInteger.valueOf(0L);
        this.f43499b = bigInteger;
        this.f43500c = bigInteger2;
        this.f43501d = bigInteger3;
        this.f43502e = bigInteger4;
        this.f43503g = bigInteger5;
        this.f43504h = bigInteger6;
        this.f43505i = bigInteger7;
        this.f43506j = bigInteger8;
    }

    public static e getInstance(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(b0.getInstance(obj));
        }
        return null;
    }

    public BigInteger getCoefficient() {
        return this.f43506j;
    }

    public BigInteger getExponent1() {
        return this.f43504h;
    }

    public BigInteger getExponent2() {
        return this.f43505i;
    }

    public BigInteger getModulus() {
        return this.f43499b;
    }

    public BigInteger getPrime1() {
        return this.f43502e;
    }

    public BigInteger getPrime2() {
        return this.f43503g;
    }

    public BigInteger getPrivateExponent() {
        return this.f43501d;
    }

    public BigInteger getPublicExponent() {
        return this.f43500c;
    }

    public BigInteger getVersion() {
        return this.f43498a;
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(10);
        gVar.add(new p(this.f43498a));
        gVar.add(new p(getModulus()));
        gVar.add(new p(getPublicExponent()));
        gVar.add(new p(getPrivateExponent()));
        gVar.add(new p(getPrime1()));
        gVar.add(new p(getPrime2()));
        gVar.add(new p(getExponent1()));
        gVar.add(new p(getExponent2()));
        gVar.add(new p(getCoefficient()));
        b0 b0Var = this.f43507k;
        if (b0Var != null) {
            gVar.add(b0Var);
        }
        return new w1(gVar);
    }

    public e(b0 b0Var) {
        this.f43507k = null;
        Enumeration objects = b0Var.getObjects();
        p pVar = (p) objects.nextElement();
        int iIntValueExact = pVar.intValueExact();
        if (iIntValueExact < 0 || iIntValueExact > 1) {
            throw new IllegalArgumentException("wrong version for RSA private key");
        }
        this.f43498a = pVar.getValue();
        this.f43499b = ((p) objects.nextElement()).getValue();
        this.f43500c = ((p) objects.nextElement()).getValue();
        this.f43501d = ((p) objects.nextElement()).getValue();
        this.f43502e = ((p) objects.nextElement()).getValue();
        this.f43503g = ((p) objects.nextElement()).getValue();
        this.f43504h = ((p) objects.nextElement()).getValue();
        this.f43505i = ((p) objects.nextElement()).getValue();
        this.f43506j = ((p) objects.nextElement()).getValue();
        if (objects.hasMoreElements()) {
            this.f43507k = (b0) objects.nextElement();
        }
    }

    public static e getInstance(j0 j0Var, boolean z10) {
        return getInstance(b0.getInstance(j0Var, z10));
    }
}
