package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public interface d {
    String getAlgorithmName();

    int getBlockSize();

    void init(boolean z10, f fVar) throws IllegalArgumentException;

    int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException, DataLengthException;

    void reset();
}
