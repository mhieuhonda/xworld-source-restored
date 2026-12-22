package org.spongycastle.asn1;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class k extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f36612a;

    public k(long j10) {
        this.f36612a = BigInteger.valueOf(j10).toByteArray();
    }

    public static boolean e(byte[] bArr) {
        if (bArr.length > 1) {
            byte b10 = bArr[0];
            if (b10 == 0 && (bArr[1] & 128) == 0) {
                return true;
            }
            if (b10 == -1 && (bArr[1] & 128) != 0) {
                return true;
            }
        }
        return false;
    }

    public static k getInstance(Object obj) {
        if (obj == null || (obj instanceof k)) {
            return (k) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (k) r.fromByteArray((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (rVar instanceof k) {
            return org.spongycastle.util.a.areEqual(this.f36612a, ((k) rVar).f36612a);
        }
        return false;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        return a2.a(this.f36612a.length) + 1 + this.f36612a.length;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) {
        qVar.f(2, this.f36612a);
    }

    public BigInteger getPositiveValue() {
        return new BigInteger(1, this.f36612a);
    }

    public BigInteger getValue() {
        return new BigInteger(this.f36612a);
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f36612a;
            if (i10 == bArr.length) {
                return i11;
            }
            i11 ^= (bArr[i10] & 255) << (i10 % 4);
            i10++;
        }
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return false;
    }

    public String toString() {
        return getValue().toString();
    }

    public k(BigInteger bigInteger) {
        this.f36612a = bigInteger.toByteArray();
    }

    public k(byte[] bArr) {
        this(bArr, true);
    }

    public k(byte[] bArr, boolean z10) {
        if (!org.spongycastle.util.j.isOverrideSet("org.spongycastle.asn1.allow_unsafe_integer") && e(bArr)) {
            throw new IllegalArgumentException("malformed integer");
        }
        this.f36612a = z10 ? org.spongycastle.util.a.clone(bArr) : bArr;
    }

    public static k getInstance(y yVar, boolean z10) {
        r object = yVar.getObject();
        if (!z10 && !(object instanceof k)) {
            return new k(o.getInstance(yVar.getObject()).getOctets());
        }
        return getInstance(object);
    }
}
