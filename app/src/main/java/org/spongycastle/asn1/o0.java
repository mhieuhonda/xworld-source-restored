package org.spongycastle.asn1;

/* JADX INFO: loaded from: classes7.dex */
public class o0 extends r implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f36630a;

    public o0(byte[] bArr) {
        int length = bArr.length / 2;
        char[] cArr = new char[length];
        for (int i10 = 0; i10 != length; i10++) {
            int i11 = i10 * 2;
            cArr[i10] = (char) ((bArr[i11 + 1] & 255) | (bArr[i11] << 8));
        }
        this.f36630a = cArr;
    }

    public static o0 getInstance(Object obj) {
        if (obj == null || (obj instanceof o0)) {
            return (o0) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (o0) r.fromByteArray((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    @Override // org.spongycastle.asn1.r
    public boolean asn1Equals(r rVar) {
        if (rVar instanceof o0) {
            return org.spongycastle.util.a.areEqual(this.f36630a, ((o0) rVar).f36630a);
        }
        return false;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        return a2.a(this.f36630a.length * 2) + 1 + (this.f36630a.length * 2);
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) {
        qVar.write(30);
        qVar.h(this.f36630a.length * 2);
        int i10 = 0;
        while (true) {
            char[] cArr = this.f36630a;
            if (i10 == cArr.length) {
                return;
            }
            char c10 = cArr[i10];
            qVar.write((byte) (c10 >> '\b'));
            qVar.write((byte) c10);
            i10++;
        }
    }

    @Override // org.spongycastle.asn1.x
    public String getString() {
        return new String(this.f36630a);
    }

    @Override // org.spongycastle.asn1.r, org.spongycastle.asn1.m
    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.f36630a);
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        return false;
    }

    public String toString() {
        return getString();
    }

    public o0(char[] cArr) {
        this.f36630a = cArr;
    }

    public o0(String str) {
        this.f36630a = str.toCharArray();
    }

    public static o0 getInstance(y yVar, boolean z10) {
        r object = yVar.getObject();
        if (!z10 && !(object instanceof o0)) {
            return new o0(o.getInstance(object).getOctets());
        }
        return getInstance(object);
    }
}
