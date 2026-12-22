package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public interface o {
    int doFinal(byte[] bArr, int i10) throws IllegalStateException, DataLengthException;

    String getAlgorithmName();

    int getMacSize();

    void init(h hVar) throws IllegalArgumentException;

    void reset();

    void update(byte b10) throws IllegalStateException;

    void update(byte[] bArr, int i10, int i11) throws IllegalStateException, DataLengthException;
}
