package jf;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {
    public static byte[] getAsciiBytes(String str) {
        a.notNull(str, "Input");
        return str.getBytes(org.apache.http.b.ASCII);
    }

    public static String getAsciiString(byte[] bArr, int i10, int i11) {
        a.notNull(bArr, "Input");
        return new String(bArr, i10, i11, org.apache.http.b.ASCII);
    }

    public static byte[] getBytes(String str, String str2) {
        a.notNull(str, "Input");
        a.notEmpty(str2, "Charset");
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes();
        }
    }

    public static String getString(byte[] bArr, int i10, int i11, String str) {
        a.notNull(bArr, "Input");
        a.notEmpty(str, "Charset");
        try {
            return new String(bArr, i10, i11, str);
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr, i10, i11);
        }
    }

    public static String getAsciiString(byte[] bArr) {
        a.notNull(bArr, "Input");
        return getAsciiString(bArr, 0, bArr.length);
    }

    public static String getString(byte[] bArr, String str) {
        a.notNull(bArr, "Input");
        return getString(bArr, 0, bArr.length, str);
    }
}
