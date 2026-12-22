package com.google.zxing.common;

import com.google.zxing.DecodeHintType;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class StringUtils {
    private static final boolean ASSUME_SHIFT_JIS;
    private static final Charset EUC_JP;
    public static final String GB2312 = "GB2312";
    public static final Charset GB2312_CHARSET;
    private static final Charset PLATFORM_DEFAULT_ENCODING;
    public static final String SHIFT_JIS = "SJIS";
    public static final Charset SHIFT_JIS_CHARSET;

    static {
        Charset charsetDefaultCharset = Charset.defaultCharset();
        PLATFORM_DEFAULT_ENCODING = charsetDefaultCharset;
        Charset charsetForName = Charset.forName(SHIFT_JIS);
        SHIFT_JIS_CHARSET = charsetForName;
        GB2312_CHARSET = Charset.forName(GB2312);
        Charset charsetForName2 = Charset.forName("EUC_JP");
        EUC_JP = charsetForName2;
        ASSUME_SHIFT_JIS = charsetForName.equals(charsetDefaultCharset) || charsetForName2.equals(charsetDefaultCharset);
    }

    private StringUtils() {
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00da A[PHI: r19
      0x00da: PHI (r19v6 boolean) = (r19v5 boolean), (r19v5 boolean), (r19v5 boolean), (r19v7 boolean), (r19v7 boolean), (r19v7 boolean) binds: [B:86:0x00e0, B:88:0x00e4, B:90:0x00e8, B:78:0x00ce, B:79:0x00d0, B:81:0x00d4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.nio.charset.Charset guessCharset(byte[] r21, java.util.Map<com.google.zxing.DecodeHintType, ?> r22) {
        /*
            Method dump skipped, instruction units count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.StringUtils.guessCharset(byte[], java.util.Map):java.nio.charset.Charset");
    }

    public static String guessEncoding(byte[] bArr, Map<DecodeHintType, ?> map) {
        Charset charsetGuessCharset = guessCharset(bArr, map);
        return charsetGuessCharset == SHIFT_JIS_CHARSET ? SHIFT_JIS : charsetGuessCharset == StandardCharsets.UTF_8 ? "UTF8" : charsetGuessCharset == StandardCharsets.ISO_8859_1 ? "ISO8859_1" : charsetGuessCharset.name();
    }
}
