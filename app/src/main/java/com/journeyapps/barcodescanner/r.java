package com.journeyapps.barcodescanner;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes5.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f19611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19613c;

    public r(byte[] bArr, int i10, int i11) {
        this.f19611a = bArr;
        this.f19612b = i10;
        this.f19613c = i11;
    }

    public static byte[] rotate180(byte[] bArr, int i10, int i11) {
        int i12 = i10 * i11;
        byte[] bArr2 = new byte[i12];
        int i13 = i12 - 1;
        for (int i14 = 0; i14 < i12; i14++) {
            bArr2[i13] = bArr[i14];
            i13--;
        }
        return bArr2;
    }

    public static byte[] rotateCCW(byte[] bArr, int i10, int i11) {
        int i12 = i10 * i11;
        byte[] bArr2 = new byte[i12];
        int i13 = i12 - 1;
        for (int i14 = 0; i14 < i10; i14++) {
            for (int i15 = i11 - 1; i15 >= 0; i15--) {
                bArr2[i13] = bArr[(i15 * i10) + i14];
                i13--;
            }
        }
        return bArr2;
    }

    public static byte[] rotateCW(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i10 * i11];
        int i12 = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            for (int i14 = i11 - 1; i14 >= 0; i14--) {
                bArr2[i12] = bArr[(i14 * i10) + i13];
                i12++;
            }
        }
        return bArr2;
    }

    public r cropAndScale(Rect rect, int i10) {
        int iWidth = rect.width() / i10;
        int iHeight = rect.height() / i10;
        int i11 = rect.top;
        byte[] bArr = new byte[iWidth * iHeight];
        if (i10 == 1) {
            int i12 = (i11 * this.f19612b) + rect.left;
            for (int i13 = 0; i13 < iHeight; i13++) {
                System.arraycopy(this.f19611a, i12, bArr, i13 * iWidth, iWidth);
                i12 += this.f19612b;
            }
        } else {
            int i14 = (i11 * this.f19612b) + rect.left;
            for (int i15 = 0; i15 < iHeight; i15++) {
                int i16 = i15 * iWidth;
                int i17 = i14;
                for (int i18 = 0; i18 < iWidth; i18++) {
                    bArr[i16] = this.f19611a[i17];
                    i17 += i10;
                    i16++;
                }
                i14 += this.f19612b * i10;
            }
        }
        return new r(bArr, iWidth, iHeight);
    }

    public byte[] getData() {
        return this.f19611a;
    }

    public int getHeight() {
        return this.f19613c;
    }

    public int getWidth() {
        return this.f19612b;
    }

    public r rotateCameraPreview(int i10) {
        return i10 != 90 ? i10 != 180 ? i10 != 270 ? this : new r(rotateCCW(this.f19611a, this.f19612b, this.f19613c), this.f19613c, this.f19612b) : new r(rotate180(this.f19611a, this.f19612b, this.f19613c), this.f19612b, this.f19613c) : new r(rotateCW(this.f19611a, this.f19612b, this.f19613c), this.f19613c, this.f19612b);
    }
}
