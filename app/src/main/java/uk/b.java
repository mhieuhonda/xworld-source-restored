package uk;

import java.math.BigInteger;
import java.util.Enumeration;
import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.k;
import org.spongycastle.asn1.m;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.s;

/* JADX INFO: loaded from: classes7.dex */
public class b extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f46720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f46721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f46722c;

    public b(BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        this.f46720a = new k(bigInteger);
        this.f46721b = new k(bigInteger2);
        if (i10 != 0) {
            this.f46722c = new k(i10);
        } else {
            this.f46722c = null;
        }
    }

    public static b getInstance(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(s.getInstance(obj));
        }
        return null;
    }

    public BigInteger getG() {
        return this.f46721b.getPositiveValue();
    }

    public BigInteger getL() {
        k kVar = this.f46722c;
        if (kVar == null) {
            return null;
        }
        return kVar.getPositiveValue();
    }

    public BigInteger getP() {
        return this.f46720a.getPositiveValue();
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        org.spongycastle.asn1.g gVar = new org.spongycastle.asn1.g();
        gVar.add(this.f46720a);
        gVar.add(this.f46721b);
        if (getL() != null) {
            gVar.add(this.f46722c);
        }
        return new d1(gVar);
    }

    public b(s sVar) {
        Enumeration objects = sVar.getObjects();
        this.f46720a = k.getInstance(objects.nextElement());
        this.f46721b = k.getInstance(objects.nextElement());
        if (objects.hasMoreElements()) {
            this.f46722c = (k) objects.nextElement();
        } else {
            this.f46722c = null;
        }
    }
}
