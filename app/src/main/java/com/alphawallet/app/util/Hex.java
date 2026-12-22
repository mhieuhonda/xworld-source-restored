package com.alphawallet.app.util;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import um.j;

/* JADX INFO: loaded from: classes3.dex */
public class Hex {
    @NonNull
    public static String byteArrayToHexString(@NonNull byte[] bArr, int i10, int i11, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append("0x");
        }
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            sb2.append(String.format("%02x", Integer.valueOf(bArr[i12] & 255)));
        }
        return sb2.toString();
    }

    public static String cleanHexPrefix(String str) {
        return (str == null || !containsHexPrefix(str)) ? str : str.substring(2);
    }

    public static boolean containsHexPrefix(String str) {
        return str.length() > 1 && str.charAt(0) == '0' && str.charAt(1) == 'x';
    }

    @NonNull
    public static byte[] hexStringToByteArray(String str) {
        byte[] bArr;
        String strCleanHexPrefix = cleanHexPrefix(str);
        int i10 = 0;
        if (TextUtils.isEmpty(strCleanHexPrefix)) {
            return new byte[0];
        }
        int length = strCleanHexPrefix.length();
        if (length % 2 != 0) {
            bArr = new byte[(length / 2) + 1];
            bArr[0] = (byte) Character.digit(strCleanHexPrefix.charAt(0), 16);
            i10 = 1;
        } else {
            bArr = new byte[length / 2];
        }
        while (i10 < length) {
            int i11 = i10 + 1;
            bArr[i11 / 2] = (byte) ((Character.digit(strCleanHexPrefix.charAt(i10), 16) << 4) + Character.digit(strCleanHexPrefix.charAt(i11), 16));
            i10 += 2;
        }
        return bArr;
    }

    public static BigDecimal hexToBigDecimal(String str) {
        return new BigDecimal(hexToBigInteger(str));
    }

    public static BigInteger hexToBigInteger(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            boolean zContainsHexPrefix = containsHexPrefix(str);
            if (zContainsHexPrefix) {
                str = cleanHexPrefix(str);
            }
            return new BigInteger(str, zContainsHexPrefix ? 16 : 10);
        } catch (NullPointerException | NumberFormatException unused) {
            return null;
        }
    }

    public static String hexToDecimal(String str) {
        BigInteger bigIntegerHexToBigInteger = hexToBigInteger(str);
        if (bigIntegerHexToBigInteger == null) {
            return null;
        }
        return bigIntegerHexToBigInteger.toString(10);
    }

    public static int hexToInteger(String str, int i10) {
        Integer numHexToInteger = hexToInteger(str);
        return numHexToInteger == null ? i10 : numHexToInteger.intValue();
    }

    public static long hexToLong(String str, int i10) {
        Long lHexToLong = hexToLong(str);
        return lHexToLong == null ? i10 : lHexToLong.longValue();
    }

    public static String hexToUtf8(String str) {
        String strCleanHexPrefix = j.cleanHexPrefix(str);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(strCleanHexPrefix.length() / 2);
        int i10 = 0;
        while (i10 < strCleanHexPrefix.length()) {
            int i11 = i10 + 2;
            byteBufferAllocate.put((byte) Integer.parseInt(strCleanHexPrefix.substring(i10, i11), 16));
            i10 = i11;
        }
        byteBufferAllocate.rewind();
        return StandardCharsets.UTF_8.decode(byteBufferAllocate).toString();
    }

    @NonNull
    public static BigDecimal hexToBigDecimal(String str, BigDecimal bigDecimal) {
        return new BigDecimal(hexToBigInteger(str, bigDecimal.toBigInteger()));
    }

    public static Integer hexToInteger(String str) {
        try {
            return Integer.decode(str);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Long hexToLong(String str) {
        try {
            return Long.decode(str);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static String byteArrayToHexString(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        return byteArrayToHexString(bArr, 0, bArr.length, true);
    }

    @NonNull
    public static BigInteger hexToBigInteger(String str, BigInteger bigInteger) {
        BigInteger bigIntegerHexToBigInteger = hexToBigInteger(str);
        return bigIntegerHexToBigInteger == null ? bigInteger : bigIntegerHexToBigInteger;
    }
}
