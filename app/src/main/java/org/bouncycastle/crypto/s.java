package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public interface s extends d {
    @Override // org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    /* synthetic */ String getAlgorithmName();

    @Override // org.bouncycastle.crypto.d
    /* synthetic */ int getBlockSize();

    int getMultiBlockSize();

    @Override // org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    /* synthetic */ void init(boolean z10, f fVar) throws IllegalArgumentException;

    @Override // org.bouncycastle.crypto.d
    /* synthetic */ int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException, DataLengthException;

    int processBlocks(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IllegalStateException, DataLengthException;

    @Override // org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    /* synthetic */ void reset();
}
