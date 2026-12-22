package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public interface c0 extends p {
    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    /* synthetic */ int doFinal(byte[] bArr, int i10);

    int doFinal(byte[] bArr, int i10, int i11);

    int doOutput(byte[] bArr, int i10, int i11);

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    /* synthetic */ String getAlgorithmName();

    @Override // org.bouncycastle.crypto.p
    /* synthetic */ int getByteLength();

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    /* synthetic */ int getDigestSize();

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    /* synthetic */ void reset();

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    /* synthetic */ void update(byte b10);

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    /* synthetic */ void update(byte[] bArr, int i10, int i11);
}
