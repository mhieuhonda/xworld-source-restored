package mf;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.j0;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.w1;
import org.bouncycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class d extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p f33171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f33172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p f33173d;

    public d(int i10, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f33170a = i10;
        this.f33171b = new p(bigInteger);
        this.f33172c = new p(bigInteger2);
        this.f33173d = new p(bigInteger3);
    }

    public static d getInstance(Object obj) {
        if (obj == null || (obj instanceof d)) {
            return (d) obj;
        }
        if (obj instanceof b0) {
            return new d((b0) obj);
        }
        throw new IllegalArgumentException("Invalid GOST3410Parameter: " + obj.getClass().getName());
    }

    public BigInteger getA() {
        return this.f33173d.getPositiveValue();
    }

    public int getKeySize() {
        return this.f33170a;
    }

    public int getLKeySize() {
        return this.f33170a;
    }

    public BigInteger getP() {
        return this.f33171b.getPositiveValue();
    }

    public BigInteger getQ() {
        return this.f33172c.getPositiveValue();
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        g gVar = new g(4);
        gVar.add(new p(this.f33170a));
        gVar.add(this.f33171b);
        gVar.add(this.f33172c);
        gVar.add(this.f33173d);
        return new w1(gVar);
    }

    public d(b0 b0Var) {
        Enumeration objects = b0Var.getObjects();
        this.f33170a = ((p) objects.nextElement()).intValueExact();
        this.f33171b = (p) objects.nextElement();
        this.f33172c = (p) objects.nextElement();
        this.f33173d = (p) objects.nextElement();
    }

    public static d getInstance(j0 j0Var, boolean z10) {
        return getInstance(b0.getInstance(j0Var, z10));
    }
}
