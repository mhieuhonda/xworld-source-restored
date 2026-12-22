package com.google.zxing.pdf417.encoder;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.ECIInput;
import com.google.zxing.common.MinimalECIInput;
import fe.f1;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class PDF417HighLevelEncoder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int BYTE_COMPACTION = 1;
    private static final int ECI_CHARSET = 927;
    private static final int ECI_GENERAL_PURPOSE = 926;
    private static final int ECI_USER_DEFINED = 925;
    private static final int LATCH_TO_BYTE = 924;
    private static final int LATCH_TO_BYTE_PADDED = 901;
    private static final int LATCH_TO_NUMERIC = 902;
    private static final int LATCH_TO_TEXT = 900;
    private static final byte[] MIXED;
    private static final int NUMERIC_COMPACTION = 2;
    private static final int SHIFT_TO_BYTE = 913;
    private static final int SUBMODE_ALPHA = 0;
    private static final int SUBMODE_LOWER = 1;
    private static final int SUBMODE_MIXED = 2;
    private static final int SUBMODE_PUNCTUATION = 3;
    private static final int TEXT_COMPACTION = 0;
    private static final byte[] TEXT_MIXED_RAW = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, Ascii.CR, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};
    private static final byte[] TEXT_PUNCTUATION_RAW = {59, 60, 62, SignedBytes.MAX_POWER_OF_TWO, 91, 92, 93, 95, 96, 126, 33, Ascii.CR, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, f1.REPLACEMENT_BYTE, 123, 125, 39, 0};
    private static final byte[] PUNCTUATION = new byte[128];
    private static final Charset DEFAULT_ENCODING = StandardCharsets.ISO_8859_1;

    /* JADX INFO: renamed from: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$zxing$pdf417$encoder$Compaction;

        static {
            int[] iArr = new int[Compaction.values().length];
            $SwitchMap$com$google$zxing$pdf417$encoder$Compaction = iArr;
            try {
                iArr[Compaction.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$zxing$pdf417$encoder$Compaction[Compaction.BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$zxing$pdf417$encoder$Compaction[Compaction.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static final class NoECIInput implements ECIInput {
        String input;

        public /* synthetic */ NoECIInput(String str, AnonymousClass1 anonymousClass1) {
            this(str);
        }

        @Override // com.google.zxing.common.ECIInput
        public char charAt(int i10) {
            return this.input.charAt(i10);
        }

        @Override // com.google.zxing.common.ECIInput
        public int getECIValue(int i10) {
            return -1;
        }

        @Override // com.google.zxing.common.ECIInput
        public boolean haveNCharacters(int i10, int i11) {
            return i10 + i11 <= this.input.length();
        }

        @Override // com.google.zxing.common.ECIInput
        public boolean isECI(int i10) {
            return false;
        }

        @Override // com.google.zxing.common.ECIInput
        public int length() {
            return this.input.length();
        }

        @Override // com.google.zxing.common.ECIInput
        public CharSequence subSequence(int i10, int i11) {
            return this.input.subSequence(i10, i11);
        }

        public String toString() {
            return this.input;
        }

        private NoECIInput(String str) {
            this.input = str;
        }
    }

    static {
        byte[] bArr = new byte[128];
        MIXED = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr2 = TEXT_MIXED_RAW;
            if (i11 >= bArr2.length) {
                break;
            }
            byte b10 = bArr2[i11];
            if (b10 > 0) {
                MIXED[b10] = (byte) i11;
            }
            i11++;
        }
        Arrays.fill(PUNCTUATION, (byte) -1);
        while (true) {
            byte[] bArr3 = TEXT_PUNCTUATION_RAW;
            if (i10 >= bArr3.length) {
                return;
            }
            byte b11 = bArr3[i10];
            if (b11 > 0) {
                PUNCTUATION[b11] = (byte) i10;
            }
            i10++;
        }
    }

    private PDF417HighLevelEncoder() {
    }

    private static int determineConsecutiveBinaryCount(ECIInput eCIInput, int i10, Charset charset) throws WriterException {
        CharsetEncoder charsetEncoderNewEncoder = charset == null ? null : charset.newEncoder();
        int length = eCIInput.length();
        int i11 = i10;
        while (i11 < length) {
            int i12 = 0;
            int i13 = i11;
            while (i12 < 13 && !eCIInput.isECI(i13) && isDigit(eCIInput.charAt(i13)) && (i13 = i11 + (i12 = i12 + 1)) < length) {
            }
            if (i12 >= 13) {
                return i11 - i10;
            }
            if (charsetEncoderNewEncoder != null && !charsetEncoderNewEncoder.canEncode(eCIInput.charAt(i11))) {
                char cCharAt = eCIInput.charAt(i11);
                throw new WriterException("Non-encodable character detected: " + cCharAt + " (Unicode: " + ((int) cCharAt) + ')');
            }
            i11++;
        }
        return i11 - i10;
    }

    private static int determineConsecutiveDigitCount(ECIInput eCIInput, int i10) {
        int length = eCIInput.length();
        int i11 = 0;
        if (i10 < length) {
            while (i10 < length && !eCIInput.isECI(i10) && isDigit(eCIInput.charAt(i10))) {
                i11++;
                i10++;
            }
        }
        return i11;
    }

    private static int determineConsecutiveTextCount(ECIInput eCIInput, int i10) {
        int length = eCIInput.length();
        int i11 = i10;
        while (i11 < length) {
            int i12 = 0;
            while (i12 < 13 && i11 < length && !eCIInput.isECI(i11) && isDigit(eCIInput.charAt(i11))) {
                i12++;
                i11++;
            }
            if (i12 >= 13) {
                return (i11 - i10) - i12;
            }
            if (i12 <= 0) {
                if (eCIInput.isECI(i11) || !isText(eCIInput.charAt(i11))) {
                    break;
                }
                i11++;
            }
        }
        return i11 - i10;
    }

    private static void encodeBinary(byte[] bArr, int i10, int i11, int i12, StringBuilder sb2) {
        int i13;
        if (i11 == 1 && i12 == 0) {
            sb2.append((char) 913);
        } else if (i11 % 6 == 0) {
            sb2.append((char) 924);
        } else {
            sb2.append((char) 901);
        }
        if (i11 >= 6) {
            char[] cArr = new char[5];
            i13 = i10;
            while ((i10 + i11) - i13 >= 6) {
                long j10 = 0;
                for (int i14 = 0; i14 < 6; i14++) {
                    j10 = (j10 << 8) + ((long) (bArr[i13 + i14] & 255));
                }
                for (int i15 = 0; i15 < 5; i15++) {
                    cArr[i15] = (char) (j10 % 900);
                    j10 /= 900;
                }
                for (int i16 = 4; i16 >= 0; i16--) {
                    sb2.append(cArr[i16]);
                }
                i13 += 6;
            }
        } else {
            i13 = i10;
        }
        while (i13 < i10 + i11) {
            sb2.append((char) (bArr[i13] & 255));
            i13++;
        }
    }

    public static String encodeHighLevel(String str, Compaction compaction, Charset charset, boolean z10) throws WriterException {
        ECIInput noECIInput;
        CharacterSetECI characterSetECI;
        if (charset == null && !z10) {
            for (int i10 = 0; i10 < str.length(); i10++) {
                if (str.charAt(i10) > 255) {
                    throw new WriterException("Non-encodable character detected: " + str.charAt(i10) + " (Unicode: " + ((int) str.charAt(i10)) + "). Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET.");
                }
            }
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        AnonymousClass1 anonymousClass1 = null;
        if (z10) {
            noECIInput = new MinimalECIInput(str, charset, -1);
        } else {
            noECIInput = new NoECIInput(str, anonymousClass1);
            if (charset == null) {
                charset = DEFAULT_ENCODING;
            } else if (!DEFAULT_ENCODING.equals(charset) && (characterSetECI = CharacterSetECI.getCharacterSetECI(charset)) != null) {
                encodingECI(characterSetECI.getValue(), sb2);
            }
        }
        int length = noECIInput.length();
        int i11 = AnonymousClass1.$SwitchMap$com$google$zxing$pdf417$encoder$Compaction[compaction.ordinal()];
        if (i11 == 1) {
            encodeText(noECIInput, 0, length, sb2, 0);
        } else if (i11 != 2) {
            if (i11 != 3) {
                int i12 = 0;
                int iEncodeText = 0;
                int i13 = 0;
                while (i12 < length) {
                    while (i12 < length && noECIInput.isECI(i12)) {
                        encodingECI(noECIInput.getECIValue(i12), sb2);
                        i12++;
                    }
                    if (i12 >= length) {
                        break;
                    }
                    int iDetermineConsecutiveDigitCount = determineConsecutiveDigitCount(noECIInput, i12);
                    if (iDetermineConsecutiveDigitCount >= 13) {
                        sb2.append((char) 902);
                        encodeNumeric(noECIInput, i12, iDetermineConsecutiveDigitCount, sb2);
                        i12 += iDetermineConsecutiveDigitCount;
                        iEncodeText = 0;
                        i13 = 2;
                    } else {
                        int iDetermineConsecutiveTextCount = determineConsecutiveTextCount(noECIInput, i12);
                        if (iDetermineConsecutiveTextCount >= 5 || iDetermineConsecutiveDigitCount == length) {
                            if (i13 != 0) {
                                sb2.append((char) 900);
                                iEncodeText = 0;
                                i13 = 0;
                            }
                            iEncodeText = encodeText(noECIInput, i12, iDetermineConsecutiveTextCount, sb2, iEncodeText);
                            i12 += iDetermineConsecutiveTextCount;
                        } else {
                            int iDetermineConsecutiveBinaryCount = determineConsecutiveBinaryCount(noECIInput, i12, z10 ? null : charset);
                            if (iDetermineConsecutiveBinaryCount == 0) {
                                iDetermineConsecutiveBinaryCount = 1;
                            }
                            byte[] bytes = z10 ? null : noECIInput.subSequence(i12, i12 + iDetermineConsecutiveBinaryCount).toString().getBytes(charset);
                            if ((!(bytes == null && iDetermineConsecutiveBinaryCount == 1) && (bytes == null || bytes.length != 1)) || i13 != 0) {
                                if (z10) {
                                    encodeMultiECIBinary(noECIInput, i12, i12 + iDetermineConsecutiveBinaryCount, i13, sb2);
                                } else {
                                    encodeBinary(bytes, 0, bytes.length, i13, sb2);
                                }
                                iEncodeText = 0;
                                i13 = 1;
                            } else if (z10) {
                                encodeMultiECIBinary(noECIInput, i12, 1, 0, sb2);
                            } else {
                                encodeBinary(bytes, 0, 1, 0, sb2);
                            }
                            i12 += iDetermineConsecutiveBinaryCount;
                        }
                    }
                }
            } else {
                sb2.append((char) 902);
                encodeNumeric(noECIInput, 0, length, sb2);
            }
        } else if (z10) {
            encodeMultiECIBinary(noECIInput, 0, noECIInput.length(), 0, sb2);
        } else {
            byte[] bytes2 = noECIInput.toString().getBytes(charset);
            encodeBinary(bytes2, 0, bytes2.length, 1, sb2);
        }
        return sb2.toString();
    }

    private static void encodeMultiECIBinary(ECIInput eCIInput, int i10, int i11, int i12, StringBuilder sb2) throws WriterException {
        int iMin = Math.min(i11 + i10, eCIInput.length());
        int i13 = i10;
        while (true) {
            if (i13 >= iMin || !eCIInput.isECI(i13)) {
                int i14 = i13;
                while (i14 < iMin && !eCIInput.isECI(i14)) {
                    i14++;
                }
                int i15 = i14 - i13;
                if (i15 <= 0) {
                    return;
                }
                encodeBinary(subBytes(eCIInput, i13, i14), 0, i15, i13 == i10 ? i12 : 1, sb2);
                i13 = i14;
            } else {
                encodingECI(eCIInput.getECIValue(i13), sb2);
                i13++;
            }
        }
    }

    private static void encodeNumeric(ECIInput eCIInput, int i10, int i11, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder((i11 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i12 = 0;
        while (i12 < i11) {
            sb3.setLength(0);
            int iMin = Math.min(44, i11 - i12);
            StringBuilder sb4 = new StringBuilder();
            sb4.append("1");
            int i13 = i10 + i12;
            sb4.append((Object) eCIInput.subSequence(i13, i13 + iMin));
            BigInteger bigInteger = new BigInteger(sb4.toString());
            do {
                sb3.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                bigInteger = bigInteger.divide(bigIntegerValueOf);
            } while (!bigInteger.equals(bigIntegerValueOf2));
            for (int length = sb3.length() - 1; length >= 0; length--) {
                sb2.append(sb3.charAt(length));
            }
            i12 += iMin;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x000f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010b A[EDGE_INSN: B:80:0x010b->B:60:0x010b BREAK  A[LOOP:0: B:3:0x000f->B:98:0x000f], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int encodeText(com.google.zxing.common.ECIInput r16, int r17, int r18, java.lang.StringBuilder r19, int r20) throws com.google.zxing.WriterException {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.PDF417HighLevelEncoder.encodeText(com.google.zxing.common.ECIInput, int, int, java.lang.StringBuilder, int):int");
    }

    private static void encodingECI(int i10, StringBuilder sb2) throws WriterException {
        if (i10 >= 0 && i10 < 900) {
            sb2.append((char) 927);
            sb2.append((char) i10);
            return;
        }
        if (i10 < 810900) {
            sb2.append((char) 926);
            sb2.append((char) ((i10 / 900) - 1));
            sb2.append((char) (i10 % 900));
        } else if (i10 < 811800) {
            sb2.append((char) 925);
            sb2.append((char) (810900 - i10));
        } else {
            throw new WriterException("ECI number not in valid range from 0..811799, but was " + i10);
        }
    }

    private static boolean isAlphaLower(char c10) {
        if (c10 != ' ') {
            return c10 >= 'a' && c10 <= 'z';
        }
        return true;
    }

    private static boolean isAlphaUpper(char c10) {
        if (c10 != ' ') {
            return c10 >= 'A' && c10 <= 'Z';
        }
        return true;
    }

    private static boolean isDigit(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    private static boolean isMixed(char c10) {
        return MIXED[c10] != -1;
    }

    private static boolean isPunctuation(char c10) {
        return PUNCTUATION[c10] != -1;
    }

    private static boolean isText(char c10) {
        if (c10 == '\t' || c10 == '\n' || c10 == '\r') {
            return true;
        }
        return c10 >= ' ' && c10 <= '~';
    }

    public static byte[] subBytes(ECIInput eCIInput, int i10, int i11) {
        byte[] bArr = new byte[i11 - i10];
        for (int i12 = i10; i12 < i11; i12++) {
            bArr[i12 - i10] = (byte) (eCIInput.charAt(i12) & 255);
        }
        return bArr;
    }
}
