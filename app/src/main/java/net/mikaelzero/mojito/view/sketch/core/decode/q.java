package net.mikaelzero.mojito.view.sketch.core.decode;

import android.graphics.Rect;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class q {

    public static class a {

        @NonNull
        public Rect destRect;
        public int imageHeight;
        public int imageWidth;

        @NonNull
        public Rect srcRect;

        public a(int i10, int i11, @NonNull Rect rect, @NonNull Rect rect2) {
            this.imageWidth = i10;
            this.imageHeight = i11;
            this.srcRect = rect;
            this.destRect = rect2;
        }
    }

    @NonNull
    public static int[] scaleTargetSize(int i10, int i11, int i12, int i13) {
        if (i12 > i10 || i13 > i11) {
            float f10 = Math.abs(i12 - i10) < Math.abs(i13 - i11) ? i12 / i10 : i13 / i11;
            i12 = Math.round(i12 / f10);
            i13 = Math.round(i13 / f10);
        }
        return new int[]{i12, i13};
    }

    @NonNull
    public static Rect srcMappingCenterRect(int i10, int i11, int i12, int i13) {
        float f10 = i12;
        float f11 = i10 / f10;
        float f12 = i13;
        float f13 = i11 / f12;
        if (f11 >= f13) {
            f11 = f13;
        }
        int i14 = (int) (f10 * f11);
        int i15 = (int) (f12 * f11);
        int i16 = (i10 - i14) / 2;
        int i17 = (i11 - i15) / 2;
        return new Rect(i16, i17, i14 + i16, i15 + i17);
    }

    @NonNull
    public static Rect srcMappingEndRect(int i10, int i11, int i12, int i13) {
        float f10 = i12;
        float f11 = i10 / f10;
        float f12 = i13;
        float f13 = i11 / f12;
        if (f11 >= f13) {
            f11 = f13;
        }
        int i14 = (int) (f10 * f11);
        int i15 = (int) (f12 * f11);
        int i16 = i10 - i14;
        int i17 = i11 - i15;
        return new Rect(i16, i17, i14 + i16, i15 + i17);
    }

    @NonNull
    public static Rect srcMappingStartRect(int i10, int i11, int i12, int i13) {
        float f10 = i12;
        float f11 = i10 / f10;
        float f12 = i13;
        float f13 = i11 / f12;
        if (f11 >= f13) {
            f11 = f13;
        }
        return new Rect(0, 0, (int) (f10 * f11), (int) (f12 * f11));
    }

    @NonNull
    public static Rect srcMatrixRect(int i10, int i11, int i12, int i13) {
        if (i10 > i12 && i11 > i13) {
            return new Rect(0, 0, i12, i13);
        }
        float f10 = i12 - i10 > i13 - i11 ? i12 / i10 : i13 / i11;
        return new Rect(0, 0, (int) (i12 / f10), (int) (i13 / f10));
    }

    @NonNull
    public a calculator(int i10, int i11, int i12, int i13, ImageView.ScaleType scaleType, boolean z10) {
        if (i10 == i12 && i11 == i13) {
            return new a(i10, i11, new Rect(0, 0, i10, i11), new Rect(0, 0, i10, i11));
        }
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (!z10) {
            int[] iArrScaleTargetSize = scaleTargetSize(i10, i11, i12, i13);
            int i14 = iArrScaleTargetSize[0];
            i13 = iArrScaleTargetSize[1];
            i12 = i14;
        }
        return new a(i12, i13, (scaleType == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.CENTER_CROP || scaleType == ImageView.ScaleType.CENTER_INSIDE) ? srcMappingCenterRect(i10, i11, i12, i13) : scaleType == ImageView.ScaleType.FIT_START ? srcMappingStartRect(i10, i11, i12, i13) : scaleType == ImageView.ScaleType.FIT_CENTER ? srcMappingCenterRect(i10, i11, i12, i13) : scaleType == ImageView.ScaleType.FIT_END ? srcMappingEndRect(i10, i11, i12, i13) : scaleType == ImageView.ScaleType.FIT_XY ? new Rect(0, 0, i10, i11) : scaleType == ImageView.ScaleType.MATRIX ? srcMatrixRect(i10, i11, i12, i13) : srcMappingCenterRect(i10, i11, i12, i13), new Rect(0, 0, i12, i13));
    }

    @NonNull
    public String toString() {
        return "ResizeCalculator";
    }
}
