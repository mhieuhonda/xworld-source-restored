package com.google.zxing.aztec.encoder;

import com.google.zxing.common.BitArray;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes5.dex */
public final class Encoder {
    public static final int DEFAULT_AZTEC_LAYERS = 0;
    public static final int DEFAULT_EC_PERCENT = 33;
    private static final int MAX_NB_BITS = 32;
    private static final int MAX_NB_BITS_COMPACT = 4;
    private static final int[] WORD_SIZE = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    private Encoder() {
    }

    private static int[] bitsToWords(BitArray bitArray, int i10, int i11) {
        int[] iArr = new int[i11];
        int size = bitArray.getSize() / i10;
        for (int i12 = 0; i12 < size; i12++) {
            int i13 = 0;
            for (int i14 = 0; i14 < i10; i14++) {
                i13 |= bitArray.get((i12 * i10) + i14) ? 1 << ((i10 - i14) - 1) : 0;
            }
            iArr[i12] = i13;
        }
        return iArr;
    }

    private static void drawBullsEye(BitMatrix bitMatrix, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12 += 2) {
            int i13 = i10 - i12;
            int i14 = i13;
            while (true) {
                int i15 = i10 + i12;
                if (i14 <= i15) {
                    bitMatrix.set(i14, i13);
                    bitMatrix.set(i14, i15);
                    bitMatrix.set(i13, i14);
                    bitMatrix.set(i15, i14);
                    i14++;
                }
            }
        }
        int i16 = i10 - i11;
        bitMatrix.set(i16, i16);
        int i17 = i16 + 1;
        bitMatrix.set(i17, i16);
        bitMatrix.set(i16, i17);
        int i18 = i10 + i11;
        bitMatrix.set(i18, i16);
        bitMatrix.set(i18, i17);
        bitMatrix.set(i18, i18 - 1);
    }

    private static void drawModeMessage(BitMatrix bitMatrix, boolean z10, int i10, BitArray bitArray) {
        int i11 = i10 / 2;
        int i12 = 0;
        if (z10) {
            while (i12 < 7) {
                int i13 = (i11 - 3) + i12;
                if (bitArray.get(i12)) {
                    bitMatrix.set(i13, i11 - 5);
                }
                if (bitArray.get(i12 + 7)) {
                    bitMatrix.set(i11 + 5, i13);
                }
                if (bitArray.get(20 - i12)) {
                    bitMatrix.set(i13, i11 + 5);
                }
                if (bitArray.get(27 - i12)) {
                    bitMatrix.set(i11 - 5, i13);
                }
                i12++;
            }
            return;
        }
        while (i12 < 10) {
            int i14 = (i11 - 5) + i12 + (i12 / 5);
            if (bitArray.get(i12)) {
                bitMatrix.set(i14, i11 - 7);
            }
            if (bitArray.get(i12 + 10)) {
                bitMatrix.set(i11 + 7, i14);
            }
            if (bitArray.get(29 - i12)) {
                bitMatrix.set(i14, i11 + 7);
            }
            if (bitArray.get(39 - i12)) {
                bitMatrix.set(i11 - 7, i14);
            }
            i12++;
        }
    }

    public static AztecCode encode(String str) {
        return encode(str.getBytes(StandardCharsets.ISO_8859_1));
    }

    private static BitArray generateCheckWords(BitArray bitArray, int i10, int i11) {
        int size = bitArray.getSize() / i11;
        ReedSolomonEncoder reedSolomonEncoder = new ReedSolomonEncoder(getGF(i11));
        int i12 = i10 / i11;
        int[] iArrBitsToWords = bitsToWords(bitArray, i11, i12);
        reedSolomonEncoder.encode(iArrBitsToWords, i12 - size);
        BitArray bitArray2 = new BitArray();
        bitArray2.appendBits(0, i10 % i11);
        for (int i13 : iArrBitsToWords) {
            bitArray2.appendBits(i13, i11);
        }
        return bitArray2;
    }

    public static BitArray generateModeMessage(boolean z10, int i10, int i11) {
        BitArray bitArray = new BitArray();
        if (z10) {
            bitArray.appendBits(i10 - 1, 2);
            bitArray.appendBits(i11 - 1, 6);
            return generateCheckWords(bitArray, 28, 4);
        }
        bitArray.appendBits(i10 - 1, 5);
        bitArray.appendBits(i11 - 1, 11);
        return generateCheckWords(bitArray, 40, 4);
    }

    private static GenericGF getGF(int i10) {
        if (i10 == 4) {
            return GenericGF.AZTEC_PARAM;
        }
        if (i10 == 6) {
            return GenericGF.AZTEC_DATA_6;
        }
        if (i10 == 8) {
            return GenericGF.AZTEC_DATA_8;
        }
        if (i10 == 10) {
            return GenericGF.AZTEC_DATA_10;
        }
        if (i10 == 12) {
            return GenericGF.AZTEC_DATA_12;
        }
        throw new IllegalArgumentException("Unsupported word size " + i10);
    }

    public static BitArray stuffBits(BitArray bitArray, int i10) {
        BitArray bitArray2 = new BitArray();
        int size = bitArray.getSize();
        int i11 = (1 << i10) - 2;
        int i12 = 0;
        while (i12 < size) {
            int i13 = 0;
            for (int i14 = 0; i14 < i10; i14++) {
                int i15 = i12 + i14;
                if (i15 >= size || bitArray.get(i15)) {
                    i13 |= 1 << ((i10 - 1) - i14);
                }
            }
            int i16 = i13 & i11;
            if (i16 == i11) {
                bitArray2.appendBits(i16, i10);
            } else if (i16 == 0) {
                bitArray2.appendBits(i13 | 1, i10);
            } else {
                bitArray2.appendBits(i13, i10);
                i12 += i10;
            }
            i12--;
            i12 += i10;
        }
        return bitArray2;
    }

    private static int totalBitsInLayer(int i10, boolean z10) {
        return ((z10 ? 88 : 112) + (i10 * 16)) * i10;
    }

    public static AztecCode encode(String str, int i10, int i11) {
        return encode(str.getBytes(StandardCharsets.ISO_8859_1), i10, i11, (Charset) null);
    }

    public static AztecCode encode(String str, int i10, int i11, Charset charset) {
        return encode(str.getBytes(charset != null ? charset : StandardCharsets.ISO_8859_1), i10, i11, charset);
    }

    public static AztecCode encode(byte[] bArr) {
        return encode(bArr, 33, 0, (Charset) null);
    }

    public static AztecCode encode(byte[] bArr, int i10, int i11) {
        return encode(bArr, i10, i11, (Charset) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AztecCode encode(byte[] bArr, int i10, int i11, Charset charset) {
        BitArray bitArrayStuffBits;
        int i12;
        boolean z10;
        int iAbs;
        int i13;
        int i14;
        int i15;
        BitArray bitArrayEncode = new HighLevelEncoder(bArr, charset).encode();
        int size = ((bitArrayEncode.getSize() * i10) / 100) + 11;
        int size2 = bitArrayEncode.getSize() + size;
        int i16 = 4;
        int i17 = 0;
        int i18 = 1;
        if (i11 != 0) {
            boolean z11 = i11 < 0;
            iAbs = Math.abs(i11);
            if (iAbs <= (z11 ? 4 : 32)) {
                i13 = totalBitsInLayer(iAbs, z11);
                i12 = WORD_SIZE[iAbs];
                int i19 = i13 - (i13 % i12);
                bitArrayStuffBits = stuffBits(bitArrayEncode, i12);
                z10 = z11;
                if (bitArrayStuffBits.getSize() + size > i19) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                }
                if (z11) {
                    z10 = z11;
                    if (bitArrayStuffBits.getSize() > i12 * 64) {
                        throw new IllegalArgumentException("Data to large for user specified layer");
                    }
                }
            } else {
                throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i11)));
            }
        } else {
            BitArray bitArrayStuffBits2 = null;
            int i20 = 0;
            int i21 = 0;
            while (i20 <= 32) {
                boolean z12 = i20 <= 3 ? i18 : i17;
                int i22 = z12 != 0 ? i20 + 1 : i20;
                int i23 = totalBitsInLayer(i22, z12);
                if (size2 <= i23) {
                    if (bitArrayStuffBits2 == null || i21 != WORD_SIZE[i22]) {
                        int i24 = WORD_SIZE[i22];
                        i21 = i24;
                        bitArrayStuffBits2 = stuffBits(bitArrayEncode, i24);
                    }
                    int i25 = i23 - (i23 % i21);
                    if ((z12 == 0 || bitArrayStuffBits2.getSize() <= i21 * 64) && bitArrayStuffBits2.getSize() + size <= i25) {
                        bitArrayStuffBits = bitArrayStuffBits2;
                        i12 = i21;
                        z10 = z12;
                        iAbs = i22;
                        i13 = i23;
                    }
                }
                i20++;
                i18 = i18;
                i16 = 4;
                i17 = 0;
            }
            throw new IllegalArgumentException("Data too large for an Aztec code");
        }
        BitArray bitArrayGenerateCheckWords = generateCheckWords(bitArrayStuffBits, i13, i12);
        int size3 = bitArrayStuffBits.getSize() / i12;
        BitArray bitArrayGenerateModeMessage = generateModeMessage(z10, iAbs, size3);
        int i26 = (z10 ? 11 : 14) + (iAbs * 4);
        int[] iArr = new int[i26];
        int i27 = 2;
        if (z10) {
            for (int i28 = i17; i28 < i26; i28++) {
                iArr[i28] = i28;
            }
            i14 = i26;
        } else {
            int i29 = i26 / 2;
            i14 = i26 + 1 + (((i29 - 1) / 15) * 2);
            int i30 = i14 / 2;
            for (int i31 = i17; i31 < i29; i31++) {
                iArr[(i29 - i31) - 1] = (i30 - r15) - 1;
                iArr[i29 + i31] = (i31 / 15) + i31 + i30 + i18;
            }
        }
        BitMatrix bitMatrix = new BitMatrix(i14);
        int i32 = i17;
        int i33 = i32;
        while (i32 < iAbs) {
            int i34 = ((iAbs - i32) * i16) + (z10 ? 9 : 12);
            int i35 = i17;
            while (i35 < i34) {
                int i36 = i35 * 2;
                while (i17 < i27) {
                    int i37 = i18;
                    if (bitArrayGenerateCheckWords.get(i33 + i36 + i17)) {
                        int i38 = i32 * 2;
                        i15 = i27;
                        bitMatrix.set(iArr[i38 + i17], iArr[i38 + i35]);
                    } else {
                        i15 = i27;
                    }
                    if (bitArrayGenerateCheckWords.get((i34 * 2) + i33 + i36 + i17)) {
                        int i39 = i32 * 2;
                        bitMatrix.set(iArr[i39 + i35], iArr[((i26 - 1) - i39) - i17]);
                    }
                    if (bitArrayGenerateCheckWords.get((i34 * 4) + i33 + i36 + i17)) {
                        int i40 = (i26 - 1) - (i32 * 2);
                        bitMatrix.set(iArr[i40 - i17], iArr[i40 - i35]);
                    }
                    if (bitArrayGenerateCheckWords.get((i34 * 6) + i33 + i36 + i17)) {
                        int i41 = i32 * 2;
                        bitMatrix.set(iArr[((i26 - 1) - i41) - i35], iArr[i41 + i17]);
                    }
                    i17++;
                    i27 = i15;
                    i18 = i37;
                }
                i35++;
                i17 = 0;
            }
            i33 += i34 * 8;
            i32++;
            i16 = 4;
            i17 = 0;
        }
        drawModeMessage(bitMatrix, z10, i14, bitArrayGenerateModeMessage);
        if (z10) {
            drawBullsEye(bitMatrix, i14 / 2, 5);
        } else {
            int i42 = i14 / 2;
            drawBullsEye(bitMatrix, i42, 7);
            int i43 = 0;
            int i44 = 0;
            while (i44 < (i26 / 2) - 1) {
                for (int i45 = i42 & 1; i45 < i14; i45 += 2) {
                    int i46 = i42 - i43;
                    bitMatrix.set(i46, i45);
                    int i47 = i42 + i43;
                    bitMatrix.set(i47, i45);
                    bitMatrix.set(i45, i46);
                    bitMatrix.set(i45, i47);
                }
                i44 += 15;
                i43 += 16;
            }
        }
        AztecCode aztecCode = new AztecCode();
        aztecCode.setCompact(z10);
        aztecCode.setSize(i14);
        aztecCode.setLayers(iAbs);
        aztecCode.setCodeWords(size3);
        aztecCode.setMatrix(bitMatrix);
        return aztecCode;
    }
}
