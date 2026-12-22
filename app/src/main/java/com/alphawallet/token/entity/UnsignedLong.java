package com.alphawallet.token.entity;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public class UnsignedLong extends BigInteger {
    public UnsignedLong(byte[] bArr) {
        super(1, bArr);
    }

    public static UnsignedLong create(long j10) {
        byte[] bArr = new byte[4];
        for (int i10 = 0; i10 < 4; i10++) {
            bArr[i10] = (byte) getByteVal(j10, 3 - i10);
        }
        return new UnsignedLong(bArr);
    }

    public static byte[] createBytes(long j10) {
        byte[] bArr = new byte[4];
        for (int i10 = 0; i10 < 4; i10++) {
            bArr[i10] = (byte) getByteVal(j10, 3 - i10);
        }
        return bArr;
    }

    private static int getByteVal(long j10, int i10) {
        return (byte) ((j10 >> (i10 * 8)) & 255);
    }

    public static UnsignedLong create(BigInteger bigInteger) {
        byte[] bArr = new byte[4];
        for (int i10 = 0; i10 < 4; i10++) {
            bArr[i10] = bigInteger.divide(BigInteger.valueOf(1 << ((3 - i10) * 8))).byteValue();
        }
        return new UnsignedLong(bArr);
    }
}
