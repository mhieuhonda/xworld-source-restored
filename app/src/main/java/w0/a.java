package w0;

import b0.m;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final /* synthetic */ boolean Sudint = true;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public static final byte[] f47232Suddo = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public static final byte[] f47233Sudif = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
    public static final byte[] Sudfor = {45, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};

    public static void Suddo(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13) {
        byte[] bArr3 = (i13 & 16) == 16 ? f47233Sudif : (i13 & 32) == 32 ? Sudfor : f47232Suddo;
        int i14 = (i11 > 1 ? (bArr[i10 + 1] << Ascii.CAN) >>> 16 : 0) | (i11 > 0 ? (bArr[i10] << Ascii.CAN) >>> 8 : 0) | (i11 > 2 ? (bArr[i10 + 2] << Ascii.CAN) >>> 24 : 0);
        if (i11 == 1) {
            bArr2[i12] = bArr3[i14 >>> 18];
            bArr2[i12 + 1] = bArr3[(i14 >>> 12) & 63];
            bArr2[i12 + 2] = 61;
            bArr2[i12 + 3] = 61;
            return;
        }
        if (i11 == 2) {
            bArr2[i12] = bArr3[i14 >>> 18];
            bArr2[i12 + 1] = bArr3[(i14 >>> 12) & 63];
            bArr2[i12 + 2] = bArr3[(i14 >>> 6) & 63];
            bArr2[i12 + 3] = 61;
            return;
        }
        if (i11 != 3) {
            return;
        }
        bArr2[i12] = bArr3[i14 >>> 18];
        bArr2[i12 + 1] = bArr3[(i14 >>> 12) & 63];
        bArr2[i12 + 2] = bArr3[(i14 >>> 6) & 63];
        bArr2[i12 + 3] = bArr3[i14 & 63];
    }

    public static String Suddo(byte[] bArr) {
        String strSuddo;
        try {
            strSuddo = Suddo(bArr, bArr.length);
        } catch (IOException e10) {
            if (!Sudint) {
                throw new AssertionError(e10.getMessage());
            }
            strSuddo = null;
        }
        if (Sudint || strSuddo != null) {
            return strSuddo;
        }
        throw new AssertionError();
    }

    public static String Suddo(byte[] bArr, int i10) {
        if (bArr == null) {
            throw new IllegalArgumentException("Cannot serialize a null array.");
        }
        if (i10 >= 0) {
            if (i10 <= bArr.length) {
                int i11 = ((i10 / 3) * 4) + (i10 % 3 <= 0 ? 0 : 4);
                byte[] bArr2 = new byte[i11];
                int i12 = i10 - 2;
                int i13 = 0;
                int i14 = 0;
                while (i13 < i12) {
                    Suddo(bArr, i13, 3, bArr2, i14, 0);
                    i13 += 3;
                    i14 += 4;
                }
                if (i13 < i10) {
                    Suddo(bArr, i13, i10 - i13, bArr2, i14, 0);
                    i14 += 4;
                }
                if (i14 <= i11 - 1) {
                    byte[] bArr3 = new byte[i14];
                    System.arraycopy(bArr2, 0, bArr3, 0, i14);
                    bArr2 = bArr3;
                }
                try {
                    return new String(bArr2, "US-ASCII");
                } catch (UnsupportedEncodingException unused) {
                    return new String(bArr2);
                }
            }
            throw new IllegalArgumentException(String.format("Cannot have offset of %d and length of %d with array of length %d", 0, Integer.valueOf(i10), Integer.valueOf(bArr.length)));
        }
        throw new IllegalArgumentException(m.Suddo(i10, "Cannot have length offset: "));
    }
}
