package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public interface m extends l {
    @Override // org.spongycastle.crypto.l
    /* synthetic */ int doFinal(byte[] bArr, int i10);

    @Override // org.spongycastle.crypto.l
    /* synthetic */ String getAlgorithmName();

    int getByteLength();

    @Override // org.spongycastle.crypto.l
    /* synthetic */ int getDigestSize();

    @Override // org.spongycastle.crypto.l
    /* synthetic */ void reset();

    @Override // org.spongycastle.crypto.l
    /* synthetic */ void update(byte b10);

    @Override // org.spongycastle.crypto.l
    /* synthetic */ void update(byte[] bArr, int i10, int i11);
}
