package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.crypto.c0;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.bouncycastle.crypto.o f36174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36175b;

    public e(org.bouncycastle.asn1.u uVar, int i10) {
        if (uVar == null) {
            throw new NullPointerException("digest == null");
        }
        this.f36174a = c.a(uVar);
        this.f36175b = i10;
    }

    public byte[] F(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = this.f36175b;
        if (length != i10) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == i10) {
            return a(0, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong in length");
    }

    public byte[] H(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = this.f36175b;
        if (length != i10) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == i10 * 2) {
            return a(1, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong in length");
    }

    public byte[] HMsg(byte[] bArr, byte[] bArr2) {
        if (bArr.length == this.f36175b * 3) {
            return a(2, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong key length");
    }

    public byte[] PRF(byte[] bArr, byte[] bArr2) {
        if (bArr.length != this.f36175b) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == 32) {
            return a(3, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong address length");
    }

    public final byte[] a(int i10, byte[] bArr, byte[] bArr2) {
        byte[] bytesBigEndian = y.toBytesBigEndian(i10, this.f36175b);
        this.f36174a.update(bytesBigEndian, 0, bytesBigEndian.length);
        this.f36174a.update(bArr, 0, bArr.length);
        this.f36174a.update(bArr2, 0, bArr2.length);
        int i11 = this.f36175b;
        byte[] bArr3 = new byte[i11];
        org.bouncycastle.crypto.o oVar = this.f36174a;
        if (oVar instanceof c0) {
            ((c0) oVar).doFinal(bArr3, 0, i11);
            return bArr3;
        }
        oVar.doFinal(bArr3, 0);
        return bArr3;
    }
}
