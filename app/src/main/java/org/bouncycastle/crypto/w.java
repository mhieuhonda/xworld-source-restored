package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public interface w {
    byte[] generateSignature() throws DataLengthException, CryptoException;

    void init(boolean z10, f fVar);

    void reset();

    void update(byte b10);

    void update(byte[] bArr, int i10, int i11);

    boolean verifySignature(byte[] bArr);
}
