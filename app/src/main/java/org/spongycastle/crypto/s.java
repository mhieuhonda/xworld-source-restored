package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public interface s {
    String getAlgorithmName();

    void init(boolean z10, h hVar) throws IllegalArgumentException;

    int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException;

    void reset();

    byte returnByte(byte b10);
}
