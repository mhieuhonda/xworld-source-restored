package org.bouncycastle.pqc.math.ntru;

import kotlin.u;

/* JADX INFO: loaded from: classes7.dex */
public class a extends b {
    public a(ni.e eVar) {
        super(eVar);
    }

    @Override // org.bouncycastle.pqc.math.ntru.b, org.bouncycastle.pqc.math.ntru.e
    public void sqFromBytes(byte[] bArr) {
        for (int i10 = 0; i10 < this.params.packDegree() / 2; i10++) {
            short[] sArr = this.coeffs;
            int i11 = i10 * 2;
            int i12 = i10 * 3;
            int i13 = bArr[i12] & 255;
            byte b10 = bArr[i12 + 1];
            sArr[i11] = (short) (i13 | ((((short) (b10 & 255)) & 15) << 8));
            sArr[i11 + 1] = (short) (((((short) (bArr[i12 + 2] & 255)) & 255) << 4) | ((b10 & 255) >>> 4));
        }
        this.coeffs[this.params.n() - 1] = 0;
    }

    @Override // org.bouncycastle.pqc.math.ntru.b, org.bouncycastle.pqc.math.ntru.e
    public byte[] sqToBytes(int i10) {
        byte[] bArr = new byte[i10];
        int iQ = this.params.q();
        for (int i11 = 0; i11 < this.params.packDegree() / 2; i11++) {
            int i12 = i11 * 3;
            int i13 = i11 * 2;
            bArr[i12] = (byte) (e.d(this.coeffs[i13] & u.MAX_VALUE, iQ) & 255);
            int iD = e.d(this.coeffs[i13] & u.MAX_VALUE, iQ) >>> 8;
            int i14 = i13 + 1;
            bArr[i12 + 1] = (byte) (iD | ((e.d(this.coeffs[i14] & u.MAX_VALUE, iQ) & 15) << 4));
            bArr[i12 + 2] = (byte) (e.d(this.coeffs[i14] & u.MAX_VALUE, iQ) >>> 4);
        }
        return bArr;
    }
}
