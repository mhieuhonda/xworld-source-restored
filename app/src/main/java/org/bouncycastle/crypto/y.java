package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public interface y extends a0, x {
    @Override // org.bouncycastle.crypto.a0
    /* synthetic */ String getAlgorithmName();

    /* synthetic */ long getPosition();

    @Override // org.bouncycastle.crypto.a0
    /* synthetic */ void init(boolean z10, f fVar) throws IllegalArgumentException;

    @Override // org.bouncycastle.crypto.a0
    /* synthetic */ int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException;

    @Override // org.bouncycastle.crypto.a0
    /* synthetic */ void reset();

    @Override // org.bouncycastle.crypto.a0
    /* synthetic */ byte returnByte(byte b10);

    /* synthetic */ long seekTo(long j10);

    /* synthetic */ long skip(long j10);
}
