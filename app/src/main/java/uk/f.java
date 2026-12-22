package uk;

import java.math.BigInteger;
import java.util.Enumeration;
import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.k;
import org.spongycastle.asn1.m;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.s;
import org.spongycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class f extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f46736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f46737b;

    public f(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f46736a = bigInteger;
        this.f46737b = bigInteger2;
    }

    public static f getInstance(y yVar, boolean z10) {
        return getInstance(s.getInstance(yVar, z10));
    }

    public BigInteger getModulus() {
        return this.f46736a;
    }

    public BigInteger getPublicExponent() {
        return this.f46737b;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        org.spongycastle.asn1.g gVar = new org.spongycastle.asn1.g();
        gVar.add(new k(getModulus()));
        gVar.add(new k(getPublicExponent()));
        return new d1(gVar);
    }

    public static f getInstance(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(s.getInstance(obj));
        }
        return null;
    }

    public f(s sVar) {
        if (sVar.size() == 2) {
            Enumeration objects = sVar.getObjects();
            this.f46736a = k.getInstance(objects.nextElement()).getPositiveValue();
            this.f46737b = k.getInstance(objects.nextElement()).getPositiveValue();
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + sVar.size());
        }
    }
}
