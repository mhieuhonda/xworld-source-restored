package qf;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.w1;
import org.bouncycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class b extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f43490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p f43491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f43492c;

    public b(BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        this.f43490a = new p(bigInteger);
        this.f43491b = new p(bigInteger2);
        this.f43492c = i10 != 0 ? new p(i10) : null;
    }

    public static b getInstance(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(b0.getInstance(obj));
        }
        return null;
    }

    public BigInteger getG() {
        return this.f43491b.getPositiveValue();
    }

    public BigInteger getL() {
        p pVar = this.f43492c;
        if (pVar == null) {
            return null;
        }
        return pVar.getPositiveValue();
    }

    public BigInteger getP() {
        return this.f43490a.getPositiveValue();
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        org.bouncycastle.asn1.g gVar = new org.bouncycastle.asn1.g(3);
        gVar.add(this.f43490a);
        gVar.add(this.f43491b);
        if (getL() != null) {
            gVar.add(this.f43492c);
        }
        return new w1(gVar);
    }

    public b(b0 b0Var) {
        Enumeration objects = b0Var.getObjects();
        this.f43490a = p.getInstance(objects.nextElement());
        this.f43491b = p.getInstance(objects.nextElement());
        this.f43492c = objects.hasMoreElements() ? (p) objects.nextElement() : null;
    }
}
