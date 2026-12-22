package io.ipfs.multibase.binary;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public class StringUtils {
    private static byte[] getBytes(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        return str.getBytes(charset);
    }

    public static byte[] getBytesUtf8(String str) {
        return getBytes(str, Charset.forName("UTF-8"));
    }

    private static String newString(byte[] bArr, Charset charset) {
        if (bArr == null) {
            return null;
        }
        return new String(bArr, charset);
    }

    public static String newStringUsAscii(byte[] bArr) {
        return newString(bArr, Charset.forName("US-ASCII"));
    }

    public static String newStringUtf8(byte[] bArr) {
        return newString(bArr, Charset.forName("UTF-8"));
    }
}
