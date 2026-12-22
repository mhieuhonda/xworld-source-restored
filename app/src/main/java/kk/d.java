package kk;

import java.math.BigInteger;
import java.util.Enumeration;
import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.g;
import org.spongycastle.asn1.k;
import org.spongycastle.asn1.m;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.s;
import org.spongycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class d extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f30191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f30192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f30193d;

    public d(int i10, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f30190a = i10;
        this.f30191b = new k(bigInteger);
        this.f30192c = new k(bigInteger2);
        this.f30193d = new k(bigInteger3);
    }

    public static d getInstance(y yVar, boolean z10) {
        return getInstance(s.getInstance(yVar, z10));
    }

    public BigInteger getA() {
        return this.f30193d.getPositiveValue();
    }

    public int getKeySize() {
        return this.f30190a;
    }

    public int getLKeySize() {
        return this.f30190a;
    }

    public BigInteger getP() {
        return this.f30191b.getPositiveValue();
    }

    public BigInteger getQ() {
        return this.f30192c.getPositiveValue();
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        g gVar = new g();
        gVar.add(new k(this.f30190a));
        gVar.add(this.f30191b);
        gVar.add(this.f30192c);
        gVar.add(this.f30193d);
        return new d1(gVar);
    }

    public static d getInstance(Object obj) {
        if (obj == null || (obj instanceof d)) {
            return (d) obj;
        }
        if (obj instanceof s) {
            return new d((s) obj);
        }
        throw new IllegalArgumentException("Invalid GOST3410Parameter: " + obj.getClass().getName());
    }

    public d(s sVar) {
        Enumeration objects = sVar.getObjects();
        this.f30190a = ((k) objects.nextElement()).getValue().intValue();
        this.f30191b = (k) objects.nextElement();
        this.f30192c = (k) objects.nextElement();
        this.f30193d = (k) objects.nextElement();
    }
}
