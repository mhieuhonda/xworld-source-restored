package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public interface p extends o {
    @Override // org.bouncycastle.crypto.o
    /* synthetic */ int doFinal(byte[] bArr, int i10);

    @Override // org.bouncycastle.crypto.o
    /* synthetic */ String getAlgorithmName();

    int getByteLength();

    @Override // org.bouncycastle.crypto.o
    /* synthetic */ int getDigestSize();

    @Override // org.bouncycastle.crypto.o
    /* synthetic */ void reset();

    @Override // org.bouncycastle.crypto.o
    /* synthetic */ void update(byte b10);

    @Override // org.bouncycastle.crypto.o
    /* synthetic */ void update(byte[] bArr, int i10, int i11);
}
