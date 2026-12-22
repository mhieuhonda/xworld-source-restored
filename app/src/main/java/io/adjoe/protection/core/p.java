package io.adjoe.protection.core;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import fe.f1;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;
import org.msgpack.core.c;

/* JADX INFO: loaded from: classes6.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f27473a = Pattern.compile("^[0-9a-f]{64}$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f27474b = {-10, -72, c.a.ARRAY16, -70, 112, 87, -71, c.a.NEVER_USED, -86, -2, com.fasterxml.jackson.core.json.a.UTF8_BOM_3, -10, 4, 86, c.a.NEGFIXINT_PREFIX, -122, -98, 0, -71, -20, -100, -95, -30, 105, 79, 66, Ascii.DC2, -22, 118, -121, -10, 43, SignedBytes.MAX_POWER_OF_TWO, 107, c.a.BIN8, -83, -84, 38, 78, -76, -115, f1.REPLACEMENT_BYTE, -2, SignedBytes.MAX_POWER_OF_TWO, c.a.BIN32, Ascii.RS, 117, -2, -6, -116, c.a.EXT32, 48, 91, Ascii.ESC, 62, -22, -1, 50, -108, 5, -98, Ascii.DC4, 10, -85, c.a.ARRAY32, 46, -87, -124, 73, Ascii.EM, 55, -128, 85, Ascii.ESC, -109, -124, c.a.EXT32, 17, 33, 105, 95, 52, 55, 1, -22, -10, 109, -113, 127, -5, -116, 47, -86, 78, -1, -123, 108, 16, 70, 37, 111, -128, c.a.FLOAT32, 6, -84, 84, -105, 123, 97, 5, -95, 80, -7, c.a.INT32, -16, -26, 108, -14, -102, c.a.FLOAT32, Ascii.SYN, c.a.FIXEXT4, c.a.STR16, -72, -121, -87, 5, 78, 77, -21, -19, 51, 36, 109, -128, 103, 100, c.a.BIN8, -89, 59, -30, c.a.UINT8, 80, -107, 76, 42, 65, 2, 86, -109, -4, -107, 17, 8, Ascii.VT, 32, 82, 57, Ascii.GS, f1.REPLACEMENT_BYTE, -27, 97, -120, -68, -30, 121, 84, -117, c.a.NEGFIXINT_PREFIX, 96, Ascii.RS, -100, -9, -67, -79, c.a.EXT8, -115, 93, -66, -70, -127, 46, 83, 69, 126, c.a.NIL, -16, -91, 9, 7, -116, Ascii.DC4, -123, -109, c.a.INT32, -93, 92, -5, 105, -1, -100, com.fasterxml.jackson.core.json.a.UTF8_BOM_1, -98, 16, -107, -116, 16, -16, -16, 111, Ascii.SYN, 81, 46, 39, 76, c.a.BIN8, -116, -88, -66, Ascii.NAK, -28, -92, 87, Ascii.SI, 71, -20, -118, 96, 110, 100, 112, 75, 117, 108, -99, 87, -81, -91, 82, 87, -11, c.a.INT64, -121, Ascii.EM, 68, 16, c.a.INT8, c.a.UINT16, 54, -73, 99, 10, 95, c.a.FIXEXT16, -15};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static MessageDigest f27475c = null;

    public static String a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            throw new IllegalArgumentException("encoded and salt need to have equal byte length");
        }
        byte[] bArr3 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            int i11 = bArr[i10] ^ bArr2[i10];
            byte[] bArr4 = f27474b;
            bArr3[i10] = (byte) (i11 ^ bArr4[i10 % bArr4.length]);
        }
        return new String(bArr3, StandardCharsets.UTF_8);
    }

    public static byte[] a(String str) {
        if (f27475c == null) {
            try {
                f27475c = MessageDigest.getInstance(org.bouncycastle.pqc.crypto.xmss.n.SHA_256);
            } catch (NoSuchAlgorithmException e10) {
                e10.toString();
                return new byte[0];
            }
        }
        byte[] bArrDigest = f27475c.digest(str.getBytes(StandardCharsets.UTF_8));
        f27475c.reset();
        return bArrDigest;
    }
}
