package io.ipfs.multibase;

import com.facebook.appevents.AppEventsConstants;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class Base36 {
    public static byte[] decode(String str) {
        byte[] byteArray = new BigInteger(str, 36).toByteArray();
        int iZeroPrefixLength = zeroPrefixLength(str);
        byte[] bArr = new byte[byteArray.length + iZeroPrefixLength];
        System.arraycopy(byteArray, 0, bArr, iZeroPrefixLength, byteArray.length);
        return bArr;
    }

    public static String encode(byte[] bArr) {
        String string = new BigInteger(1, bArr).toString(36);
        int iZeroPrefixLength = zeroPrefixLength(bArr);
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < iZeroPrefixLength; i10++) {
            sb2.append(AppEventsConstants.EVENT_PARAM_VALUE_NO);
        }
        sb2.append(string);
        return sb2.toString();
    }

    private static int zeroPrefixLength(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (bArr[i10] != 0) {
                return i10;
            }
        }
        return bArr.length;
    }

    private static int zeroPrefixLength(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (str.charAt(i10) != '0') {
                return i10;
            }
        }
        return str.length();
    }
}
