package org.spongycastle.asn1.x9;

import java.math.BigInteger;
import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.s;

/* JADX INFO: loaded from: classes7.dex */
public class m extends org.spongycastle.asn1.m implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.spongycastle.asn1.n f36744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f36745b;

    public m(BigInteger bigInteger) {
        this.f36744a = o.prime_field;
        this.f36745b = new org.spongycastle.asn1.k(bigInteger);
    }

    public static m getInstance(Object obj) {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj != null) {
            return new m(s.getInstance(obj));
        }
        return null;
    }

    public org.spongycastle.asn1.n getIdentifier() {
        return this.f36744a;
    }

    public r getParameters() {
        return this.f36745b;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        org.spongycastle.asn1.g gVar = new org.spongycastle.asn1.g();
        gVar.add(this.f36744a);
        gVar.add(this.f36745b);
        return new d1(gVar);
    }

    public m(int i10, int i11) {
        this(i10, i11, 0, 0);
    }

    public m(int i10, int i11, int i12, int i13) {
        this.f36744a = o.characteristic_two_field;
        org.spongycastle.asn1.g gVar = new org.spongycastle.asn1.g();
        gVar.add(new org.spongycastle.asn1.k(i10));
        if (i12 == 0) {
            if (i13 == 0) {
                gVar.add(o.tpBasis);
                gVar.add(new org.spongycastle.asn1.k(i11));
            } else {
                throw new IllegalArgumentException("inconsistent k values");
            }
        } else if (i12 > i11 && i13 > i12) {
            gVar.add(o.ppBasis);
            org.spongycastle.asn1.g gVar2 = new org.spongycastle.asn1.g();
            gVar2.add(new org.spongycastle.asn1.k(i11));
            gVar2.add(new org.spongycastle.asn1.k(i12));
            gVar2.add(new org.spongycastle.asn1.k(i13));
            gVar.add(new d1(gVar2));
        } else {
            throw new IllegalArgumentException("inconsistent k values");
        }
        this.f36745b = new d1(gVar);
    }

    public m(s sVar) {
        this.f36744a = org.spongycastle.asn1.n.getInstance(sVar.getObjectAt(0));
        this.f36745b = sVar.getObjectAt(1).toASN1Primitive();
    }
}
