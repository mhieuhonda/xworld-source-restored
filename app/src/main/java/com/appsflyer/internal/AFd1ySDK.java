package com.appsflyer.internal;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.AndroidCharacter;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.xiao.nicevideoplayer.NiceVideoPlayer;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class AFd1ySDK extends HashMap<String, Object> {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFInAppEventParameterName = 0;
    private static char[] AFInAppEventType = null;
    private static int afRDLog = 1;
    private static int[] valueOf;
    private final Map<String, Object> AFKeystoreWrapper;
    private final Context values;

    public static class AFa1ySDK {
        @NonNull
        public static byte[] AFInAppEventParameterName(@NonNull String str) throws Exception {
            return str.getBytes(Charset.defaultCharset());
        }

        public static byte[] valueOf(@NonNull byte[] bArr) throws Exception {
            for (int i10 = 0; i10 < bArr.length; i10++) {
                bArr[i10] = (byte) (bArr[i10] ^ ((i10 % 2) + 42));
            }
            return bArr;
        }
    }

    static {
        valueOf();
        View.resolveSizeAndState(0, 0, 0);
        ViewConfiguration.getPressedStateDuration();
        AFInAppEventParameterName = (afRDLog + 105) % 128;
    }

    public AFd1ySDK(Map<String, Object> map, Context context) {
        this.AFKeystoreWrapper = map;
        this.values = context;
        put(AFInAppEventParameterName(), AFKeystoreWrapper());
    }

    @NonNull
    private String AFInAppEventParameterName() {
        try {
            String string = Integer.toString(Build.VERSION.SDK_INT);
            Map<String, Object> map = this.AFKeystoreWrapper;
            Object[] objArr = new Object[1];
            a(new int[]{1258408642, 455460188, 730721339, 1200710558, 106317155, -1713756926}, View.resolveSizeAndState(0, 0, 0) + 12, objArr);
            String string2 = map.get(((String) objArr[0]).intern()).toString();
            Map<String, Object> map2 = this.AFKeystoreWrapper;
            Object[] objArr2 = new Object[1];
            b(true, "\u0001\u0000\u0001\u0001\u0000", new int[]{0, 5, 115, 0}, objArr2);
            String string3 = map2.get(((String) objArr2[0]).intern()).toString();
            if (string3 == null) {
                afRDLog = (AFInAppEventParameterName + 37) % 128;
                Object[] objArr3 = new Object[1];
                b(true, "\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001", new int[]{5, 8, 166, 0}, objArr3);
                string3 = ((String) objArr3[0]).intern();
            }
            StringBuilder sb2 = new StringBuilder(string2);
            sb2.reverse();
            StringBuilder sbValues = values(string, string3, sb2.toString());
            int length = sbValues.length();
            if (length > 4) {
                sbValues.delete(4, length);
            } else {
                while (length < 4) {
                    afRDLog = (AFInAppEventParameterName + 3) % 128;
                    length++;
                    sbValues.append('1');
                }
            }
            Object[] objArr4 = new Object[1];
            b(false, "\u0001\u0000\u0001", new int[]{13, 3, 0, 0}, objArr4);
            sbValues.insert(0, ((String) objArr4[0]).intern());
            return sbValues.toString();
        } catch (Exception e10) {
            Object[] objArr5 = new Object[1];
            a(new int[]{919062929, 1734523763, -1392514441, -1232774539, -1257889326, -594179851, -1261880939, -1193785641, 1844498688, 1025616096, 1027855685, 1080252931, 399918706, -1118003113, -1671476785, 180276463, -1938238532, 63097004, 966105240, -1715845053}, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 39, objArr5);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr5[0]).intern(), e10);
            StringBuilder sb3 = new StringBuilder();
            Object[] objArr6 = new Object[1];
            a(new int[]{1274332918, 1887870867, 1454215896, -1473281719, -757444271, -1566074976, 2012563420, -1229250817, -1393915972, -185973733, 1553626787, -407243288, -1591438319, 1650600762, -1638908355, 2033485450, -2104751352, 1075873339, -234054978, 1837869723, 1393095277, 158346325}, Color.blue(0) + 42, objArr6);
            sb3.append(((String) objArr6[0]).intern());
            sb3.append(e10);
            AFLogger.afRDLog(sb3.toString());
            Object[] objArr7 = new Object[1];
            a(new int[]{-323867843, -734241145, 1768471047, 59396490}, '7' - AndroidCharacter.getMirror('0'), objArr7);
            return ((String) objArr7[0]).intern();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String AFKeystoreWrapper() throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instruction units count: 1062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1ySDK.AFKeystoreWrapper():java.lang.String");
    }

    private static void a(int[] iArr, int i10, Object[] objArr) {
        AFi1qSDK aFi1qSDK = new AFi1qSDK();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = valueOf;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                $10 = ($11 + 87) % 128;
                iArr3[i11] = (int) (((long) iArr2[i11]) ^ 7099728339917992391L);
            }
            iArr2 = iArr3;
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = valueOf;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            for (int i12 = 0; i12 < length3; i12++) {
                iArr6[i12] = (int) (((long) iArr5[i12]) ^ 7099728339917992391L);
            }
            iArr5 = iArr6;
        }
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        aFi1qSDK.valueOf = 0;
        while (true) {
            int i13 = aFi1qSDK.valueOf;
            if (i13 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i10);
                return;
            }
            $10 = ($11 + 37) % 128;
            int i14 = iArr[i13];
            char c10 = (char) (i14 >> 16);
            cArr[0] = c10;
            char c11 = (char) i14;
            cArr[1] = c11;
            char c12 = (char) (iArr[i13 + 1] >> 16);
            cArr[2] = c12;
            char c13 = (char) iArr[i13 + 1];
            cArr[3] = c13;
            aFi1qSDK.AFInAppEventType = (c10 << 16) + c11;
            aFi1qSDK.AFInAppEventParameterName = (c12 << 16) + c13;
            AFi1qSDK.AFInAppEventType(iArr4);
            for (int i15 = 0; i15 < 16; i15++) {
                int i16 = aFi1qSDK.AFInAppEventType ^ iArr4[i15];
                aFi1qSDK.AFInAppEventType = i16;
                int iAFInAppEventType = AFi1qSDK.AFInAppEventType(i16) ^ aFi1qSDK.AFInAppEventParameterName;
                int i17 = aFi1qSDK.AFInAppEventType;
                aFi1qSDK.AFInAppEventType = iAFInAppEventType;
                aFi1qSDK.AFInAppEventParameterName = i17;
            }
            int i18 = aFi1qSDK.AFInAppEventType;
            int i19 = aFi1qSDK.AFInAppEventParameterName;
            aFi1qSDK.AFInAppEventType = i19;
            aFi1qSDK.AFInAppEventParameterName = i18;
            int i20 = i18 ^ iArr4[16];
            aFi1qSDK.AFInAppEventParameterName = i20;
            int i21 = i19 ^ iArr4[17];
            aFi1qSDK.AFInAppEventType = i21;
            cArr[0] = (char) (i21 >>> 16);
            cArr[1] = (char) i21;
            cArr[2] = (char) (i20 >>> 16);
            cArr[3] = (char) i20;
            AFi1qSDK.AFInAppEventType(iArr4);
            int i22 = aFi1qSDK.valueOf;
            cArr2[i22 * 2] = cArr[0];
            cArr2[(i22 * 2) + 1] = cArr[1];
            cArr2[(i22 * 2) + 2] = cArr[2];
            cArr2[(i22 * 2) + 3] = cArr[3];
            aFi1qSDK.valueOf = i22 + 2;
        }
    }

    private static void b(boolean z10, String str, int[] iArr, Object[] objArr) throws UnsupportedEncodingException {
        char[] cArr;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        AFi1nSDK aFi1nSDK = new AFi1nSDK();
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        char[] cArr2 = AFInAppEventType;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            $10 = ($11 + 13) % 128;
            int i14 = 0;
            while (i14 < length) {
                cArr3[i14] = (char) (((long) cArr2[i14]) ^ (-7232437536627453441L));
                i14++;
                $10 = ($11 + 45) % 128;
            }
            cArr2 = cArr3;
        }
        char[] cArr4 = new char[i11];
        System.arraycopy(cArr2, i10, cArr4, 0, i11);
        if (bArr != null) {
            char[] cArr5 = new char[i11];
            aFi1nSDK.values = 0;
            char c10 = 0;
            while (true) {
                int i15 = aFi1nSDK.values;
                if (i15 >= i11) {
                    break;
                }
                if (bArr[i15] == 1) {
                    cArr5[i15] = (char) (((cArr4[i15] * 2) + 1) - c10);
                } else {
                    cArr5[i15] = (char) ((cArr4[i15] * 2) - c10);
                }
                c10 = cArr5[i15];
                aFi1nSDK.values = i15 + 1;
            }
            cArr4 = cArr5;
        }
        if (i13 > 0) {
            $11 = ($10 + NiceVideoPlayer.TYPE_IJK) % 128;
            char[] cArr6 = new char[i11];
            System.arraycopy(cArr4, 0, cArr6, 0, i11);
            int i16 = i11 - i13;
            System.arraycopy(cArr6, 0, cArr4, i16, i13);
            System.arraycopy(cArr6, i13, cArr4, 0, i16);
        }
        if (z10) {
            int i17 = $10 + 29;
            $11 = i17 % 128;
            if (i17 % 2 == 0) {
                cArr = new char[i11];
                aFi1nSDK.values = 1;
            } else {
                cArr = new char[i11];
                aFi1nSDK.values = 0;
            }
            while (true) {
                int i18 = aFi1nSDK.values;
                if (i18 >= i11) {
                    break;
                }
                cArr[i18] = cArr4[(i11 - i18) - 1];
                aFi1nSDK.values = i18 + 1;
            }
            cArr4 = cArr;
        }
        if (i12 > 0) {
            aFi1nSDK.values = 0;
            while (true) {
                int i19 = aFi1nSDK.values;
                if (i19 >= i11) {
                    break;
                }
                int i20 = $10 + 95;
                $11 = i20 % 128;
                if (i20 % 2 == 0) {
                    cArr4[i19] = (char) (cArr4[i19] >>> iArr[5]);
                } else {
                    cArr4[i19] = (char) (cArr4[i19] - iArr[2]);
                    i19++;
                }
                aFi1nSDK.values = i19;
            }
        }
        objArr[0] = new String(cArr4);
    }

    public static void valueOf() {
        valueOf = new int[]{-1396557019, 1209580519, -1950002330, 251020874, 1630257813, 885508957, -375813676, -701806066, -1740652191, 1625424958, 1150946163, -1317508232, -170019140, 1764102789, 1504797415, 1465644986, 336263186, 1991948657};
        AFInAppEventType = new char[]{37268, 37155, 37157, 37155, 37154, 37258, 37136, 37138, 37136, 37135, 37129, 37122, 37131, 37322, 37271, 37274, 37325, 37267, 37269, 37293, 37289, 37274, 37271, 37262, 37268, 37289, 37279, 37260, 37261, 37266, 37272, 37286, 37200, 37201, 37200, 37202, 37199, 37246, 37117, 37117, 37115, 37115, 37115, 37140, 37164, 37162, 37164, 37140, 37136, 37161, 37139, 37138, 37165, 37166, 37162, 37315, 37296, 37356, 37299};
    }

    private static StringBuilder values(@NonNull String... strArr) throws Exception {
        ArrayList arrayList = new ArrayList();
        int length = strArr.length;
        for (int i10 = 0; i10 < 3; i10++) {
            AFInAppEventParameterName = (afRDLog + 59) % 128;
            arrayList.add(Integer.valueOf(strArr[i10].length()));
        }
        Collections.sort(arrayList);
        int iIntValue = ((Integer) arrayList.get(0)).intValue();
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < iIntValue; i11++) {
            Integer numValueOf = null;
            for (int i12 = 0; i12 < 3; i12++) {
                int iCharAt = strArr[i12].charAt(i11);
                if (numValueOf == null) {
                    int i13 = afRDLog + 61;
                    AFInAppEventParameterName = i13 % 128;
                    if (i13 % 2 != 0) {
                        int i14 = 57 / 0;
                    }
                } else {
                    iCharAt ^= numValueOf.intValue();
                }
                numValueOf = Integer.valueOf(iCharAt);
            }
            sb2.append(Integer.toHexString(numValueOf.intValue()));
        }
        AFInAppEventParameterName = (afRDLog + 97) % 128;
        return sb2;
    }
}
