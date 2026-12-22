package com.google.crypto.tink.aead.internal;

import com.google.common.base.Ascii;
import com.google.crypto.tink.subtle.Bytes;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class Poly1305 {
    public static final int MAC_KEY_SIZE_IN_BYTES = 32;
    public static final int MAC_TAG_SIZE_IN_BYTES = 16;

    private Poly1305() {
    }

    public static byte[] computeMac(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        long jLoad26 = load26(bArr, 0, 0) & 67108863;
        int i10 = 3;
        int i11 = 2;
        long jLoad262 = load26(bArr, 3, 2) & 67108611;
        long jLoad263 = load26(bArr, 6, 4) & 67092735;
        long jLoad264 = load26(bArr, 9, 6) & 66076671;
        long jLoad265 = load26(bArr, 12, 8) & 1048575;
        long j10 = jLoad262 * 5;
        long j11 = jLoad263 * 5;
        long j12 = jLoad264 * 5;
        long j13 = jLoad265 * 5;
        byte[] bArr3 = new byte[17];
        long j14 = 0;
        int i12 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        long j18 = 0;
        while (i12 < bArr2.length) {
            copyBlockSize(bArr3, bArr2, i12);
            long jLoad266 = j18 + load26(bArr3, 0, 0);
            long jLoad267 = j14 + load26(bArr3, i10, i11);
            long jLoad268 = j15 + load26(bArr3, 6, 4);
            long jLoad269 = j16 + load26(bArr3, 9, 6);
            long j19 = jLoad262;
            long jLoad2610 = j17 + (load26(bArr3, 12, 8) | ((long) (bArr3[16] << Ascii.CAN)));
            long j20 = (jLoad266 * jLoad26) + (jLoad267 * j13) + (jLoad268 * j12) + (jLoad269 * j11) + (jLoad2610 * j10);
            long j21 = (jLoad266 * j19) + (jLoad267 * jLoad26) + (jLoad268 * j13) + (jLoad269 * j12) + (jLoad2610 * j11);
            long j22 = (jLoad266 * jLoad263) + (jLoad267 * j19) + (jLoad268 * jLoad26) + (jLoad269 * j13) + (jLoad2610 * j12);
            long j23 = (jLoad266 * jLoad264) + (jLoad267 * jLoad263) + (jLoad268 * j19) + (jLoad269 * jLoad26) + (jLoad2610 * j13);
            long j24 = (jLoad266 * jLoad265) + (jLoad267 * jLoad264) + (jLoad268 * jLoad263) + (jLoad269 * j19) + (jLoad2610 * jLoad26);
            long j25 = j21 + (j20 >> 26);
            long j26 = j22 + (j25 >> 26);
            j15 = j26 & 67108863;
            long j27 = j23 + (j26 >> 26);
            j16 = j27 & 67108863;
            long j28 = j24 + (j27 >> 26);
            j17 = j28 & 67108863;
            long j29 = (j20 & 67108863) + ((j28 >> 26) * 5);
            j18 = j29 & 67108863;
            j14 = (j25 & 67108863) + (j29 >> 26);
            i12 += 16;
            jLoad262 = j19;
            i10 = 3;
            i11 = 2;
        }
        long j30 = j15 + (j14 >> 26);
        long j31 = j30 & 67108863;
        long j32 = j16 + (j30 >> 26);
        long j33 = j32 & 67108863;
        long j34 = j17 + (j32 >> 26);
        long j35 = j34 & 67108863;
        long j36 = j18 + ((j34 >> 26) * 5);
        long j37 = j36 & 67108863;
        long j38 = (j14 & 67108863) + (j36 >> 26);
        long j39 = j37 + 5;
        long j40 = j39 & 67108863;
        long j41 = (j39 >> 26) + j38;
        long j42 = j31 + (j41 >> 26);
        long j43 = j33 + (j42 >> 26);
        long j44 = j43 & 67108863;
        long j45 = (j35 + (j43 >> 26)) - 67108864;
        long j46 = j45 >> 63;
        long j47 = j37 & j46;
        long j48 = j38 & j46;
        long j49 = j31 & j46;
        long j50 = j33 & j46;
        long j51 = j35 & j46;
        long j52 = ~j46;
        long j53 = (j41 & 67108863 & j52) | j48;
        long j54 = (j42 & 67108863 & j52) | j49;
        long j55 = (j44 & j52) | j50;
        long j56 = j51 | (j45 & j52);
        long j57 = (j47 | (j40 & j52) | (j53 << 26)) & 4294967295L;
        long j58 = ((j53 >> 6) | (j54 << 20)) & 4294967295L;
        long j59 = ((j54 >> 12) | (j55 << 14)) & 4294967295L;
        long j60 = ((j55 >> 18) | (j56 << 8)) & 4294967295L;
        long jLoad32 = j57 + load32(bArr, 16);
        long j61 = jLoad32 & 4294967295L;
        long jLoad322 = j58 + load32(bArr, 20) + (jLoad32 >> 32);
        long j62 = jLoad322 & 4294967295L;
        long jLoad323 = j59 + load32(bArr, 24) + (jLoad322 >> 32);
        long j63 = jLoad323 & 4294967295L;
        long jLoad324 = (j60 + load32(bArr, 28) + (jLoad323 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        toByteArray(bArr4, j61, 0);
        toByteArray(bArr4, j62, 4);
        toByteArray(bArr4, j63, 8);
        toByteArray(bArr4, jLoad324, 12);
        return bArr4;
    }

    private static void copyBlockSize(byte[] bArr, byte[] bArr2, int i10) {
        int iMin = Math.min(16, bArr2.length - i10);
        System.arraycopy(bArr2, i10, bArr, 0, iMin);
        bArr[iMin] = 1;
        if (iMin != 16) {
            Arrays.fill(bArr, iMin + 1, bArr.length, (byte) 0);
        }
    }

    private static long load26(byte[] bArr, int i10, int i11) {
        return (load32(bArr, i10) >> i11) & 67108863;
    }

    private static long load32(byte[] bArr, int i10) {
        return ((long) (((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16))) & 4294967295L;
    }

    private static void toByteArray(byte[] bArr, long j10, int i10) {
        int i11 = 0;
        while (i11 < 4) {
            bArr[i10 + i11] = (byte) (255 & j10);
            i11++;
            j10 >>= 8;
        }
    }

    public static void verifyMac(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (!Bytes.equal(computeMac(bArr, bArr2), bArr3)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }
}
