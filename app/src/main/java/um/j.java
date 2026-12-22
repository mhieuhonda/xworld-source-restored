package um;

import com.google.common.base.Ascii;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import org.web3j.exceptions.MessageDecodingException;
import org.web3j.exceptions.MessageEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f46820a = "0123456789abcdef".toCharArray();

    public static boolean a(String str) {
        try {
            Long.parseLong(str);
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static byte asByte(int i10, int i11) {
        return (byte) ((i10 << 4) | i11);
    }

    public static boolean b(String str) {
        return str != null && str.length() >= 3 && str.startsWith("0x");
    }

    public static char[] c(byte[] bArr, int i10, int i11, boolean z10) {
        char[] cArr = new char[i11 << 1];
        int i12 = 0;
        while (i10 < i11) {
            byte b10 = bArr[i10];
            char[] cArr2 = f46820a;
            cArr[i12] = cArr2[(b10 & 255) >>> 4];
            cArr[i12 + 1] = cArr2[b10 & Ascii.SI];
            i10++;
            i12 += 2;
        }
        return cArr;
    }

    public static String cleanHexPrefix(String str) {
        return containsHexPrefix(str) ? str.substring(2) : str;
    }

    public static boolean containsHexPrefix(String str) {
        return !k.isEmpty(str) && str.length() > 1 && str.charAt(0) == '0' && str.charAt(1) == 'x';
    }

    public static String d(BigInteger bigInteger, int i10, boolean z10) {
        String hexStringNoPrefix = toHexStringNoPrefix(bigInteger);
        int length = hexStringNoPrefix.length();
        if (length > i10) {
            throw new UnsupportedOperationException("Value " + hexStringNoPrefix + "is larger then length " + i10);
        }
        if (bigInteger.signum() < 0) {
            throw new UnsupportedOperationException("Value cannot be negative");
        }
        if (length < i10) {
            hexStringNoPrefix = k.zeros(i10 - length) + hexStringNoPrefix;
        }
        if (!z10) {
            return hexStringNoPrefix;
        }
        return "0x" + hexStringNoPrefix;
    }

    public static BigInteger decodeQuantity(String str) {
        if (a(str)) {
            return BigInteger.valueOf(Long.parseLong(str));
        }
        if (!b(str)) {
            throw new MessageDecodingException("Value must be in format 0x[1-9]+[0-9]* or 0x0");
        }
        try {
            return new BigInteger(str.substring(2), 16);
        } catch (NumberFormatException e10) {
            throw new MessageDecodingException("Negative ", e10);
        }
    }

    public static String encodeQuantity(BigInteger bigInteger) {
        if (bigInteger.signum() == -1) {
            throw new MessageEncodingException("Negative values are not supported");
        }
        return "0x" + bigInteger.toString(16);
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
        return bigDecimal.signum() == 0 || bigDecimal.scale() <= 0 || h7.a.a(bigDecimal).scale() <= 0;
    }

    public static String prependHexPrefix(String str) {
        if (containsHexPrefix(str)) {
            return str;
        }
        return "0x" + str;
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
        String str = new String(c(bArr, i10, i11, z10));
        if (!z10) {
            return str;
        }
        return "0x" + str;
    }

    public static String toHexStringNoPrefix(BigInteger bigInteger) {
        return bigInteger.toString(16);
    }

    public static String toHexStringNoPrefixZeroPadded(BigInteger bigInteger, int i10) {
        return d(bigInteger, i10, false);
    }

    public static String toHexStringWithPrefix(BigInteger bigInteger) {
        return "0x" + bigInteger.toString(16);
    }

    public static String toHexStringWithPrefixSafe(BigInteger bigInteger) {
        String hexStringNoPrefix = toHexStringNoPrefix(bigInteger);
        if (hexStringNoPrefix.length() < 2) {
            hexStringNoPrefix = k.zeros(1) + hexStringNoPrefix;
        }
        return "0x" + hexStringNoPrefix;
    }

    public static String toHexStringWithPrefixZeroPadded(BigInteger bigInteger, int i10) {
        return d(bigInteger, i10, true);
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
