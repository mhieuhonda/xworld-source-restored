package io.opencensus.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class StringUtils {
    private StringUtils() {
    }

    private static boolean isPrintableChar(char c10) {
        return c10 >= ' ' && c10 <= '~';
    }

    public static boolean isPrintableString(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (!isPrintableChar(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }
}
