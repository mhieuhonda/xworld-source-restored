package io.adjoe.protection.core;

import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class j {
    public static byte[] a(String str) {
        if (str == null || str.isEmpty()) {
            return new byte[0];
        }
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        int length = lowerCase.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = (byte) (Character.digit(lowerCase.charAt(i11 + 1), 16) | (Character.digit(lowerCase.charAt(i11), 16) << 4));
        }
        return bArr;
    }
}
