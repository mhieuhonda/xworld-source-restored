package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public interface r {
    int doFinal(byte[] bArr, int i10) throws IllegalStateException, DataLengthException;

    String getAlgorithmName();

    int getMacSize();

    void init(f fVar) throws IllegalArgumentException;

    void reset();

    void update(byte b10) throws IllegalStateException;

    void update(byte[] bArr, int i10, int i11) throws IllegalStateException, DataLengthException;
}
