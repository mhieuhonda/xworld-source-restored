package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.CryptoServicePurpose;
import org.bouncycastle.crypto.c0;

/* JADX INFO: loaded from: classes7.dex */
public class m extends d implements c0 {
    public m() {
        this(128);
    }

    public static int g(int i10) {
        if (i10 == 128 || i10 == 256) {
            return i10;
        }
        throw new IllegalArgumentException("'bitStrength' " + i10 + " not supported for SHAKE");
    }

    @Override // org.bouncycastle.crypto.digests.d
    public org.bouncycastle.crypto.g cryptoServiceProperties() {
        return n.b(this, this.purpose);
    }

    @Override // org.bouncycastle.crypto.digests.d, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public int doFinal(byte[] bArr, int i10) {
        return doFinal(bArr, i10, getDigestSize());
    }

    @Override // org.bouncycastle.crypto.c0
    public int doOutput(byte[] bArr, int i10, int i11) {
        if (!this.squeezing) {
            absorbBits(15, 4);
        }
        squeeze(bArr, i10, ((long) i11) * 8);
        return i11;
    }

    @Override // org.bouncycastle.crypto.digests.d, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public String getAlgorithmName() {
        return "SHAKE" + this.fixedOutputLength;
    }

    @Override // org.bouncycastle.crypto.digests.d, org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    public int getDigestSize() {
        return this.fixedOutputLength / 4;
    }

    public m(int i10) {
        super(g(i10), CryptoServicePurpose.ANY);
    }

    @Override // org.bouncycastle.crypto.digests.d
    public int doFinal(byte[] bArr, int i10, byte b10, int i11) {
        return doFinal(bArr, i10, getDigestSize(), b10, i11);
    }

    public m(int i10, CryptoServicePurpose cryptoServicePurpose) {
        super(g(i10), cryptoServicePurpose);
    }

    @Override // org.bouncycastle.crypto.c0
    public int doFinal(byte[] bArr, int i10, int i11) {
        int iDoOutput = doOutput(bArr, i10, i11);
        reset();
        return iDoOutput;
    }

    public m(CryptoServicePurpose cryptoServicePurpose) {
        this(128, cryptoServicePurpose);
    }

    public int doFinal(byte[] bArr, int i10, int i11, byte b10, int i12) {
        if (i12 < 0 || i12 > 7) {
            throw new IllegalArgumentException("'partialBits' must be in the range [0,7]");
        }
        int i13 = (b10 & ((1 << i12) - 1)) | (15 << i12);
        int i14 = i12 + 4;
        if (i14 >= 8) {
            absorb((byte) i13);
            i14 = i12 - 4;
            i13 >>>= 8;
        }
        if (i14 > 0) {
            absorbBits(i13, i14);
        }
        squeeze(bArr, i10, ((long) i11) * 8);
        reset();
        return i11;
    }

    public m(m mVar) {
        super(mVar);
    }
}
