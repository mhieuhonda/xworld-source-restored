package dg;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.y;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends s, y {
    @Override // org.bouncycastle.crypto.s, org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    /* synthetic */ String getAlgorithmName();

    @Override // org.bouncycastle.crypto.s, org.bouncycastle.crypto.d
    /* synthetic */ int getBlockSize();

    @Override // org.bouncycastle.crypto.s
    /* synthetic */ int getMultiBlockSize();

    @Override // org.bouncycastle.crypto.y, org.bouncycastle.crypto.x
    /* synthetic */ long getPosition();

    org.bouncycastle.crypto.d getUnderlyingCipher();

    @Override // org.bouncycastle.crypto.s, org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    /* synthetic */ void init(boolean z10, f fVar) throws IllegalArgumentException;

    @Override // org.bouncycastle.crypto.s, org.bouncycastle.crypto.d
    /* synthetic */ int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException, DataLengthException;

    @Override // org.bouncycastle.crypto.s
    /* synthetic */ int processBlocks(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IllegalStateException, DataLengthException;

    @Override // org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    /* synthetic */ int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException;

    @Override // org.bouncycastle.crypto.s, org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    /* synthetic */ void reset();

    @Override // org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    /* synthetic */ byte returnByte(byte b10);

    @Override // org.bouncycastle.crypto.y, org.bouncycastle.crypto.x
    /* synthetic */ long seekTo(long j10);

    @Override // org.bouncycastle.crypto.y, org.bouncycastle.crypto.x
    /* synthetic */ long skip(long j10);
}
