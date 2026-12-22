package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    int getInputBlockSize();

    int getOutputBlockSize();

    void init(boolean z10, h hVar);

    byte[] processBlock(byte[] bArr, int i10, int i11) throws InvalidCipherTextException;
}
