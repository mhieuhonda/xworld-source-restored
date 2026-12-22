package io.opencensus.trace;

import io.opencensus.internal.Utils;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
final class BigendianEncoding {
    private static final String ALPHABET = "0123456789abcdef";
    private static final int ASCII_CHARACTERS = 128;
    static final int BYTE_BASE16 = 2;
    static final int LONG_BASE16 = 16;
    static final int LONG_BYTES = 8;
    private static final char[] ENCODING = buildEncodingArray();
    private static final byte[] DECODING = buildDecodingArray();

    private BigendianEncoding() {
    }

    private static byte[] buildDecodingArray() {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i10 = 0; i10 < 16; i10++) {
            bArr[ALPHABET.charAt(i10)] = (byte) i10;
        }
        return bArr;
    }

    private static char[] buildEncodingArray() {
        char[] cArr = new char[512];
        for (int i10 = 0; i10 < 256; i10++) {
            cArr[i10] = ALPHABET.charAt(i10 >>> 4);
            cArr[i10 | 256] = ALPHABET.charAt(i10 & 15);
        }
        return cArr;
    }

    public static byte byteFromBase16String(CharSequence charSequence, int i10) {
        Utils.checkArgument(charSequence.length() >= i10 + 2, "chars too small");
        return decodeByte(charSequence.charAt(i10), charSequence.charAt(i10 + 1));
    }

    private static void byteToBase16(byte b10, char[] cArr, int i10) {
        int i11 = b10 & 255;
        char[] cArr2 = ENCODING;
        cArr[i10] = cArr2[i11];
        cArr[i10 + 1] = cArr2[i11 | 256];
    }

    public static void byteToBase16String(byte b10, char[] cArr, int i10) {
        byteToBase16(b10, cArr, i10);
    }

    private static byte decodeByte(char c10, char c11) {
        boolean z10 = false;
        Utils.checkArgument(c11 < 128 && DECODING[c11] != -1, "invalid character " + c11);
        if (c10 < 128 && DECODING[c10] != -1) {
            z10 = true;
        }
        Utils.checkArgument(z10, "invalid character " + c10);
        byte[] bArr = DECODING;
        return (byte) ((bArr[c10] << 4) | bArr[c11]);
    }

    public static long longFromBase16String(CharSequence charSequence, int i10) {
        Utils.checkArgument(charSequence.length() >= i10 + 16, "chars too small");
        return (((long) decodeByte(charSequence.charAt(i10 + 14), charSequence.charAt(i10 + 15))) & 255) | ((((long) decodeByte(charSequence.charAt(i10), charSequence.charAt(i10 + 1))) & 255) << 56) | ((((long) decodeByte(charSequence.charAt(i10 + 2), charSequence.charAt(i10 + 3))) & 255) << 48) | ((((long) decodeByte(charSequence.charAt(i10 + 4), charSequence.charAt(i10 + 5))) & 255) << 40) | ((((long) decodeByte(charSequence.charAt(i10 + 6), charSequence.charAt(i10 + 7))) & 255) << 32) | ((((long) decodeByte(charSequence.charAt(i10 + 8), charSequence.charAt(i10 + 9))) & 255) << 24) | ((((long) decodeByte(charSequence.charAt(i10 + 10), charSequence.charAt(i10 + 11))) & 255) << 16) | ((((long) decodeByte(charSequence.charAt(i10 + 12), charSequence.charAt(i10 + 13))) & 255) << 8);
    }

    public static long longFromByteArray(byte[] bArr, int i10) {
        Utils.checkArgument(bArr.length >= i10 + 8, "array too small");
        return (((long) bArr[i10 + 7]) & 255) | ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
    }

    public static void longToBase16String(long j10, char[] cArr, int i10) {
        byteToBase16((byte) ((j10 >> 56) & 255), cArr, i10);
        byteToBase16((byte) ((j10 >> 48) & 255), cArr, i10 + 2);
        byteToBase16((byte) ((j10 >> 40) & 255), cArr, i10 + 4);
        byteToBase16((byte) ((j10 >> 32) & 255), cArr, i10 + 6);
        byteToBase16((byte) ((j10 >> 24) & 255), cArr, i10 + 8);
        byteToBase16((byte) ((j10 >> 16) & 255), cArr, i10 + 10);
        byteToBase16((byte) ((j10 >> 8) & 255), cArr, i10 + 12);
        byteToBase16((byte) (j10 & 255), cArr, i10 + 14);
    }

    public static void longToByteArray(long j10, byte[] bArr, int i10) {
        Utils.checkArgument(bArr.length >= i10 + 8, "array too small");
        bArr[i10 + 7] = (byte) (j10 & 255);
        bArr[i10 + 6] = (byte) ((j10 >> 8) & 255);
        bArr[i10 + 5] = (byte) ((j10 >> 16) & 255);
        bArr[i10 + 4] = (byte) ((j10 >> 24) & 255);
        bArr[i10 + 3] = (byte) ((j10 >> 32) & 255);
        bArr[i10 + 2] = (byte) ((j10 >> 40) & 255);
        bArr[i10 + 1] = (byte) ((j10 >> 48) & 255);
        bArr[i10] = (byte) ((j10 >> 56) & 255);
    }
}
