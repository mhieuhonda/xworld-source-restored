package org.bouncycastle.util;

/* JADX INFO: loaded from: classes7.dex */
public class h {
    public static boolean a(String str, int i10, int i11, int i12, int i13, boolean z10, int i14, int i15) {
        int i16 = i11 - i10;
        if ((i16 > i13) || (i16 < 1)) {
            return false;
        }
        if (((i16 > 1) && (!z10)) && Character.digit(str.charAt(i10), i12) <= 0) {
            return false;
        }
        int i17 = 0;
        while (i10 < i11) {
            int i18 = i10 + 1;
            int iDigit = Character.digit(str.charAt(i10), i12);
            if (iDigit < 0) {
                return false;
            }
            i17 = (i17 * i12) + iDigit;
            i10 = i18;
        }
        return (i17 >= i14) & (i17 <= i15);
    }

    public static boolean b(String str) {
        return a(str, 0, str.length(), 10, 2, false, 0, 32);
    }

    public static boolean c(String str, int i10, int i11) {
        return a(str, i10, i11, 10, 3, true, 0, 255);
    }

    public static boolean d(String str) {
        return a(str, 0, str.length(), 10, 3, false, 1, 128);
    }

    public static boolean e(String str, int i10, int i11) {
        return a(str, i10, i11, 16, 4, true, 0, 65535);
    }

    public static boolean isValid(String str) {
        return isValidIPv4(str) || isValidIPv6(str);
    }

    public static boolean isValidIPv4(String str) {
        int length = str.length();
        if (length < 7 || length > 15) {
            return false;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < 3; i11++) {
            int iIndexOf = str.indexOf(46, i10);
            if (!c(str, i10, iIndexOf)) {
                return false;
            }
            i10 = iIndexOf + 1;
        }
        return c(str, i10, length);
    }

    public static boolean isValidIPv4WithNetmask(String str) {
        int iIndexOf = str.indexOf("/");
        if (iIndexOf < 1) {
            return false;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        return isValidIPv4(strSubstring) && (isValidIPv4(strSubstring2) || b(strSubstring2));
    }

    public static boolean isValidIPv6(String str) {
        int iIndexOf;
        if (str.length() == 0) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt != ':' && Character.digit(cCharAt, 16) < 0) {
            return false;
        }
        String str2 = str + ":";
        int i10 = 0;
        int i11 = 0;
        boolean z10 = false;
        while (i10 < str2.length() && (iIndexOf = str2.indexOf(58, i10)) >= i10) {
            if (i11 == 8) {
                return false;
            }
            if (i10 != iIndexOf) {
                String strSubstring = str2.substring(i10, iIndexOf);
                if (iIndexOf == str2.length() - 1 && strSubstring.indexOf(46) > 0) {
                    i11++;
                    if (i11 == 8 || !isValidIPv4(strSubstring)) {
                        return false;
                    }
                } else if (!e(str2, i10, iIndexOf)) {
                    return false;
                }
            } else {
                if (iIndexOf != 1 && iIndexOf != str2.length() - 1 && z10) {
                    return false;
                }
                z10 = true;
            }
            i10 = iIndexOf + 1;
            i11++;
        }
        return i11 == 8 || z10;
    }

    public static boolean isValidIPv6WithNetmask(String str) {
        int iIndexOf = str.indexOf("/");
        if (iIndexOf < 1) {
            return false;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        return isValidIPv6(strSubstring) && (isValidIPv6(strSubstring2) || d(strSubstring2));
    }

    public static boolean isValidWithNetMask(String str) {
        return isValidIPv4WithNetmask(str) || isValidIPv6WithNetmask(str);
    }
}
