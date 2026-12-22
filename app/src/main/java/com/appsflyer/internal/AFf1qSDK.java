package com.appsflyer.internal;

import android.graphics.Color;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFf1qSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFInAppEventParameterName = 0;
    private static int AFInAppEventType = 0;
    private static byte[] AFKeystoreWrapper = null;
    private static int AFLogger = 1;
    private static int afRDLog;
    private static short[] valueOf;
    private static int values;

    static {
        valueOf();
        Color.alpha(0);
        TextUtils.getTrimmedLength("");
        Color.red(0);
        ViewConfiguration.getScrollBarFadeDuration();
        AudioTrack.getMinVolume();
        int i10 = afRDLog + 33;
        AFLogger = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    private static void a(short s10, int i10, int i11, int i12, byte b10, Object[] objArr) {
        int i13;
        AFi1kSDK aFi1kSDK = new AFi1kSDK();
        StringBuilder sb2 = new StringBuilder();
        int i14 = i11 + ((int) (((long) AFInAppEventParameterName) ^ 8975708531716400981L));
        int i15 = i14 == -1 ? 1 : 0;
        if (i15 != 0) {
            byte[] bArr = AFKeystoreWrapper;
            if (bArr != null) {
                int length = bArr.length;
                byte[] bArr2 = new byte[length];
                int i16 = 0;
                while (i16 < length) {
                    int i17 = $11;
                    $10 = (i17 + 99) % 128;
                    bArr2[i16] = (byte) (((long) bArr[i16]) ^ 8975708531716400981L);
                    i16++;
                    $10 = (i17 + 27) % 128;
                }
                bArr = bArr2;
            }
            if (bArr != null) {
                $11 = ($10 + 63) % 128;
                i14 = (byte) (((byte) (((long) AFKeystoreWrapper[i12 + ((int) (((long) AFInAppEventType) ^ 8975708531716400981L))]) ^ 8975708531716400981L)) + ((int) (((long) AFInAppEventParameterName) ^ 8975708531716400981L)));
            } else {
                i14 = (short) (((short) (((long) valueOf[i12 + ((int) (((long) AFInAppEventType) ^ 8975708531716400981L))]) ^ 8975708531716400981L)) + ((int) (((long) AFInAppEventParameterName) ^ 8975708531716400981L)));
            }
        }
        if (i14 > 0) {
            aFi1kSDK.AFKeystoreWrapper = ((i12 + i14) - 2) + ((int) (((long) AFInAppEventType) ^ 8975708531716400981L)) + i15;
            char c10 = (char) (i10 + ((int) (((long) values) ^ 8975708531716400981L)));
            aFi1kSDK.AFInAppEventType = c10;
            sb2.append(c10);
            aFi1kSDK.valueOf = aFi1kSDK.AFInAppEventType;
            byte[] bArr3 = AFKeystoreWrapper;
            if (bArr3 != null) {
                int length2 = bArr3.length;
                byte[] bArr4 = new byte[length2];
                $10 = ($11 + 7) % 128;
                for (int i18 = 0; i18 < length2; i18++) {
                    bArr4[i18] = (byte) (((long) bArr3[i18]) ^ 8975708531716400981L);
                }
                bArr3 = bArr4;
            }
            boolean z10 = bArr3 != null;
            aFi1kSDK.values = 1;
            while (aFi1kSDK.values < i14) {
                int i19 = $10;
                $11 = (i19 + 61) % 128;
                if (z10) {
                    int i20 = i19 + androidx.appcompat.app.f.FEATURE_SUPPORT_ACTION_BAR_OVERLAY;
                    $11 = i20 % 128;
                    if (i20 % 2 == 0) {
                        byte[] bArr5 = AFKeystoreWrapper;
                        aFi1kSDK.AFKeystoreWrapper = aFi1kSDK.AFKeystoreWrapper / 0;
                        i13 = aFi1kSDK.valueOf * (((byte) (((byte) (((long) bArr5[r8]) & 8975708531716400981L)) % s10)) ^ b10);
                    } else {
                        byte[] bArr6 = AFKeystoreWrapper;
                        aFi1kSDK.AFKeystoreWrapper = aFi1kSDK.AFKeystoreWrapper - 1;
                        i13 = aFi1kSDK.valueOf + (((byte) (((byte) (((long) bArr6[r8]) ^ 8975708531716400981L)) + s10)) ^ b10);
                    }
                    aFi1kSDK.AFInAppEventType = (char) i13;
                } else {
                    short[] sArr = valueOf;
                    aFi1kSDK.AFKeystoreWrapper = aFi1kSDK.AFKeystoreWrapper - 1;
                    aFi1kSDK.AFInAppEventType = (char) (aFi1kSDK.valueOf + (((short) (((short) (((long) sArr[r8]) ^ 8975708531716400981L)) + s10)) ^ b10));
                }
                sb2.append(aFi1kSDK.AFInAppEventType);
                aFi1kSDK.valueOf = aFi1kSDK.AFInAppEventType;
                aFi1kSDK.values++;
            }
        }
        objArr[0] = sb2.toString();
    }

    public static void valueOf() {
        AFInAppEventType = -1071689754;
        AFInAppEventParameterName = -1335482529;
        values = 1350628121;
        AFKeystoreWrapper = new byte[]{99, 126, -114, -114, -114, 114, -128, 123, 119, -114, -118, 113, 113, 117, -114, -116, 114, 112, 115, -117, -121, 125, -127, 126, -114, 115, -123, 122, 115, -114, -114, 113, 116, -115, 115, -116, -125, 97, 117, -115, -115, 117, -118, 118, -116, 112, -113, 117, 113, -113, 113, 115, -120, 115, -113, 119, -116, -114, 112, 114, 113, -115, 117, 113};
    }

    @NonNull
    private static AFg1bSDK values(@NonNull AFg1fSDK aFg1fSDK, String str, @NonNull String str2, @NonNull String str3) {
        if (str == null) {
            return new AFg1bSDK(aFg1fSDK.AFInAppEventType == AFg1iSDK.DEFAULT, AFh1zSDK.NA);
        }
        String string = "";
        Object[] objArr = new Object[1];
        a((short) ExpandableListView.getPackedPositionType(0L), 521743335 + (ViewConfiguration.getJumpTapTimeout() >> 16), (-12) - TextUtils.indexOf((CharSequence) "", '0', 0), (-1887004851) - ExpandableListView.getPackedPositionType(0L), (byte) (36 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), objArr);
        String strIntern = ((String) objArr[0]).intern();
        if (aFg1fSDK.AFInAppEventType == AFg1iSDK.CUSTOM) {
            string = new StringBuilder(str2).reverse().toString();
        } else {
            str3 = strIntern;
        }
        boolean zEquals = valueOf(new StringBuilder(str3).reverse().toString(), aFg1fSDK.valueOf, "android", "v1", string).equals(str);
        return new AFg1bSDK(zEquals, zEquals ? AFh1zSDK.SUCCESS : AFh1zSDK.FAILURE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.appsflyer.internal.AFg1bSDK AFInAppEventParameterName(@androidx.annotation.NonNull com.appsflyer.internal.AFg1fSDK r4, java.lang.String r5, @androidx.annotation.NonNull java.lang.String r6, @androidx.annotation.NonNull java.lang.String r7) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L24
            int r1 = com.appsflyer.internal.AFf1qSDK.afRDLog
            int r1 = r1 + 63
            int r2 = r1 % 128
            com.appsflyer.internal.AFf1qSDK.AFLogger = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L15
            r1 = 49
            int r1 = r1 / r0
            if (r6 == 0) goto L24
            goto L17
        L15:
            if (r6 == 0) goto L24
        L17:
            if (r7 == 0) goto L24
            int r2 = r2 + 87
            int r2 = r2 % 128
            com.appsflyer.internal.AFf1qSDK.afRDLog = r2
            com.appsflyer.internal.AFg1bSDK r4 = values(r4, r5, r6, r7)
            return r4
        L24:
            com.appsflyer.internal.AFg1bSDK r4 = new com.appsflyer.internal.AFg1bSDK
            com.appsflyer.internal.AFh1zSDK r5 = com.appsflyer.internal.AFh1zSDK.INTERNAL_ERROR
            r4.<init>(r0, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFf1qSDK.AFInAppEventParameterName(com.appsflyer.internal.AFg1fSDK, java.lang.String, java.lang.String, java.lang.String):com.appsflyer.internal.AFg1bSDK");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004b, code lost:
    
        if ((r8 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004d, code lost:
    
        r8 = 30 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0050, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0051, code lost:
    
        r7 = r7.substring(0, 12);
        com.appsflyer.internal.AFf1qSDK.afRDLog = (com.appsflyer.internal.AFf1qSDK.AFLogger + 7) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005d, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x002d, code lost:
    
        if (r7.length() < 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0040, code lost:
    
        if (r7.length() < 12) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0042, code lost:
    
        r8 = com.appsflyer.internal.AFf1qSDK.AFLogger + 7;
        com.appsflyer.internal.AFf1qSDK.afRDLog = r8 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String valueOf(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            int r0 = com.appsflyer.internal.AFf1qSDK.AFLogger
            int r0 = r0 + 33
            int r1 = r0 % 128
            com.appsflyer.internal.AFf1qSDK.afRDLog = r1
            r1 = 2
            int r0 = r0 % r1
            r2 = 0
            r3 = 12
            java.lang.String r4 = "\u2063"
            java.lang.String r5 = ""
            if (r0 == 0) goto L30
            java.lang.String[] r0 = new java.lang.String[r1]
            r6 = 1
            r0[r6] = r8
            r0[r6] = r9
            r8 = 5
            r0[r8] = r10
            r0[r1] = r11
            r0[r8] = r5
            java.lang.String r8 = android.text.TextUtils.join(r4, r0)
            java.lang.String r7 = com.appsflyer.internal.AFb1jSDK.valueOf(r8, r7)
            int r8 = r7.length()
            if (r8 >= r6) goto L51
            goto L42
        L30:
            java.lang.String[] r8 = new java.lang.String[]{r8, r9, r10, r11, r5}
            java.lang.String r8 = android.text.TextUtils.join(r4, r8)
            java.lang.String r7 = com.appsflyer.internal.AFb1jSDK.valueOf(r8, r7)
            int r8 = r7.length()
            if (r8 >= r3) goto L51
        L42:
            int r8 = com.appsflyer.internal.AFf1qSDK.AFLogger
            int r8 = r8 + 7
            int r9 = r8 % 128
            com.appsflyer.internal.AFf1qSDK.afRDLog = r9
            int r8 = r8 % r1
            if (r8 == 0) goto L50
            r8 = 30
            int r8 = r8 / r2
        L50:
            return r7
        L51:
            java.lang.String r7 = r7.substring(r2, r3)
            int r8 = com.appsflyer.internal.AFf1qSDK.AFLogger
            int r8 = r8 + 7
            int r8 = r8 % 128
            com.appsflyer.internal.AFf1qSDK.afRDLog = r8
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFf1qSDK.valueOf(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }
}
