package org.bouncycastle.asn1.x9;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class l {
    public int getByteLength(org.bouncycastle.math.ec.e eVar) {
        return (eVar.getFieldSize() + 7) / 8;
    }

    public byte[] integerToBytes(BigInteger bigInteger, int i10) {
        byte[] byteArray = bigInteger.toByteArray();
        if (i10 < byteArray.length) {
            byte[] bArr = new byte[i10];
            System.arraycopy(byteArray, byteArray.length - i10, bArr, 0, i10);
            return bArr;
        }
        if (i10 <= byteArray.length) {
            return byteArray;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(byteArray, 0, bArr2, i10 - byteArray.length, byteArray.length);
        return bArr2;
    }

    public int getByteLength(org.bouncycastle.math.ec.f fVar) {
        return (fVar.getFieldSize() + 7) / 8;
    }
}
