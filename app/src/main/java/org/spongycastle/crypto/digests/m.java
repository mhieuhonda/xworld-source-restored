package org.spongycastle.crypto.digests;

import org.spongycastle.crypto.u;

/* JADX INFO: loaded from: classes7.dex */
public class m extends c implements u {
    public m() {
        this(128);
    }

    public static int p(int i10) {
        if (i10 == 128 || i10 == 256) {
            return i10;
        }
        throw new IllegalArgumentException("'bitLength' " + i10 + " not supported for SHAKE");
    }

    @Override // org.spongycastle.crypto.digests.c, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public int doFinal(byte[] bArr, int i10) {
        return doFinal(bArr, i10, getDigestSize());
    }

    @Override // org.spongycastle.crypto.u
    public int doOutput(byte[] bArr, int i10, int i11) {
        if (!this.squeezing) {
            absorbBits(15, 4);
        }
        squeeze(bArr, i10, ((long) i11) * 8);
        return i11;
    }

    @Override // org.spongycastle.crypto.digests.c, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public String getAlgorithmName() {
        return "SHAKE" + this.fixedOutputLength;
    }

    public m(int i10) {
        super(p(i10));
    }

    @Override // org.spongycastle.crypto.u
    public int doFinal(byte[] bArr, int i10, int i11) {
        int iDoOutput = doOutput(bArr, i10, i11);
        reset();
        return iDoOutput;
    }

    public m(m mVar) {
        super(mVar);
    }

    @Override // org.spongycastle.crypto.digests.c
    public int doFinal(byte[] bArr, int i10, byte b10, int i11) {
        return doFinal(bArr, i10, getDigestSize(), b10, i11);
    }

    public int doFinal(byte[] bArr, int i10, int i11, byte b10, int i12) {
        if (i12 >= 0 && i12 <= 7) {
            int i13 = (b10 & ((1 << i12) - 1)) | (15 << i12);
            int i14 = i12 + 4;
            if (i14 >= 8) {
                absorb(new byte[]{(byte) i13}, 0, 1);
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
        throw new IllegalArgumentException("'partialBits' must be in the range [0,7]");
    }
}
