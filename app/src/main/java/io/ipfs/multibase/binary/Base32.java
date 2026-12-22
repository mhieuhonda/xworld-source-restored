package io.ipfs.multibase.binary;

import com.google.common.base.Ascii;
import io.ipfs.multibase.binary.BaseNCodec;

/* JADX INFO: loaded from: classes6.dex */
public class Base32 extends BaseNCodec {
    private static final int BITS_PER_ENCODED_BYTE = 5;
    private static final int BYTES_PER_ENCODED_BLOCK = 8;
    private static final int BYTES_PER_UNENCODED_BLOCK = 5;
    private static final byte[] CHUNK_SEPARATOR = {Ascii.CR, 10};
    private static final byte[] DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, 16, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, 16, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM};
    private static final byte[] ENCODE_TABLE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 50, 51, 52, 53, 54, 55};
    private static final byte[] HEX_DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, 16, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, 16, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US};
    private static final byte[] HEX_ENCODE_TABLE = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86};
    private static final int MASK_5BITS = 31;
    private final int decodeSize;
    private final byte[] decodeTable;
    private final int encodeSize;
    private final byte[] encodeTable;
    private final byte[] lineSeparator;

    public Base32() {
        this(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0092  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v21 */
    @Override // io.ipfs.multibase.binary.BaseNCodec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void decode(byte[] r23, int r24, int r25, io.ipfs.multibase.binary.BaseNCodec.Context r26) {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ipfs.multibase.binary.Base32.decode(byte[], int, int, io.ipfs.multibase.binary.BaseNCodec$Context):void");
    }

    @Override // io.ipfs.multibase.binary.BaseNCodec
    public void encode(byte[] bArr, int i10, int i11, BaseNCodec.Context context) {
        int i12;
        if (context.eof) {
            return;
        }
        int i13 = 1;
        if (i11 >= 0) {
            int i14 = i10;
            int i15 = 0;
            while (i15 < i11) {
                byte[] bArrEnsureBufferSize = ensureBufferSize(this.encodeSize, context);
                int i16 = (context.modulus + i13) % 5;
                context.modulus = i16;
                int i17 = i14 + 1;
                int i18 = bArr[i14];
                if (i18 < 0) {
                    i18 += 256;
                }
                long j10 = (context.lbitWorkArea << 8) + ((long) i18);
                context.lbitWorkArea = j10;
                if (i16 == 0) {
                    int i19 = context.pos;
                    int i20 = i19 + 1;
                    context.pos = i20;
                    byte[] bArr2 = this.encodeTable;
                    bArrEnsureBufferSize[i19] = bArr2[((int) (j10 >> 35)) & 31];
                    int i21 = i19 + 2;
                    context.pos = i21;
                    i12 = i17;
                    bArrEnsureBufferSize[i20] = bArr2[((int) (j10 >> 30)) & 31];
                    int i22 = i19 + 3;
                    context.pos = i22;
                    bArrEnsureBufferSize[i21] = bArr2[((int) (j10 >> 25)) & 31];
                    int i23 = i19 + 4;
                    context.pos = i23;
                    bArrEnsureBufferSize[i22] = bArr2[((int) (j10 >> 20)) & 31];
                    int i24 = i19 + 5;
                    context.pos = i24;
                    bArrEnsureBufferSize[i23] = bArr2[((int) (j10 >> 15)) & 31];
                    int i25 = i19 + 6;
                    context.pos = i25;
                    bArrEnsureBufferSize[i24] = bArr2[((int) (j10 >> 10)) & 31];
                    int i26 = i19 + 7;
                    context.pos = i26;
                    bArrEnsureBufferSize[i25] = bArr2[((int) (j10 >> 5)) & 31];
                    int i27 = i19 + 8;
                    context.pos = i27;
                    bArrEnsureBufferSize[i26] = bArr2[((int) j10) & 31];
                    int i28 = context.currentLinePos + 8;
                    context.currentLinePos = i28;
                    int i29 = this.lineLength;
                    if (i29 > 0 && i29 <= i28) {
                        byte[] bArr3 = this.lineSeparator;
                        System.arraycopy(bArr3, 0, bArrEnsureBufferSize, i27, bArr3.length);
                        context.pos += this.lineSeparator.length;
                        context.currentLinePos = 0;
                    }
                } else {
                    i12 = i17;
                }
                i15++;
                i14 = i12;
                i13 = 1;
            }
            return;
        }
        context.eof = true;
        if (context.modulus == 0 && this.lineLength == 0) {
            return;
        }
        byte[] bArrEnsureBufferSize2 = ensureBufferSize(this.encodeSize, context);
        int i30 = context.pos;
        int i31 = context.modulus;
        if (i31 != 0) {
            if (i31 == 1) {
                int i32 = i30 + 1;
                context.pos = i32;
                byte[] bArr4 = this.encodeTable;
                long j11 = context.lbitWorkArea;
                bArrEnsureBufferSize2[i30] = bArr4[((int) (j11 >> 3)) & 31];
                int i33 = i30 + 2;
                context.pos = i33;
                bArrEnsureBufferSize2[i32] = bArr4[((int) (j11 << 2)) & 31];
                int i34 = i30 + 3;
                context.pos = i34;
                byte b10 = this.pad;
                bArrEnsureBufferSize2[i33] = b10;
                int i35 = i30 + 4;
                context.pos = i35;
                bArrEnsureBufferSize2[i34] = b10;
                int i36 = i30 + 5;
                context.pos = i36;
                bArrEnsureBufferSize2[i35] = b10;
                int i37 = i30 + 6;
                context.pos = i37;
                bArrEnsureBufferSize2[i36] = b10;
                int i38 = i30 + 7;
                context.pos = i38;
                bArrEnsureBufferSize2[i37] = b10;
                context.pos = i30 + 8;
                bArrEnsureBufferSize2[i38] = b10;
            } else if (i31 == 2) {
                int i39 = i30 + 1;
                context.pos = i39;
                byte[] bArr5 = this.encodeTable;
                long j12 = context.lbitWorkArea;
                bArrEnsureBufferSize2[i30] = bArr5[((int) (j12 >> 11)) & 31];
                int i40 = i30 + 2;
                context.pos = i40;
                bArrEnsureBufferSize2[i39] = bArr5[((int) (j12 >> 6)) & 31];
                int i41 = i30 + 3;
                context.pos = i41;
                bArrEnsureBufferSize2[i40] = bArr5[((int) (j12 >> 1)) & 31];
                int i42 = i30 + 4;
                context.pos = i42;
                bArrEnsureBufferSize2[i41] = bArr5[((int) (j12 << 4)) & 31];
                int i43 = i30 + 5;
                context.pos = i43;
                byte b11 = this.pad;
                bArrEnsureBufferSize2[i42] = b11;
                int i44 = i30 + 6;
                context.pos = i44;
                bArrEnsureBufferSize2[i43] = b11;
                int i45 = i30 + 7;
                context.pos = i45;
                bArrEnsureBufferSize2[i44] = b11;
                context.pos = i30 + 8;
                bArrEnsureBufferSize2[i45] = b11;
            } else if (i31 == 3) {
                int i46 = i30 + 1;
                context.pos = i46;
                byte[] bArr6 = this.encodeTable;
                long j13 = context.lbitWorkArea;
                bArrEnsureBufferSize2[i30] = bArr6[((int) (j13 >> 19)) & 31];
                int i47 = i30 + 2;
                context.pos = i47;
                bArrEnsureBufferSize2[i46] = bArr6[((int) (j13 >> 14)) & 31];
                int i48 = i30 + 3;
                context.pos = i48;
                bArrEnsureBufferSize2[i47] = bArr6[((int) (j13 >> 9)) & 31];
                int i49 = i30 + 4;
                context.pos = i49;
                bArrEnsureBufferSize2[i48] = bArr6[((int) (j13 >> 4)) & 31];
                int i50 = i30 + 5;
                context.pos = i50;
                bArrEnsureBufferSize2[i49] = bArr6[((int) (j13 << 1)) & 31];
                int i51 = i30 + 6;
                context.pos = i51;
                byte b12 = this.pad;
                bArrEnsureBufferSize2[i50] = b12;
                int i52 = i30 + 7;
                context.pos = i52;
                bArrEnsureBufferSize2[i51] = b12;
                context.pos = i30 + 8;
                bArrEnsureBufferSize2[i52] = b12;
            } else {
                if (i31 != 4) {
                    throw new IllegalStateException("Impossible modulus " + context.modulus);
                }
                int i53 = i30 + 1;
                context.pos = i53;
                byte[] bArr7 = this.encodeTable;
                long j14 = context.lbitWorkArea;
                bArrEnsureBufferSize2[i30] = bArr7[((int) (j14 >> 27)) & 31];
                int i54 = i30 + 2;
                context.pos = i54;
                bArrEnsureBufferSize2[i53] = bArr7[((int) (j14 >> 22)) & 31];
                int i55 = i30 + 3;
                context.pos = i55;
                bArrEnsureBufferSize2[i54] = bArr7[((int) (j14 >> 17)) & 31];
                int i56 = i30 + 4;
                context.pos = i56;
                bArrEnsureBufferSize2[i55] = bArr7[((int) (j14 >> 12)) & 31];
                int i57 = i30 + 5;
                context.pos = i57;
                bArrEnsureBufferSize2[i56] = bArr7[((int) (j14 >> 7)) & 31];
                int i58 = i30 + 6;
                context.pos = i58;
                bArrEnsureBufferSize2[i57] = bArr7[((int) (j14 >> 2)) & 31];
                int i59 = i30 + 7;
                context.pos = i59;
                bArrEnsureBufferSize2[i58] = bArr7[((int) (j14 << 3)) & 31];
                context.pos = i30 + 8;
                bArrEnsureBufferSize2[i59] = this.pad;
            }
        }
        int i60 = context.currentLinePos;
        int i61 = context.pos;
        int i62 = i60 + (i61 - i30);
        context.currentLinePos = i62;
        if (this.lineLength <= 0 || i62 <= 0) {
            return;
        }
        byte[] bArr8 = this.lineSeparator;
        System.arraycopy(bArr8, 0, bArrEnsureBufferSize2, i61, bArr8.length);
        context.pos += this.lineSeparator.length;
    }

    @Override // io.ipfs.multibase.binary.BaseNCodec
    public boolean isInAlphabet(byte b10) {
        if (b10 < 0) {
            return false;
        }
        byte[] bArr = this.decodeTable;
        return b10 < bArr.length && bArr[b10] != -1;
    }

    public Base32(byte b10) {
        this(false, b10);
    }

    public Base32(boolean z10) {
        this(0, null, z10, (byte) 61);
    }

    public Base32(boolean z10, byte b10) {
        this(0, null, z10, b10);
    }

    public Base32(int i10) {
        this(i10, CHUNK_SEPARATOR);
    }

    public Base32(int i10, byte[] bArr) {
        this(i10, bArr, false, (byte) 61);
    }

    public Base32(int i10, byte[] bArr, boolean z10) {
        this(i10, bArr, z10, (byte) 61);
    }

    public Base32(int i10, byte[] bArr, boolean z10, byte b10) {
        super(5, 8, i10, bArr == null ? 0 : bArr.length, b10);
        if (z10) {
            this.encodeTable = HEX_ENCODE_TABLE;
            this.decodeTable = HEX_DECODE_TABLE;
        } else {
            this.encodeTable = ENCODE_TABLE;
            this.decodeTable = DECODE_TABLE;
        }
        if (i10 <= 0) {
            this.encodeSize = 8;
            this.lineSeparator = null;
        } else if (bArr != null) {
            if (!containsAlphabetOrPad(bArr)) {
                this.encodeSize = bArr.length + 8;
                byte[] bArr2 = new byte[bArr.length];
                this.lineSeparator = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                throw new IllegalArgumentException("lineSeparator must not contain Base32 characters: [" + StringUtils.newStringUtf8(bArr) + "]");
            }
        } else {
            throw new IllegalArgumentException("lineLength " + i10 + " > 0, but lineSeparator is null");
        }
        this.decodeSize = this.encodeSize - 1;
        if (isInAlphabet(b10) || BaseNCodec.isWhiteSpace(b10)) {
            throw new IllegalArgumentException("pad must not be in alphabet or whitespace");
        }
    }
}
