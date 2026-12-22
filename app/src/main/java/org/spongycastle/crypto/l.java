package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public interface l {
    int doFinal(byte[] bArr, int i10);

    String getAlgorithmName();

    int getDigestSize();

    void reset();

    void update(byte b10);

    void update(byte[] bArr, int i10, int i11);
}
