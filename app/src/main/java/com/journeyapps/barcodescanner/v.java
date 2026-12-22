package com.journeyapps.barcodescanner;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import com.google.zxing.PlanarYUVLuminanceSource;
import com.google.zxing.ResultPoint;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f19619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Rect f19622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19623e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19624f;

    public v(byte[] bArr, int i10, int i11, int i12, int i13) {
        this.f19619a = new r(bArr, i10, i11);
        this.f19621c = i13;
        this.f19620b = i12;
        if (i10 * i11 <= bArr.length) {
            return;
        }
        throw new IllegalArgumentException("Image data does not match the resolution. " + i10 + "x" + i11 + " > " + bArr.length);
    }

    public PlanarYUVLuminanceSource createSource() {
        r rVarCropAndScale = this.f19619a.rotateCameraPreview(this.f19621c).cropAndScale(this.f19622d, this.f19623e);
        return new PlanarYUVLuminanceSource(rVarCropAndScale.getData(), rVarCropAndScale.getWidth(), rVarCropAndScale.getHeight(), 0, 0, rVarCropAndScale.getWidth(), rVarCropAndScale.getHeight(), false);
    }

    public Bitmap getBitmap() {
        return getBitmap(1);
    }

    public Rect getCropRect() {
        return this.f19622d;
    }

    public byte[] getData() {
        return this.f19619a.getData();
    }

    public int getDataHeight() {
        return this.f19619a.getHeight();
    }

    public int getDataWidth() {
        return this.f19619a.getWidth();
    }

    public int getImageFormat() {
        return this.f19620b;
    }

    public int getScalingFactor() {
        return this.f19623e;
    }

    public boolean isPreviewMirrored() {
        return this.f19624f;
    }

    public boolean isRotated() {
        return this.f19621c % 180 != 0;
    }

    public void setCropRect(Rect rect) {
        this.f19622d = rect;
    }

    public void setPreviewMirrored(boolean z10) {
        this.f19624f = z10;
    }

    public void setScalingFactor(int i10) {
        this.f19623e = i10;
    }

    public ResultPoint translateResultPoint(ResultPoint resultPoint) {
        float x10 = (resultPoint.getX() * this.f19623e) + this.f19622d.left;
        float y10 = (resultPoint.getY() * this.f19623e) + this.f19622d.top;
        if (this.f19624f) {
            x10 = this.f19619a.getWidth() - x10;
        }
        return new ResultPoint(x10, y10);
    }

    public Bitmap getBitmap(int i10) {
        return getBitmap(this.f19622d, i10);
    }

    public Bitmap getBitmap(Rect rect, int i10) {
        if (rect == null) {
            rect = new Rect(0, 0, this.f19619a.getWidth(), this.f19619a.getHeight());
        } else if (isRotated()) {
            rect = new Rect(rect.top, rect.left, rect.bottom, rect.right);
        }
        YuvImage yuvImage = new YuvImage(this.f19619a.getData(), this.f19620b, this.f19619a.getWidth(), this.f19619a.getHeight(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(rect, 90, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = i10;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
        if (this.f19621c == 0) {
            return bitmapDecodeByteArray;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(this.f19621c);
        return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
    }
}
