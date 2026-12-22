package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public abstract class z extends l implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f35311a;

    public z(d dVar) {
        this.f35311a = dVar;
    }

    public abstract byte calculateByte(byte b10);

    @Override // org.bouncycastle.crypto.l, org.bouncycastle.crypto.s, org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public abstract /* synthetic */ String getAlgorithmName();

    @Override // org.bouncycastle.crypto.l, org.bouncycastle.crypto.s, org.bouncycastle.crypto.d
    public abstract /* synthetic */ int getBlockSize();

    public d getUnderlyingCipher() {
        return this.f35311a;
    }

    @Override // org.bouncycastle.crypto.l, org.bouncycastle.crypto.s, org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public abstract /* synthetic */ void init(boolean z10, f fVar) throws IllegalArgumentException;

    @Override // org.bouncycastle.crypto.l, org.bouncycastle.crypto.s, org.bouncycastle.crypto.d
    public abstract /* synthetic */ int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException, DataLengthException;

    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
        int i13 = i10 + i11;
        if (i13 > bArr.length) {
            throw new DataLengthException("input buffer too small");
        }
        if (i12 + i11 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        while (i10 < i13) {
            bArr2[i12] = calculateByte(bArr[i10]);
            i12++;
            i10++;
        }
        return i11;
    }

    @Override // org.bouncycastle.crypto.l, org.bouncycastle.crypto.s, org.bouncycastle.crypto.d, org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public abstract /* synthetic */ void reset();

    @Override // org.bouncycastle.crypto.a0
    public final byte returnByte(byte b10) {
        return calculateByte(b10);
    }
}
