package pro.xworld.app.utils;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    public static final char[] ALPHABET;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char f41410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f41411b;

    static {
        char[] charArray = "123456789ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz".toCharArray();
        ALPHABET = charArray;
        int i10 = 0;
        f41410a = charArray[0];
        int[] iArr = new int[128];
        f41411b = iArr;
        Arrays.fill(iArr, -1);
        while (true) {
            char[] cArr = ALPHABET;
            if (i10 >= cArr.length) {
                return;
            }
            f41411b[cArr[i10]] = i10;
            i10++;
        }
    }

    public static byte[] a(byte[] bArr, int i10, int i11) {
        int i12 = i11 - i10;
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i10, bArr2, 0, i12);
        return bArr2;
    }

    public static byte b(byte[] bArr, int i10, int i11, int i12) {
        int i13 = 0;
        while (i10 < bArr.length) {
            int i14 = (i13 * i11) + (bArr[i10] & 255);
            bArr[i10] = (byte) (i14 / i12);
            i13 = i14 % i12;
            i10++;
        }
        return (byte) i13;
    }

    public static byte c(byte[] bArr, int i10) {
        int i11 = 0;
        while (i10 < bArr.length) {
            int i12 = (i11 * 58) + (bArr[i10] & 255);
            bArr[i10] = (byte) (i12 / 256);
            i11 = i12 % 256;
            i10++;
        }
        return (byte) i11;
    }

    public static byte d(byte[] bArr, int i10) {
        int i11 = 0;
        while (i10 < bArr.length) {
            int i12 = (i11 * 256) + (bArr[i10] & 255);
            bArr[i10] = (byte) (i12 / 58);
            i11 = i12 % 58;
            i10++;
        }
        return (byte) i11;
    }

    public static byte[] decode(String str) throws IllegalArgumentException {
        int i10 = 0;
        if (str.length() == 0) {
            return new byte[0];
        }
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            int i12 = (cCharAt < 0 || cCharAt >= 128) ? -1 : f41411b[cCharAt];
            if (i12 < 0) {
                throw new IllegalArgumentException("Illegal character " + cCharAt + " at " + i11);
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
            byte bC = c(bArr, i14);
            if (bArr[i14] == 0) {
                i14++;
            }
            i13--;
            bArr2[i13] = bC;
        }
        while (i13 < length2 && bArr2[i13] == 0) {
            i13++;
        }
        return a(bArr2, i13 - i10, length2);
    }

    public static BigInteger decodeToBigInteger(String str) throws IllegalArgumentException {
        return new BigInteger(1, decode(str));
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
            cArr[i12] = ALPHABET[b(bArrCopyOf, i11, 256, 58)];
            if (bArrCopyOf[i11] == 0) {
                i11++;
            }
        }
        while (i12 < length && cArr[i12] == f41410a) {
            i12++;
        }
        while (true) {
            i10--;
            if (i10 < 0) {
                return new String(cArr, i12, length - i12);
            }
            i12--;
            cArr[i12] = f41410a;
        }
    }

    public static String encode1(byte[] bArr) {
        if (bArr.length == 0) {
            return "";
        }
        byte[] bArrA = a(bArr, 0, bArr.length);
        int i10 = 0;
        while (i10 < bArrA.length && bArrA[i10] == 0) {
            i10++;
        }
        int length = bArrA.length * 2;
        byte[] bArr2 = new byte[length];
        int i11 = i10;
        int i12 = length;
        while (i11 < bArrA.length) {
            byte bD = d(bArrA, i11);
            if (bArrA[i11] == 0) {
                i11++;
            }
            i12--;
            bArr2[i12] = (byte) ALPHABET[bD];
        }
        while (i12 < length && bArr2[i12] == ALPHABET[0]) {
            i12++;
        }
        while (true) {
            i10--;
            if (i10 < 0) {
                return new String(a(bArr2, i12, length), StandardCharsets.US_ASCII);
            }
            i12--;
            bArr2[i12] = (byte) ALPHABET[0];
        }
    }
}
