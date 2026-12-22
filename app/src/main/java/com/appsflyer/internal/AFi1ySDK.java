package com.appsflyer.internal;

import androidx.core.view.n0;
import com.google.common.base.Ascii;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class AFi1ySDK extends FilterInputStream {
    private AFi1xSDK AFInAppEventParameterName;
    private byte[] AFInAppEventType;
    private byte[] AFKeystoreWrapper;
    private int AFLogger;
    private int afDebugLog;
    private int afErrorLog;
    private int afInfoLog;
    private int[] afRDLog;
    private byte[] valueOf;
    private final int values;

    public AFi1ySDK(InputStream inputStream, int[] iArr, byte[] bArr, int i10, boolean z10, int i11) throws IOException {
        super(new BufferedInputStream(inputStream, 4096));
        this.afErrorLog = Integer.MAX_VALUE;
        int iMin = Math.min(Math.max(i10, 3), 16);
        this.values = iMin;
        this.AFKeystoreWrapper = new byte[8];
        byte[] bArr2 = new byte[8];
        this.AFInAppEventType = bArr2;
        this.valueOf = new byte[8];
        this.afRDLog = new int[2];
        this.afDebugLog = 8;
        this.afInfoLog = 8;
        this.AFLogger = i11;
        if (i11 == 2) {
            System.arraycopy(bArr, 0, bArr2, 0, 8);
        }
        this.AFInAppEventParameterName = new AFi1xSDK(iArr, iMin, true, false);
    }

    private void AFKeystoreWrapper() {
        if (this.AFLogger == 2) {
            byte[] bArr = this.AFKeystoreWrapper;
            System.arraycopy(bArr, 0, this.valueOf, 0, bArr.length);
        }
        byte[] bArr2 = this.AFKeystoreWrapper;
        int i10 = ((bArr2[0] << Ascii.CAN) & (-16777216)) + ((bArr2[1] << 16) & 16711680) + ((bArr2[2] << 8) & n0.ACTION_POINTER_INDEX_MASK) + (bArr2[3] & 255);
        int i11 = ((-16777216) & (bArr2[4] << Ascii.CAN)) + (16711680 & (bArr2[5] << 16)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & 255);
        int i12 = this.values;
        AFi1xSDK aFi1xSDK = this.AFInAppEventParameterName;
        AFi1wSDK.valueOf(i10, i11, false, i12, aFi1xSDK.values, aFi1xSDK.AFInAppEventType, this.afRDLog);
        int[] iArr = this.afRDLog;
        int i13 = iArr[0];
        int i14 = iArr[1];
        byte[] bArr3 = this.AFKeystoreWrapper;
        bArr3[0] = (byte) (i13 >> 24);
        bArr3[1] = (byte) (i13 >> 16);
        bArr3[2] = (byte) (i13 >> 8);
        bArr3[3] = (byte) i13;
        bArr3[4] = (byte) (i14 >> 24);
        bArr3[5] = (byte) (i14 >> 16);
        bArr3[6] = (byte) (i14 >> 8);
        bArr3[7] = (byte) i14;
        if (this.AFLogger == 2) {
            for (int i15 = 0; i15 < 8; i15++) {
                byte[] bArr4 = this.AFKeystoreWrapper;
                bArr4[i15] = (byte) (bArr4[i15] ^ this.AFInAppEventType[i15]);
            }
            byte[] bArr5 = this.valueOf;
            System.arraycopy(bArr5, 0, this.AFInAppEventType, 0, bArr5.length);
        }
    }

    private int values() throws IOException {
        if (this.afErrorLog == Integer.MAX_VALUE) {
            this.afErrorLog = ((FilterInputStream) this).in.read();
        }
        if (this.afDebugLog == 8) {
            byte[] bArr = this.AFKeystoreWrapper;
            int i10 = this.afErrorLog;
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
            AFKeystoreWrapper();
            int i13 = ((FilterInputStream) this).in.read();
            this.afErrorLog = i13;
            this.afDebugLog = 0;
            this.afInfoLog = i13 < 0 ? 8 - (this.AFKeystoreWrapper[7] & 255) : 8;
        }
        return this.afInfoLog;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        values();
        return this.afInfoLog - this.afDebugLog;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        values();
        int i10 = this.afDebugLog;
        if (i10 >= this.afInfoLog) {
            return -1;
        }
        byte[] bArr = this.AFKeystoreWrapper;
        this.afDebugLog = i10 + 1;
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
            values();
            int i14 = this.afDebugLog;
            if (i14 >= this.afInfoLog) {
                if (i13 == i10) {
                    return -1;
                }
                return i11 - (i12 - i13);
            }
            byte[] bArr2 = this.AFKeystoreWrapper;
            this.afDebugLog = i14 + 1;
            bArr[i13] = bArr2[i14];
        }
        return i11;
    }
}
