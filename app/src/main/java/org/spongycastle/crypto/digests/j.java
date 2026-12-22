package org.spongycastle.crypto.digests;

/* JADX INFO: loaded from: classes7.dex */
public class j extends c {
    public j() {
        this(256);
    }

    private static int p(int i10) {
        if (i10 == 224 || i10 == 256 || i10 == 384 || i10 == 512) {
            return i10;
        }
        throw new IllegalArgumentException("'bitLength' " + i10 + " not supported for SHA-3");
    }

    @Override // org.spongycastle.crypto.digests.c, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public int doFinal(byte[] bArr, int i10) {
        absorbBits(2, 2);
        return super.doFinal(bArr, i10);
    }

    @Override // org.spongycastle.crypto.digests.c, org.spongycastle.crypto.m, org.spongycastle.crypto.l
    public String getAlgorithmName() {
        return "SHA3-" + this.fixedOutputLength;
    }

    public j(int i10) {
        super(p(i10));
    }

    public j(j jVar) {
        super(jVar);
    }

    @Override // org.spongycastle.crypto.digests.c
    public int doFinal(byte[] bArr, int i10, byte b10, int i11) {
        if (i11 >= 0 && i11 <= 7) {
            int i12 = (b10 & ((1 << i11) - 1)) | (2 << i11);
            int i13 = i11 + 2;
            if (i13 >= 8) {
                absorb(new byte[]{(byte) i12}, 0, 1);
                i13 = i11 - 6;
                i12 >>>= 8;
            }
            return super.doFinal(bArr, i10, (byte) i12, i13);
        }
        throw new IllegalArgumentException("'partialBits' must be in the range [0,7]");
    }
}
