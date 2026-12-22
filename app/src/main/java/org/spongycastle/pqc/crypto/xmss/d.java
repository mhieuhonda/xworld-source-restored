package org.spongycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.spongycastle.crypto.l f37100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37101b;

    public d(org.spongycastle.crypto.l lVar, int i10) {
        if (lVar == null) {
            throw new NullPointerException("digest == null");
        }
        this.f37100a = lVar;
        this.f37101b = i10;
    }

    public byte[] F(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = this.f37101b;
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
        int i10 = this.f37101b;
        if (length != i10) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == i10 * 2) {
            return a(1, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong in length");
    }

    public byte[] HMsg(byte[] bArr, byte[] bArr2) {
        if (bArr.length == this.f37101b * 3) {
            return a(2, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong key length");
    }

    public byte[] PRF(byte[] bArr, byte[] bArr2) {
        if (bArr.length != this.f37101b) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == 32) {
            return a(3, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong address length");
    }

    public final byte[] a(int i10, byte[] bArr, byte[] bArr2) {
        byte[] bytesBigEndian = w.toBytesBigEndian(i10, this.f37101b);
        this.f37100a.update(bytesBigEndian, 0, bytesBigEndian.length);
        this.f37100a.update(bArr, 0, bArr.length);
        this.f37100a.update(bArr2, 0, bArr2.length);
        int i11 = this.f37101b;
        byte[] bArr3 = new byte[i11];
        org.spongycastle.crypto.l lVar = this.f37100a;
        if (lVar instanceof org.spongycastle.crypto.u) {
            ((org.spongycastle.crypto.u) lVar).doFinal(bArr3, 0, i11);
            return bArr3;
        }
        lVar.doFinal(bArr3, 0);
        return bArr3;
    }
}
