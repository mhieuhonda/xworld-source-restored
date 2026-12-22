package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public interface u extends p, org.bouncycastle.crypto.digests.b, org.bouncycastle.util.l {
    @Override // org.bouncycastle.util.l
    /* synthetic */ org.bouncycastle.util.l copy();

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    /* synthetic */ int doFinal(byte[] bArr, int i10);

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    /* synthetic */ String getAlgorithmName();

    @Override // org.bouncycastle.crypto.p
    /* synthetic */ int getByteLength();

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    /* synthetic */ int getDigestSize();

    @Override // org.bouncycastle.crypto.digests.b
    /* synthetic */ byte[] getEncodedState();

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    /* synthetic */ void reset();

    @Override // org.bouncycastle.util.l
    /* synthetic */ void reset(org.bouncycastle.util.l lVar);

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    /* synthetic */ void update(byte b10);

    @Override // org.bouncycastle.crypto.p, org.bouncycastle.crypto.o
    /* synthetic */ void update(byte[] bArr, int i10, int i11);
}
