package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public interface u extends m {
    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    /* synthetic */ int doFinal(byte[] bArr, int i10);

    int doFinal(byte[] bArr, int i10, int i11);

    int doOutput(byte[] bArr, int i10, int i11);

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    /* synthetic */ String getAlgorithmName();

    @Override // org.spongycastle.crypto.m
    /* synthetic */ int getByteLength();

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    /* synthetic */ int getDigestSize();

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    /* synthetic */ void reset();

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    /* synthetic */ void update(byte b10);

    @Override // org.spongycastle.crypto.m, org.spongycastle.crypto.l
    /* synthetic */ void update(byte[] bArr, int i10, int i11);
}
