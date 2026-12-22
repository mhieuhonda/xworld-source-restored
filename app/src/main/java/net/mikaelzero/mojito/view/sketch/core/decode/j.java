package net.mikaelzero.mojito.view.sketch.core.decode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class j {
    public static final int PAINT_FLAGS = 6;

    public static int getExifOrientationDegrees(int i10) {
        switch (i10) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    public static int getExifOrientationTranslation(int i10) {
        return (i10 == 2 || i10 == 7 || i10 == 4 || i10 == 5) ? -1 : 1;
    }

    public static void initializeMatrixForExifRotation(int i10, Matrix matrix) {
        switch (i10) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f);
                break;
            case 4:
                matrix.setRotate(180.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                break;
            case 7:
                matrix.setRotate(270.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.setRotate(270.0f);
                break;
        }
    }

    @NonNull
    public static String toName(int i10) {
        switch (i10) {
            case 0:
                return "UNDEFINED";
            case 1:
                return "NORMAL";
            case 2:
                return "FLIP_HORIZONTAL";
            case 3:
                return "ROTATE_180";
            case 4:
                return "FLIP_VERTICAL";
            case 5:
                return "TRANSPOSE";
            case 6:
                return "ROTATE_90";
            case 7:
                return "TRANSVERSE";
            case 8:
                return "ROTATE_270";
            default:
                return String.valueOf(i10);
        }
    }

    public boolean hasRotate(int i10) {
        return (i10 == 0 || i10 == 1) ? false : true;
    }

    public int readExifOrientation(@NonNull InputStream inputStream) throws IOException {
        return new o5.a(inputStream).getAttributeInt(o5.a.TAG_ORIENTATION, 0);
    }

    public void reverseRotate(@NonNull Rect rect, int i10, int i11, int i12) {
        if (hasRotate(i12)) {
            int exifOrientationDegrees = 360 - getExifOrientationDegrees(i12);
            if (exifOrientationDegrees == 90) {
                int i13 = rect.top;
                rect.top = rect.left;
                rect.left = i11 - rect.bottom;
                rect.bottom = rect.right;
                rect.right = i11 - i13;
                return;
            }
            if (exifOrientationDegrees == 180) {
                int i14 = rect.left;
                int i15 = rect.top;
                rect.left = i10 - rect.right;
                rect.right = i10 - i14;
                rect.top = i11 - rect.bottom;
                rect.bottom = i11 - i15;
                return;
            }
            if (exifOrientationDegrees == 270) {
                int i16 = rect.left;
                rect.left = rect.top;
                rect.top = i10 - rect.right;
                rect.right = rect.bottom;
                rect.bottom = i10 - i16;
            }
        }
    }

    public Bitmap rotate(@NonNull Bitmap bitmap, int i10, @NonNull od.a aVar) {
        Bitmap.Config config;
        if (!hasRotate(i10)) {
            return null;
        }
        Matrix matrix = new Matrix();
        initializeMatrixForExifRotation(i10, matrix);
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        int iWidth = (int) rectF.width();
        int iHeight = (int) rectF.height();
        int exifOrientationDegrees = getExifOrientationDegrees(i10);
        Bitmap.Config config2 = bitmap.getConfig();
        if (exifOrientationDegrees % 90 != 0 && config2 != (config = Bitmap.Config.ARGB_8888)) {
            config2 = config;
        }
        Bitmap orMake = aVar.getOrMake(iWidth, iHeight, config2);
        matrix.postTranslate(-rectF.left, -rectF.top);
        new Canvas(orMake).drawBitmap(bitmap, matrix, new Paint(6));
        return orMake;
    }

    public void rotateSize(@NonNull g gVar, int i10) {
        if (hasRotate(i10)) {
            Matrix matrix = new Matrix();
            initializeMatrixForExifRotation(i10, matrix);
            RectF rectF = new RectF(0.0f, 0.0f, gVar.getWidth(), gVar.getHeight());
            matrix.mapRect(rectF);
            gVar.a((int) rectF.width(), (int) rectF.height());
        }
    }

    public boolean support(String str) {
        return ImageType.JPEG.getMimeType().equalsIgnoreCase(str);
    }

    @NonNull
    public String toString() {
        return "ImageOrientationCorrector";
    }

    public int readExifOrientation(String str, @NonNull InputStream inputStream) throws IOException {
        if (support(str)) {
            return readExifOrientation(inputStream);
        }
        return 0;
    }

    public int readExifOrientation(String str, @NonNull qd.d dVar) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = dVar.getInputStream();
                return readExifOrientation(inputStream);
            } catch (IOException e10) {
                e10.printStackTrace();
                yd.f.close(inputStream);
                return 0;
            }
        } finally {
            yd.f.close(inputStream);
        }
    }

    public void rotateSize(@NonNull BitmapFactory.Options options, int i10) {
        if (hasRotate(i10)) {
            Matrix matrix = new Matrix();
            initializeMatrixForExifRotation(i10, matrix);
            RectF rectF = new RectF(0.0f, 0.0f, options.outWidth, options.outHeight);
            matrix.mapRect(rectF);
            options.outWidth = (int) rectF.width();
            options.outHeight = (int) rectF.height();
        }
    }

    public void rotateSize(@NonNull Point point, int i10) {
        if (hasRotate(i10)) {
            Matrix matrix = new Matrix();
            initializeMatrixForExifRotation(i10, matrix);
            RectF rectF = new RectF(0.0f, 0.0f, point.x, point.y);
            matrix.mapRect(rectF);
            point.x = (int) rectF.width();
            point.y = (int) rectF.height();
        }
    }
}
