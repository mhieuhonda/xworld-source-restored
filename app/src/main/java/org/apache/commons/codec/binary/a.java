package org.apache.commons.codec.binary;

import com.google.common.base.Ascii;
import fe.f1;
import j$.util.Objects;
import java.math.BigInteger;
import org.apache.commons.codec.CodecPolicy;
import org.apache.commons.codec.binary.b;

/* JADX INFO: loaded from: classes7.dex */
public class a extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final byte[] f34415k = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final byte[] f34416l = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final byte[] f34417m = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, f1.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, 16, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, -1, -1, -1, -1, f1.REPLACEMENT_BYTE, -1, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f34418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f34419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f34420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f34421i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f34422j;

    public a() {
        this(0);
    }

    public static byte[] decodeBase64(byte[] bArr) {
        return new a().decode(bArr);
    }

    public static BigInteger decodeInteger(byte[] bArr) {
        return new BigInteger(1, decodeBase64(bArr));
    }

    public static byte[] encodeBase64(byte[] bArr) {
        return encodeBase64(bArr, false);
    }

    public static byte[] encodeBase64Chunked(byte[] bArr) {
        return encodeBase64(bArr, true);
    }

    public static String encodeBase64String(byte[] bArr) {
        return d.newStringUsAscii(encodeBase64(bArr, false));
    }

    public static byte[] encodeBase64URLSafe(byte[] bArr) {
        return encodeBase64(bArr, false, true);
    }

    public static String encodeBase64URLSafeString(byte[] bArr) {
        return d.newStringUsAscii(encodeBase64(bArr, false, true));
    }

    public static byte[] encodeInteger(BigInteger bigInteger) {
        Objects.requireNonNull(bigInteger, "bigInteger");
        return encodeBase64(h(bigInteger), false);
    }

    public static byte[] h(BigInteger bigInteger) {
        int iBitLength = ((bigInteger.bitLength() + 7) >> 3) << 3;
        byte[] byteArray = bigInteger.toByteArray();
        int i10 = 1;
        if (bigInteger.bitLength() % 8 != 0 && (bigInteger.bitLength() / 8) + 1 == iBitLength / 8) {
            return byteArray;
        }
        int length = byteArray.length;
        if (bigInteger.bitLength() % 8 == 0) {
            length--;
        } else {
            i10 = 0;
        }
        int i11 = iBitLength / 8;
        int i12 = i11 - length;
        byte[] bArr = new byte[i11];
        System.arraycopy(byteArray, i10, bArr, i12, length);
        return bArr;
    }

    @Deprecated
    public static boolean isArrayByteBase64(byte[] bArr) {
        return isBase64(bArr);
    }

    public static boolean isBase64(byte b10) {
        if (b10 == 61) {
            return true;
        }
        if (b10 < 0) {
            return false;
        }
        byte[] bArr = f34417m;
        return b10 < bArr.length && bArr[b10] != -1;
    }

    @Override // org.apache.commons.codec.binary.b
    public void d(byte[] bArr, int i10, int i11, b.a aVar) {
        byte b10;
        if (aVar.f34433f) {
            return;
        }
        if (i11 < 0) {
            aVar.f34433f = true;
        }
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                break;
            }
            byte[] bArrEnsureBufferSize = ensureBufferSize(this.f34421i, aVar);
            int i13 = i10 + 1;
            byte b11 = bArr[i10];
            if (b11 == this.pad) {
                aVar.f34433f = true;
                break;
            }
            if (b11 >= 0) {
                byte[] bArr2 = f34417m;
                if (b11 < bArr2.length && (b10 = bArr2[b11]) >= 0) {
                    int i14 = (aVar.f34435h + 1) % 4;
                    aVar.f34435h = i14;
                    int i15 = (aVar.f34428a << 6) + b10;
                    aVar.f34428a = i15;
                    if (i14 == 0) {
                        int i16 = aVar.f34431d;
                        int i17 = i16 + 1;
                        aVar.f34431d = i17;
                        bArrEnsureBufferSize[i16] = (byte) ((i15 >> 16) & 255);
                        int i18 = i16 + 2;
                        aVar.f34431d = i18;
                        bArrEnsureBufferSize[i17] = (byte) ((i15 >> 8) & 255);
                        aVar.f34431d = i16 + 3;
                        bArrEnsureBufferSize[i18] = (byte) (i15 & 255);
                    }
                }
            }
            i12++;
            i10 = i13;
        }
        if (!aVar.f34433f || aVar.f34435h == 0) {
            return;
        }
        byte[] bArrEnsureBufferSize2 = ensureBufferSize(this.f34421i, aVar);
        int i19 = aVar.f34435h;
        if (i19 == 1) {
            j();
            return;
        }
        if (i19 == 2) {
            i(15, aVar);
            int i20 = aVar.f34428a >> 4;
            aVar.f34428a = i20;
            int i21 = aVar.f34431d;
            aVar.f34431d = i21 + 1;
            bArrEnsureBufferSize2[i21] = (byte) (i20 & 255);
            return;
        }
        if (i19 != 3) {
            throw new IllegalStateException("Impossible modulus " + aVar.f34435h);
        }
        i(3, aVar);
        int i22 = aVar.f34428a;
        int i23 = i22 >> 2;
        aVar.f34428a = i23;
        int i24 = aVar.f34431d;
        int i25 = i24 + 1;
        aVar.f34431d = i25;
        bArrEnsureBufferSize2[i24] = (byte) ((i22 >> 10) & 255);
        aVar.f34431d = i24 + 2;
        bArrEnsureBufferSize2[i25] = (byte) (i23 & 255);
    }

    @Override // org.apache.commons.codec.binary.b
    public void e(byte[] bArr, int i10, int i11, b.a aVar) {
        if (aVar.f34433f) {
            return;
        }
        if (i11 >= 0) {
            int i12 = 0;
            while (i12 < i11) {
                byte[] bArrEnsureBufferSize = ensureBufferSize(this.f34422j, aVar);
                int i13 = (aVar.f34435h + 1) % 3;
                aVar.f34435h = i13;
                int i14 = i10 + 1;
                int i15 = bArr[i10];
                if (i15 < 0) {
                    i15 += 256;
                }
                int i16 = (aVar.f34428a << 8) + i15;
                aVar.f34428a = i16;
                if (i13 == 0) {
                    int i17 = aVar.f34431d;
                    int i18 = i17 + 1;
                    aVar.f34431d = i18;
                    byte[] bArr2 = this.f34418f;
                    bArrEnsureBufferSize[i17] = bArr2[(i16 >> 18) & 63];
                    int i19 = i17 + 2;
                    aVar.f34431d = i19;
                    bArrEnsureBufferSize[i18] = bArr2[(i16 >> 12) & 63];
                    int i20 = i17 + 3;
                    aVar.f34431d = i20;
                    bArrEnsureBufferSize[i19] = bArr2[(i16 >> 6) & 63];
                    int i21 = i17 + 4;
                    aVar.f34431d = i21;
                    bArrEnsureBufferSize[i20] = bArr2[i16 & 63];
                    int i22 = aVar.f34434g + 4;
                    aVar.f34434g = i22;
                    int i23 = this.lineLength;
                    if (i23 > 0 && i23 <= i22) {
                        byte[] bArr3 = this.f34420h;
                        System.arraycopy(bArr3, 0, bArrEnsureBufferSize, i21, bArr3.length);
                        aVar.f34431d += this.f34420h.length;
                        aVar.f34434g = 0;
                    }
                }
                i12++;
                i10 = i14;
            }
            return;
        }
        aVar.f34433f = true;
        if (aVar.f34435h == 0 && this.lineLength == 0) {
            return;
        }
        byte[] bArrEnsureBufferSize2 = ensureBufferSize(this.f34422j, aVar);
        int i24 = aVar.f34431d;
        int i25 = aVar.f34435h;
        if (i25 != 0) {
            if (i25 == 1) {
                int i26 = i24 + 1;
                aVar.f34431d = i26;
                byte[] bArr4 = this.f34418f;
                int i27 = aVar.f34428a;
                bArrEnsureBufferSize2[i24] = bArr4[(i27 >> 2) & 63];
                int i28 = i24 + 2;
                aVar.f34431d = i28;
                bArrEnsureBufferSize2[i26] = bArr4[(i27 << 4) & 63];
                if (bArr4 == f34415k) {
                    int i29 = i24 + 3;
                    aVar.f34431d = i29;
                    byte b10 = this.pad;
                    bArrEnsureBufferSize2[i28] = b10;
                    aVar.f34431d = i24 + 4;
                    bArrEnsureBufferSize2[i29] = b10;
                }
            } else {
                if (i25 != 2) {
                    throw new IllegalStateException("Impossible modulus " + aVar.f34435h);
                }
                int i30 = i24 + 1;
                aVar.f34431d = i30;
                byte[] bArr5 = this.f34418f;
                int i31 = aVar.f34428a;
                bArrEnsureBufferSize2[i24] = bArr5[(i31 >> 10) & 63];
                int i32 = i24 + 2;
                aVar.f34431d = i32;
                bArrEnsureBufferSize2[i30] = bArr5[(i31 >> 4) & 63];
                int i33 = i24 + 3;
                aVar.f34431d = i33;
                bArrEnsureBufferSize2[i32] = bArr5[(i31 << 2) & 63];
                if (bArr5 == f34415k) {
                    aVar.f34431d = i24 + 4;
                    bArrEnsureBufferSize2[i33] = this.pad;
                }
            }
        }
        int i34 = aVar.f34434g;
        int i35 = aVar.f34431d;
        int i36 = i34 + (i35 - i24);
        aVar.f34434g = i36;
        if (this.lineLength <= 0 || i36 <= 0) {
            return;
        }
        byte[] bArr6 = this.f34420h;
        System.arraycopy(bArr6, 0, bArrEnsureBufferSize2, i35, bArr6.length);
        aVar.f34431d += this.f34420h.length;
    }

    public final void i(int i10, b.a aVar) {
        if (isStrictDecoding() && (i10 & aVar.f34428a) != 0) {
            throw new IllegalArgumentException("Strict decoding: Last encoded character (before the paddings if any) is a valid base 64 alphabet but not a possible encoding. Expected the discarded bits from the character to be zero.");
        }
    }

    @Override // org.apache.commons.codec.binary.b
    public boolean isInAlphabet(byte b10) {
        if (b10 < 0) {
            return false;
        }
        byte[] bArr = this.f34419g;
        return b10 < bArr.length && bArr[b10] != -1;
    }

    public boolean isUrlSafe() {
        return this.f34418f == f34416l;
    }

    public final void j() {
        if (isStrictDecoding()) {
            throw new IllegalArgumentException("Strict decoding: Last encoded character (before the paddings if any) is a valid base 64 alphabet but not a possible encoding. Decoding requires at least two trailing 6-bit characters to create bytes.");
        }
    }

    public a(boolean z10) {
        this(76, b.f34423e, z10);
    }

    public static byte[] decodeBase64(String str) {
        return new a().decode(str);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z10) {
        return encodeBase64(bArr, z10, false);
    }

    public static boolean isBase64(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (!isBase64(bArr[i10]) && !b.isWhiteSpace(bArr[i10])) {
                return false;
            }
        }
        return true;
    }

    public a(int i10) {
        this(i10, b.f34423e);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z10, boolean z11) {
        return encodeBase64(bArr, z10, z11, Integer.MAX_VALUE);
    }

    public a(int i10, byte[] bArr) {
        this(i10, bArr, false);
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z10, boolean z11, int i10) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        a aVar = z10 ? new a(z11) : new a(0, b.f34423e, z11);
        long encodedLength = aVar.getEncodedLength(bArr);
        if (encodedLength <= i10) {
            return aVar.encode(bArr);
        }
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + encodedLength + ") than the specified maximum size of " + i10);
    }

    public static boolean isBase64(String str) {
        return isBase64(d.getBytesUtf8(str));
    }

    public a(int i10, byte[] bArr, boolean z10) {
        this(i10, bArr, z10, b.DECODING_POLICY_DEFAULT);
    }

    public a(int i10, byte[] bArr, boolean z10, CodecPolicy codecPolicy) {
        super(3, 4, i10, bArr == null ? 0 : bArr.length, (byte) 61, codecPolicy);
        this.f34419g = f34417m;
        if (bArr != null) {
            if (containsAlphabetOrPad(bArr)) {
                throw new IllegalArgumentException("lineSeparator must not contain base64 characters: [" + d.newStringUtf8(bArr) + "]");
            }
            if (i10 > 0) {
                this.f34422j = bArr.length + 4;
                byte[] bArr2 = new byte[bArr.length];
                this.f34420h = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                this.f34422j = 4;
                this.f34420h = null;
            }
        } else {
            this.f34422j = 4;
            this.f34420h = null;
        }
        this.f34421i = this.f34422j - 1;
        this.f34418f = z10 ? f34416l : f34415k;
    }
}
