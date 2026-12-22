package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public abstract class l implements s {
    @Override // org.bouncycastle.crypto.s, org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public abstract /* synthetic */ String getAlgorithmName();

    @Override // org.bouncycastle.crypto.s, org.bouncycastle.crypto.d
    public abstract /* synthetic */ int getBlockSize();

    @Override // org.bouncycastle.crypto.s
    public int getMultiBlockSize() {
        return getBlockSize();
    }

    @Override // org.bouncycastle.crypto.s, org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public abstract /* synthetic */ void init(boolean z10, f fVar) throws IllegalArgumentException;

    @Override // org.bouncycastle.crypto.s, org.bouncycastle.crypto.d
    public abstract /* synthetic */ int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException, DataLengthException;

    @Override // org.bouncycastle.crypto.s
    public int processBlocks(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IllegalStateException, DataLengthException {
        int multiBlockSize = getMultiBlockSize();
        int iProcessBlock = 0;
        for (int i13 = 0; i13 != i11; i13++) {
            iProcessBlock += processBlock(bArr, i10, bArr2, i12 + iProcessBlock);
            i10 += multiBlockSize;
        }
        return iProcessBlock;
    }

    @Override // org.bouncycastle.crypto.s, org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public abstract /* synthetic */ void reset();
}
