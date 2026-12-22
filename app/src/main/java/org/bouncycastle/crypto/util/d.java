package org.bouncycastle.crypto.util;

import java.math.BigInteger;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f35308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35309b = 0;

    public d(byte[] bArr) {
        this.f35308a = bArr;
    }

    public byte[] getBuffer() {
        return org.bouncycastle.util.a.clone(this.f35308a);
    }

    public boolean hasRemaining() {
        return this.f35309b < this.f35308a.length;
    }

    public BigInteger readBigNumPositive() {
        int u32 = readU32();
        int i10 = this.f35309b;
        int i11 = i10 + u32;
        byte[] bArr = this.f35308a;
        if (i11 > bArr.length) {
            throw new IllegalArgumentException("not enough data for big num");
        }
        int i12 = u32 + i10;
        this.f35309b = i12;
        return new BigInteger(1, org.bouncycastle.util.a.copyOfRange(bArr, i10, i12));
    }

    public byte[] readBlock() {
        int u32 = readU32();
        if (u32 == 0) {
            return new byte[0];
        }
        int i10 = this.f35309b;
        byte[] bArr = this.f35308a;
        if (i10 > bArr.length - u32) {
            throw new IllegalArgumentException("not enough data for block");
        }
        int i11 = u32 + i10;
        this.f35309b = i11;
        return org.bouncycastle.util.a.copyOfRange(bArr, i10, i11);
    }

    public byte[] readPaddedBlock() {
        return readPaddedBlock(8);
    }

    public String readString() {
        return Strings.fromByteArray(readBlock());
    }

    public int readU32() {
        int i10 = this.f35309b;
        byte[] bArr = this.f35308a;
        if (i10 > bArr.length - 4) {
            throw new IllegalArgumentException("4 bytes for U32 exceeds buffer.");
        }
        int i11 = i10 + 1;
        this.f35309b = i11;
        int i12 = (bArr[i10] & 255) << 24;
        int i13 = i10 + 2;
        this.f35309b = i13;
        int i14 = ((bArr[i11] & 255) << 16) | i12;
        int i15 = i10 + 3;
        this.f35309b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 8);
        this.f35309b = i10 + 4;
        return (bArr[i15] & 255) | i16;
    }

    public void skipBlock() {
        int u32 = readU32();
        int i10 = this.f35309b;
        if (i10 > this.f35308a.length - u32) {
            throw new IllegalArgumentException("not enough data for block");
        }
        this.f35309b = i10 + u32;
    }

    public d(byte[] bArr, byte[] bArr2) {
        this.f35308a = bArr2;
        for (int i10 = 0; i10 != bArr.length; i10++) {
            if (bArr[i10] != bArr2[i10]) {
                throw new IllegalArgumentException("magic-number incorrect");
            }
        }
        this.f35309b += bArr.length;
    }

    public byte[] readPaddedBlock(int i10) {
        int i11;
        int u32 = readU32();
        if (u32 == 0) {
            return new byte[0];
        }
        int i12 = this.f35309b;
        byte[] bArr = this.f35308a;
        if (i12 > bArr.length - u32) {
            throw new IllegalArgumentException("not enough data for block");
        }
        if (u32 % i10 != 0) {
            throw new IllegalArgumentException("missing padding");
        }
        int i13 = i12 + u32;
        this.f35309b = i13;
        if (u32 > 0 && (i11 = bArr[i13 - 1] & 255) > 0 && i11 < i10) {
            i13 -= i11;
            int i14 = 1;
            int i15 = i13;
            while (i14 <= i11) {
                if (i14 != (this.f35308a[i15] & 255)) {
                    throw new IllegalArgumentException("incorrect padding");
                }
                i14++;
                i15++;
            }
        }
        return org.bouncycastle.util.a.copyOfRange(this.f35308a, i12, i13);
    }
}
