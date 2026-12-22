package org.spongycastle.util;

/* JADX INFO: loaded from: classes7.dex */
public class e {
    public static boolean a(String str, int i10) {
        int i11;
        try {
            i11 = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        return i11 >= 0 && i11 <= i10;
    }

    public static boolean isValid(String str) {
        return isValidIPv4(str) || isValidIPv6(str);
    }

    public static boolean isValidIPv4(String str) {
        int iIndexOf;
        int i10;
        if (str.length() == 0) {
            return false;
        }
        String str2 = str + v8.a.JWT_DELIMITER;
        int i11 = 0;
        int i12 = 0;
        while (i11 < str2.length() && (iIndexOf = str2.indexOf(46, i11)) > i11) {
            if (i12 == 4) {
                return false;
            }
            try {
                i10 = Integer.parseInt(str2.substring(i11, iIndexOf));
            } catch (NumberFormatException unused) {
            }
            if (i10 < 0 || i10 > 255) {
                return false;
            }
            i11 = iIndexOf + 1;
            i12++;
        }
        return i12 == 4;
    }

    public static boolean isValidIPv4WithNetmask(String str) {
        int iIndexOf = str.indexOf("/");
        String strSubstring = str.substring(iIndexOf + 1);
        return iIndexOf > 0 && isValidIPv4(str.substring(0, iIndexOf)) && (isValidIPv4(strSubstring) || a(strSubstring, 32));
    }

    public static boolean isValidIPv6(String str) {
        int iIndexOf;
        int i10;
        if (str.length() == 0) {
            return false;
        }
        String str2 = str + ":";
        int i11 = 0;
        int i12 = 0;
        boolean z10 = false;
        while (i11 < str2.length() && (iIndexOf = str2.indexOf(58, i11)) >= i11) {
            if (i12 == 8) {
                return false;
            }
            if (i11 != iIndexOf) {
                String strSubstring = str2.substring(i11, iIndexOf);
                if (iIndexOf != str2.length() - 1 || strSubstring.indexOf(46) <= 0) {
                    try {
                        i10 = Integer.parseInt(str2.substring(i11, iIndexOf), 16);
                    } catch (NumberFormatException unused) {
                    }
                    if (i10 < 0 || i10 > 65535) {
                        return false;
                    }
                } else {
                    if (!isValidIPv4(strSubstring)) {
                        return false;
                    }
                    i12++;
                }
            } else {
                if (iIndexOf != 1 && iIndexOf != str2.length() - 1 && z10) {
                    return false;
                }
                z10 = true;
            }
            i11 = iIndexOf + 1;
            i12++;
        }
        return i12 == 8 || z10;
    }

    public static boolean isValidIPv6WithNetmask(String str) {
        int iIndexOf = str.indexOf("/");
        String strSubstring = str.substring(iIndexOf + 1);
        return iIndexOf > 0 && isValidIPv6(str.substring(0, iIndexOf)) && (isValidIPv6(strSubstring) || a(strSubstring, 128));
    }

    public static boolean isValidWithNetMask(String str) {
        return isValidIPv4WithNetmask(str) || isValidIPv6WithNetmask(str);
    }
}
