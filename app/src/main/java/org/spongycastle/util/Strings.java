package org.spongycastle.util;

import com.google.common.base.Ascii;
import fe.f1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Vector;
import org.apache.http.message.r;
import org.msgpack.core.c;

/* JADX INFO: loaded from: classes7.dex */
public final class Strings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f37221a;

    public static class StringListImpl extends ArrayList<String> implements m {
        private StringListImpl() {
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List, org.spongycastle.util.m
        public /* bridge */ /* synthetic */ String get(int i10) {
            return (String) super.get(i10);
        }

        @Override // org.spongycastle.util.m
        public String[] toStringArray() {
            int size = size();
            String[] strArr = new String[size];
            for (int i10 = 0; i10 != size; i10++) {
                strArr[i10] = get(i10);
            }
            return strArr;
        }

        public /* synthetic */ StringListImpl(a aVar) {
            this();
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public String set(int i10, String str) {
            return (String) super.set(i10, str);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(String str) {
            return super.add(str);
        }

        @Override // org.spongycastle.util.m
        public String[] toStringArray(int i10, int i11) {
            String[] strArr = new String[i11 - i10];
            for (int i12 = i10; i12 != size() && i12 != i11; i12++) {
                strArr[i12 - i10] = get(i12);
            }
            return strArr;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public void add(int i10, String str) {
            super.add(i10, str);
        }
    }

    public static class a implements PrivilegedAction {
        @Override // java.security.PrivilegedAction
        public String run() {
            return System.getProperty("line.separator");
        }
    }

    static {
        try {
            try {
                f37221a = (String) AccessController.doPrivileged(new a());
            } catch (Exception unused) {
                f37221a = String.format("%n", new Object[0]);
            }
        } catch (Exception unused2) {
            f37221a = he.f.LINE_SEPARATOR_UNIX;
        }
    }

    public static char[] asCharArray(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i10 = 0; i10 != length; i10++) {
            cArr[i10] = (char) (bArr[i10] & 255);
        }
        return cArr;
    }

    public static String fromByteArray(byte[] bArr) {
        return new String(asCharArray(bArr));
    }

    public static String fromUTF8ByteArray(byte[] bArr) {
        char c10;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i11 < bArr.length) {
            int i13 = i12 + 1;
            byte b10 = bArr[i11];
            if ((b10 & 240) == 240) {
                i12 += 2;
                i11 += 4;
            } else {
                i11 = (b10 & c.a.NEGFIXINT_PREFIX) == 224 ? i11 + 3 : (b10 & c.a.NIL) == 192 ? i11 + 2 : i11 + 1;
                i12 = i13;
            }
        }
        char[] cArr = new char[i12];
        int i14 = 0;
        while (i10 < bArr.length) {
            byte b11 = bArr[i10];
            if ((b11 & 240) == 240) {
                int i15 = (((((b11 & 3) << 18) | ((bArr[i10 + 1] & f1.REPLACEMENT_BYTE) << 12)) | ((bArr[i10 + 2] & f1.REPLACEMENT_BYTE) << 6)) | (bArr[i10 + 3] & f1.REPLACEMENT_BYTE)) - 65536;
                char c11 = (char) ((i15 >> 10) | com.fasterxml.jackson.core.base.a.SURR1_FIRST);
                c10 = (char) ((i15 & 1023) | 56320);
                cArr[i14] = c11;
                i10 += 4;
                i14++;
            } else if ((b11 & c.a.NEGFIXINT_PREFIX) == 224) {
                c10 = (char) (((b11 & Ascii.SI) << 12) | ((bArr[i10 + 1] & f1.REPLACEMENT_BYTE) << 6) | (bArr[i10 + 2] & f1.REPLACEMENT_BYTE));
                i10 += 3;
            } else if ((b11 & c.a.INT8) == 208 || (b11 & c.a.NIL) == 192) {
                int i16 = (b11 & Ascii.US) << 6;
                byte b12 = bArr[i10 + 1];
                c10 = (char) (i16 | (b12 & f1.REPLACEMENT_BYTE));
                i10 += 2;
            } else {
                c10 = (char) (b11 & 255);
                i10++;
            }
            cArr[i14] = c10;
            i14++;
        }
        return new String(cArr);
    }

    public static String lineSeparator() {
        return f37221a;
    }

    public static m newList() {
        return new StringListImpl(null);
    }

    public static String[] split(String str, char c10) {
        int i10;
        Vector vector = new Vector();
        boolean z10 = true;
        while (true) {
            if (!z10) {
                break;
            }
            int iIndexOf = str.indexOf(c10);
            if (iIndexOf > 0) {
                vector.addElement(str.substring(0, iIndexOf));
                str = str.substring(iIndexOf + 1);
            } else {
                vector.addElement(str);
                z10 = false;
            }
        }
        int size = vector.size();
        String[] strArr = new String[size];
        for (i10 = 0; i10 != size; i10++) {
            strArr[i10] = (String) vector.elementAt(i10);
        }
        return strArr;
    }

    public static byte[] toByteArray(char[] cArr) {
        int length = cArr.length;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 != length; i10++) {
            bArr[i10] = (byte) cArr[i10];
        }
        return bArr;
    }

    public static String toLowerCase(String str) {
        char[] charArray = str.toCharArray();
        boolean z10 = false;
        for (int i10 = 0; i10 != charArray.length; i10++) {
            char c10 = charArray[i10];
            if ('A' <= c10 && 'Z' >= c10) {
                charArray[i10] = (char) (c10 + r.SP);
                z10 = true;
            }
        }
        return z10 ? new String(charArray) : str;
    }

    public static byte[] toUTF8ByteArray(String str) {
        return toUTF8ByteArray(str.toCharArray());
    }

    public static String toUpperCase(String str) {
        char[] charArray = str.toCharArray();
        boolean z10 = false;
        for (int i10 = 0; i10 != charArray.length; i10++) {
            char c10 = charArray[i10];
            if ('a' <= c10 && 'z' >= c10) {
                charArray[i10] = (char) (c10 - ' ');
                z10 = true;
            }
        }
        return z10 ? new String(charArray) : str;
    }

    public static byte[] toUTF8ByteArray(char[] cArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            toUTF8ByteArray(cArr, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new IllegalStateException("cannot encode string to byte array!");
        }
    }

    public static byte[] toByteArray(String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 != length; i10++) {
            bArr[i10] = (byte) str.charAt(i10);
        }
        return bArr;
    }

    public static int toByteArray(String str, byte[] bArr, int i10) {
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            bArr[i10 + i11] = (byte) str.charAt(i11);
        }
        return length;
    }

    public static void toUTF8ByteArray(char[] cArr, OutputStream outputStream) throws IOException {
        int i10 = 0;
        while (i10 < cArr.length) {
            char c10 = cArr[i10];
            if (c10 < 128) {
                outputStream.write(c10);
            } else if (c10 < 2048) {
                outputStream.write((c10 >> 6) | 192);
                outputStream.write((c10 & '?') | 128);
            } else if (c10 >= 55296 && c10 <= 57343) {
                i10++;
                if (i10 < cArr.length) {
                    char c11 = cArr[i10];
                    if (c10 <= 56319) {
                        int i11 = (((c10 & 1023) << 10) | (c11 & 1023)) + 65536;
                        outputStream.write((i11 >> 18) | 240);
                        outputStream.write(((i11 >> 12) & 63) | 128);
                        outputStream.write(((i11 >> 6) & 63) | 128);
                        outputStream.write((i11 & 63) | 128);
                    } else {
                        throw new IllegalStateException("invalid UTF-16 codepoint");
                    }
                } else {
                    throw new IllegalStateException("invalid UTF-16 codepoint");
                }
            } else {
                outputStream.write((c10 >> '\f') | 224);
                outputStream.write(((c10 >> 6) & 63) | 128);
                outputStream.write((c10 & '?') | 128);
            }
            i10++;
        }
    }
}
