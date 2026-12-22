package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.CryptoServicePurpose;

/* JADX INFO: loaded from: classes7.dex */
public class j extends d {
    public j() {
        this(256, CryptoServicePurpose.ANY);
    }

    private static int g(int i10) {
        if (i10 == 224 || i10 == 256 || i10 == 384 || i10 == 512) {
            return i10;
        }
        throw new IllegalArgumentException("'bitLength' " + i10 + " not supported for SHA-3");
    }

    @Override // org.bouncycastle.crypto.digests.d, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public int doFinal(byte[] bArr, int i10) {
        absorbBits(2, 2);
        return super.doFinal(bArr, i10);
    }

    @Override // org.bouncycastle.crypto.digests.d, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public String getAlgorithmName() {
        return "SHA3-" + this.fixedOutputLength;
    }

    public j(int i10) {
        super(g(i10), CryptoServicePurpose.ANY);
    }

    @Override // org.bouncycastle.crypto.digests.d
    public int doFinal(byte[] bArr, int i10, byte b10, int i11) {
        if (i11 < 0 || i11 > 7) {
            throw new IllegalArgumentException("'partialBits' must be in the range [0,7]");
        }
        int i12 = (b10 & ((1 << i11) - 1)) | (2 << i11);
        int i13 = i11 + 2;
        if (i13 >= 8) {
            absorb((byte) i12);
            i13 = i11 - 6;
            i12 >>>= 8;
        }
        return super.doFinal(bArr, i10, (byte) i12, i13);
    }

    public j(int i10, CryptoServicePurpose cryptoServicePurpose) {
        super(g(i10), cryptoServicePurpose);
    }

    public j(CryptoServicePurpose cryptoServicePurpose) {
        this(256, cryptoServicePurpose);
    }

    public j(j jVar) {
        super(jVar);
    }
}
