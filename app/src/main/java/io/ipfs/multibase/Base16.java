package io.ipfs.multibase;

import com.facebook.appevents.AppEventsConstants;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import o5.a;

/* JADX INFO: loaded from: classes6.dex */
public class Base16 {
    private static String[] HEX_DIGITS = {AppEventsConstants.EVENT_PARAM_VALUE_NO, "1", "2", a.GPS_MEASUREMENT_3D, "4", "5", "6", "7", "8", DbParams.GZIP_DATA_ENCRYPT, "a", "b", "c", "d", "e", "f"};
    private static String[] HEX = new String[256];

    static {
        for (int i10 = 0; i10 < 256; i10++) {
            String[] strArr = HEX;
            String[] strArr2 = HEX_DIGITS;
            strArr[i10] = strArr2[(i10 >> 4) & 15] + strArr2[i10 & 15];
        }
    }

    public static String byteToHex(byte b10) {
        return HEX[b10 & 255];
    }

    public static String bytesToHex(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            sb2.append(byteToHex(b10));
        }
        return sb2.toString();
    }

    public static byte[] decode(String str) {
        if (str.length() % 2 == 1) {
            throw new IllegalStateException("Must have an even number of hex digits to convert to bytes!");
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = (byte) Integer.parseInt(str.substring(i11, i11 + 2), 16);
        }
        return bArr;
    }

    public static String encode(byte[] bArr) {
        return bytesToHex(bArr);
    }
}
