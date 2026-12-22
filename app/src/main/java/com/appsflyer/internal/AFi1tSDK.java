package com.appsflyer.internal;

import androidx.core.view.n0;
import com.google.common.base.Ascii;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class AFi1tSDK extends FilterInputStream {
    private static final short AFInAppEventType = (short) ((Math.sqrt(5.0d) - 1.0d) * Math.pow(2.0d, 15.0d));
    private byte[] AFInAppEventParameterName;
    private byte[] AFKeystoreWrapper;
    private int AFLogger;
    private int AFLogger$LogLevel;
    private int AFVersionDeclaration;
    private int afDebugLog;
    private int afErrorLog;
    private int afInfoLog;
    private int afRDLog;
    private int afWarnLog;
    private int valueOf;
    private byte[] values;

    public AFi1tSDK(InputStream inputStream, int[] iArr, int i10, byte[] bArr, int i11, int i12) throws IOException {
        super(new BufferedInputStream(inputStream, 4096));
        this.afInfoLog = Integer.MAX_VALUE;
        this.AFKeystoreWrapper = new byte[8];
        this.AFInAppEventParameterName = new byte[8];
        this.values = new byte[8];
        this.valueOf = 8;
        this.afDebugLog = 8;
        this.AFLogger = Math.min(Math.max(i11, 5), 16);
        this.afRDLog = i12;
        if (i12 == 3) {
            System.arraycopy(bArr, 0, this.AFInAppEventParameterName, 0, 8);
        }
        long j10 = ((((long) iArr[0]) & 4294967295L) << 32) | (4294967295L & ((long) iArr[1]));
        if (i10 != 0) {
            int i13 = (int) j10;
            this.afErrorLog = i13;
            this.AFVersionDeclaration = i13 * i10;
            this.AFLogger$LogLevel = i13 ^ i10;
            this.afWarnLog = (int) (j10 >> 32);
            return;
        }
        this.afErrorLog = (int) j10;
        long j11 = j10 >> 3;
        short s10 = AFInAppEventType;
        this.AFVersionDeclaration = (int) ((((long) s10) * j11) >> 32);
        this.AFLogger$LogLevel = (int) (j10 >> 32);
        this.afWarnLog = (int) (j11 + ((long) s10));
    }

    private void AFInAppEventType() {
        if (this.afRDLog == 3) {
            byte[] bArr = this.AFKeystoreWrapper;
            System.arraycopy(bArr, 0, this.values, 0, bArr.length);
        }
        byte[] bArr2 = this.AFKeystoreWrapper;
        boolean z10 = true;
        char c10 = 2;
        int i10 = ((bArr2[0] << Ascii.CAN) & (-16777216)) + ((bArr2[1] << 16) & 16711680) + ((bArr2[2] << 8) & n0.ACTION_POINTER_INDEX_MASK) + (bArr2[3] & 255);
        int i11 = ((-16777216) & (bArr2[4] << Ascii.CAN)) + (16711680 & (bArr2[5] << 16)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & 255);
        int i12 = 0;
        while (true) {
            int i13 = this.AFLogger;
            if (i12 >= i13) {
                break;
            }
            short s10 = AFInAppEventType;
            i11 -= ((((i13 - i12) * s10) + i10) ^ ((i10 << 4) + this.AFLogger$LogLevel)) ^ ((i10 >>> 5) + this.afWarnLog);
            i10 -= (((i11 << 4) + this.afErrorLog) ^ ((s10 * (i13 - i12)) + i11)) ^ ((i11 >>> 5) + this.AFVersionDeclaration);
            i12++;
            c10 = c10;
            z10 = z10;
        }
        byte[] bArr3 = this.AFKeystoreWrapper;
        bArr3[0] = (byte) (i10 >> 24);
        bArr3[z10 ? 1 : 0] = (byte) (i10 >> 16);
        bArr3[c10] = (byte) (i10 >> 8);
        bArr3[3] = (byte) i10;
        bArr3[4] = (byte) (i11 >> 24);
        bArr3[5] = (byte) (i11 >> 16);
        bArr3[6] = (byte) (i11 >> 8);
        bArr3[7] = (byte) i11;
        if (this.afRDLog == 3) {
            for (int i14 = 0; i14 < 8; i14++) {
                byte[] bArr4 = this.AFKeystoreWrapper;
                bArr4[i14] = (byte) (bArr4[i14] ^ this.AFInAppEventParameterName[i14]);
            }
            byte[] bArr5 = this.values;
            System.arraycopy(bArr5, 0, this.AFInAppEventParameterName, 0, bArr5.length);
        }
    }

    private int AFKeystoreWrapper() throws IOException {
        if (this.afInfoLog == Integer.MAX_VALUE) {
            this.afInfoLog = ((FilterInputStream) this).in.read();
        }
        if (this.valueOf == 8) {
            byte[] bArr = this.AFKeystoreWrapper;
            int i10 = this.afInfoLog;
            bArr[0] = (byte) i10;
            if (i10 < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i11 = 1;
            do {
                int i12 = ((FilterInputStream) this).in.read(this.AFKeystoreWrapper, i11, 8 - i11);
                if (i12 <= 0) {
                    break;
                }
                i11 += i12;
            } while (i11 < 8);
            if (i11 < 8) {
                throw new IllegalStateException("unexpected block size");
            }
            AFInAppEventType();
            int i13 = ((FilterInputStream) this).in.read();
            this.afInfoLog = i13;
            this.valueOf = 0;
            this.afDebugLog = i13 < 0 ? 8 - (this.AFKeystoreWrapper[7] & 255) : 8;
        }
        return this.afDebugLog;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        AFKeystoreWrapper();
        return this.afDebugLog - this.valueOf;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        AFKeystoreWrapper();
        int i10 = this.valueOf;
        if (i10 >= this.afDebugLog) {
            return -1;
        }
        byte[] bArr = this.AFKeystoreWrapper;
        this.valueOf = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j10) throws IOException {
        long j11 = 0;
        while (j11 < j10 && read() != -1) {
            j11++;
        }
        return j11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = i10 + i11;
        for (int i13 = i10; i13 < i12; i13++) {
            AFKeystoreWrapper();
            int i14 = this.valueOf;
            if (i14 >= this.afDebugLog) {
                if (i13 == i10) {
                    return -1;
                }
                return i11 - (i12 - i13);
            }
            byte[] bArr2 = this.AFKeystoreWrapper;
            this.valueOf = i14 + 1;
            bArr[i13] = bArr2[i14];
        }
        return i11;
    }
}
