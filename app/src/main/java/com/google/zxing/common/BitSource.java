package com.google.zxing.common;

/* JADX INFO: loaded from: classes5.dex */
public final class BitSource {
    private int bitOffset;
    private int byteOffset;
    private final byte[] bytes;

    public BitSource(byte[] bArr) {
        this.bytes = bArr;
    }

    public int available() {
        return ((this.bytes.length - this.byteOffset) * 8) - this.bitOffset;
    }

    public int getBitOffset() {
        return this.bitOffset;
    }

    public int getByteOffset() {
        return this.byteOffset;
    }

    public int readBits(int i10) {
        if (i10 < 1 || i10 > 32 || i10 > available()) {
            throw new IllegalArgumentException(String.valueOf(i10));
        }
        int i11 = this.bitOffset;
        int i12 = 0;
        if (i11 > 0) {
            int i13 = 8 - i11;
            int iMin = Math.min(i10, i13);
            int i14 = i13 - iMin;
            byte[] bArr = this.bytes;
            int i15 = this.byteOffset;
            int i16 = (((255 >> (8 - iMin)) << i14) & bArr[i15]) >> i14;
            i10 -= iMin;
            int i17 = this.bitOffset + iMin;
            this.bitOffset = i17;
            if (i17 == 8) {
                this.bitOffset = 0;
                this.byteOffset = i15 + 1;
            }
            i12 = i16;
        }
        if (i10 > 0) {
            while (i10 >= 8) {
                int i18 = i12 << 8;
                byte[] bArr2 = this.bytes;
                int i19 = this.byteOffset;
                i12 = (bArr2[i19] & 255) | i18;
                this.byteOffset = i19 + 1;
                i10 -= 8;
            }
            if (i10 > 0) {
                int i20 = 8 - i10;
                int i21 = ((((255 >> i20) << i20) & this.bytes[this.byteOffset]) >> i20) | (i12 << i10);
                this.bitOffset += i10;
                return i21;
            }
        }
        return i12;
    }
}
