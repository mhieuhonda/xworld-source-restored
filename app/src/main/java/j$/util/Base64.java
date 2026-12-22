package j$.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class Base64 {
    public static Encoder getUrlEncoder() {
        return Encoder.f28990b;
    }

    public static class Encoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final char[] f28989a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', kotlinx.serialization.json.internal.b.UNICODE_ESC, 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '-', '_'};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Encoder f28990b = new Encoder();

        public String encodeToString(byte[] bArr) {
            int length = ((bArr.length + 2) / 3) * 4;
            byte[] bArrCopyOf = new byte[length];
            int length2 = bArr.length;
            int i10 = (length2 / 3) * 3;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                char[] cArr = f28989a;
                if (i11 >= i10) {
                    if (i11 < length2) {
                        int i13 = i11 + 1;
                        int i14 = bArr[i11] & 255;
                        int i15 = i12 + 1;
                        bArrCopyOf[i12] = (byte) cArr[i14 >> 2];
                        if (i13 == length2) {
                            bArrCopyOf[i15] = (byte) cArr[(i14 << 4) & 63];
                            int i16 = i12 + 3;
                            bArrCopyOf[i12 + 2] = 61;
                            i12 += 4;
                            bArrCopyOf[i16] = 61;
                        } else {
                            int i17 = bArr[i13] & 255;
                            bArrCopyOf[i15] = (byte) cArr[((i14 << 4) & 63) | (i17 >> 4)];
                            int i18 = i12 + 3;
                            bArrCopyOf[i12 + 2] = (byte) cArr[(i17 << 2) & 63];
                            i12 += 4;
                            bArrCopyOf[i18] = 61;
                        }
                    }
                    if (i12 != length) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, i12);
                    }
                    return new String(bArrCopyOf, 0, 0, bArrCopyOf.length);
                }
                int iMin = Math.min(i11 + i10, i10);
                int i19 = i11;
                int i20 = i12;
                while (i19 < iMin) {
                    int i21 = i19 + 2;
                    int i22 = ((bArr[i19 + 1] & 255) << 8) | ((bArr[i19] & 255) << 16);
                    i19 += 3;
                    int i23 = i22 | (bArr[i21] & 255);
                    bArrCopyOf[i20] = (byte) cArr[(i23 >>> 18) & 63];
                    bArrCopyOf[i20 + 1] = (byte) cArr[(i23 >>> 12) & 63];
                    int i24 = i20 + 3;
                    bArrCopyOf[i20 + 2] = (byte) cArr[(i23 >>> 6) & 63];
                    i20 += 4;
                    bArrCopyOf[i24] = (byte) cArr[i23 & 63];
                }
                int i25 = ((iMin - i11) / 3) * 4;
                i12 += i25;
                if (i25 == -1 && iMin < length2) {
                    throw null;
                }
                i11 = iMin;
            }
        }
    }
}
