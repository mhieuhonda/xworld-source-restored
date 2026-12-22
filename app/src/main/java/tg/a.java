package tg;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.w1;
import org.bouncycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class a extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f46523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p f46524b;

    public a(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f46523a = new p(bigInteger);
        this.f46524b = new p(bigInteger2);
    }

    public static a getInstance(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(b0.getInstance(obj));
        }
        return null;
    }

    public BigInteger getG() {
        return this.f46524b.getPositiveValue();
    }

    public BigInteger getP() {
        return this.f46523a.getPositiveValue();
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        g gVar = new g(2);
        gVar.add(this.f46523a);
        gVar.add(this.f46524b);
        return new w1(gVar);
    }

    public a(b0 b0Var) {
        Enumeration objects = b0Var.getObjects();
        this.f46523a = (p) objects.nextElement();
        this.f46524b = (p) objects.nextElement();
    }
}
