package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public interface r extends s, q {
    @Override // org.spongycastle.crypto.s
    /* synthetic */ String getAlgorithmName();

    /* synthetic */ long getPosition();

    @Override // org.spongycastle.crypto.s
    /* synthetic */ void init(boolean z10, h hVar) throws IllegalArgumentException;

    @Override // org.spongycastle.crypto.s
    /* synthetic */ int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException;

    @Override // org.spongycastle.crypto.s
    /* synthetic */ void reset();

    @Override // org.spongycastle.crypto.s
    /* synthetic */ byte returnByte(byte b10);

    /* synthetic */ long seekTo(long j10);

    /* synthetic */ long skip(long j10);
}
