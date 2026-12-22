package io.ipfs.multibase;

import java.math.BigInteger;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class Base58 {
    public static final char[] ALPHABET;
    private static final char ENCODED_ZERO;
    private static final int[] INDEXES;

    static {
        char[] charArray = "123456789ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz".toCharArray();
        ALPHABET = charArray;
        int i10 = 0;
        ENCODED_ZERO = charArray[0];
        int[] iArr = new int[128];
        INDEXES = iArr;
        Arrays.fill(iArr, -1);
        while (true) {
            char[] cArr = ALPHABET;
            if (i10 >= cArr.length) {
                return;
            }
            INDEXES[cArr[i10]] = i10;
            i10++;
        }
    }

    public static byte[] decode(String str) {
        int i10 = 0;
        if (str.length() == 0) {
            return new byte[0];
        }
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            int i12 = cCharAt < 128 ? INDEXES[cCharAt] : -1;
            if (i12 < 0) {
                throw new IllegalStateException("InvalidCharacter in base 58");
            }
            bArr[i11] = (byte) i12;
        }
        while (i10 < length && bArr[i10] == 0) {
            i10++;
        }
        int length2 = str.length();
        byte[] bArr2 = new byte[length2];
        int i13 = length2;
        int i14 = i10;
        while (i14 < length) {
            i13--;
            bArr2[i13] = divmod(bArr, i14, 58, 256);
            if (bArr[i14] == 0) {
                i14++;
            }
        }
        while (i13 < length2 && bArr2[i13] == 0) {
            i13++;
        }
        return Arrays.copyOfRange(bArr2, i13 - i10, length2);
    }

    public static BigInteger decodeToBigInteger(String str) {
        return new BigInteger(1, decode(str));
    }

    private static byte divmod(byte[] bArr, int i10, int i11, int i12) {
        int i13 = 0;
        while (i10 < bArr.length) {
            int i14 = (i13 * i11) + (bArr[i10] & 255);
            bArr[i10] = (byte) (i14 / i12);
            i13 = i14 % i12;
            i10++;
        }
        return (byte) i13;
    }

    public static String encode(byte[] bArr) {
        if (bArr.length == 0) {
            return "";
        }
        int i10 = 0;
        while (i10 < bArr.length && bArr[i10] == 0) {
            i10++;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int length = bArrCopyOf.length * 2;
        char[] cArr = new char[length];
        int i11 = i10;
        int i12 = length;
        while (i11 < bArrCopyOf.length) {
            i12--;
            cArr[i12] = ALPHABET[divmod(bArrCopyOf, i11, 256, 58)];
            if (bArrCopyOf[i11] == 0) {
                i11++;
            }
        }
        while (i12 < length && cArr[i12] == ENCODED_ZERO) {
            i12++;
        }
        while (true) {
            i10--;
            if (i10 < 0) {
                return new String(cArr, i12, length - i12);
            }
            i12--;
            cArr[i12] = ENCODED_ZERO;
        }
    }
}
