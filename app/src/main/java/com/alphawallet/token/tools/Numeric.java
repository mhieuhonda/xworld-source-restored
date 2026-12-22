package com.alphawallet.token.tools;

import com.facebook.appevents.AppEventsConstants;
import h7.a;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class Numeric {
    private static final String HEX_PREFIX = "0x";

    private Numeric() {
    }

    public static byte asByte(int i10, int i11) {
        return (byte) ((i10 << 4) | i11);
    }

    public static String cleanHexPrefix(String str) {
        return containsHexPrefix(str) ? str.substring(2) : str;
    }

    public static boolean containsHexPrefix(String str) {
        return str.length() > 1 && str.charAt(0) == '0' && str.charAt(1) == 'x';
    }

    public static byte[] hexStringToByteArray(String str) {
        byte[] bArr;
        String strCleanHexPrefix = cleanHexPrefix(str);
        int length = strCleanHexPrefix.length();
        int i10 = 0;
        if (length == 0) {
            return new byte[0];
        }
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

    public static boolean isIntegerValue(BigDecimal bigDecimal) {
        return bigDecimal.signum() == 0 || bigDecimal.scale() <= 0 || a.a(bigDecimal).scale() <= 0;
    }

    private static boolean isValidHexQuantity(String str) {
        if (str != null && str.length() >= 3) {
            return str.startsWith(HEX_PREFIX);
        }
        return false;
    }

    public static String prependHexPrefix(String str) {
        if (containsHexPrefix(str)) {
            return str;
        }
        return HEX_PREFIX + str;
    }

    public static BigInteger toBigInt(byte[] bArr, int i10, int i11) {
        return toBigInt(Arrays.copyOfRange(bArr, i10, i11 + i10));
    }

    public static BigInteger toBigIntNoPrefix(String str) {
        return new BigInteger(str, 16);
    }

    public static byte[] toBytesPadded(BigInteger bigInteger, int i10) {
        int i11;
        int length;
        byte[] bArr = new byte[i10];
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray[0] == 0) {
            i11 = 1;
            length = byteArray.length - 1;
        } else {
            i11 = 0;
            length = byteArray.length;
        }
        if (length <= i10) {
            System.arraycopy(byteArray, i11, bArr, i10 - length, length);
            return bArr;
        }
        throw new RuntimeException("Input is too large to put in byte array of size " + i10);
    }

    public static String toHexString(byte[] bArr, int i10, int i11, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append(HEX_PREFIX);
        }
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            sb2.append(String.format("%02x", Integer.valueOf(bArr[i12] & 255)));
        }
        return sb2.toString();
    }

    public static String toHexStringNoPrefix(BigInteger bigInteger) {
        return bigInteger.toString(16);
    }

    public static String toHexStringNoPrefixZeroPadded(BigInteger bigInteger, int i10) {
        return toHexStringZeroPadded(bigInteger, i10, false);
    }

    public static String toHexStringWithPrefix(BigInteger bigInteger) {
        return HEX_PREFIX + bigInteger.toString(16);
    }

    public static String toHexStringWithPrefixZeroPadded(BigInteger bigInteger, int i10) {
        return toHexStringZeroPadded(bigInteger, i10, true);
    }

    private static String toHexStringZeroPadded(BigInteger bigInteger, int i10, boolean z10) {
        String hexStringNoPrefix = toHexStringNoPrefix(bigInteger);
        int length = hexStringNoPrefix.length();
        if (length > i10) {
            throw new UnsupportedOperationException("Value " + hexStringNoPrefix + "is larger then length " + i10);
        }
        if (bigInteger.signum() < 0) {
            throw new UnsupportedOperationException("Value cannot be negative");
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10 - length; i11++) {
            sb2.append(AppEventsConstants.EVENT_PARAM_VALUE_NO);
        }
        if (length < i10) {
            hexStringNoPrefix = sb2.toString() + hexStringNoPrefix;
        }
        if (!z10) {
            return hexStringNoPrefix;
        }
        return HEX_PREFIX + hexStringNoPrefix;
    }

    public static BigInteger toBigInt(byte[] bArr) {
        return new BigInteger(1, bArr);
    }

    public static String toHexStringNoPrefix(byte[] bArr) {
        return toHexString(bArr, 0, bArr.length, false);
    }

    public static BigInteger toBigInt(String str) {
        return toBigIntNoPrefix(cleanHexPrefix(str));
    }

    public static String toHexString(byte[] bArr) {
        return toHexString(bArr, 0, bArr.length, true);
    }
}
