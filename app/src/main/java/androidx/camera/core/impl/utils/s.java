package androidx.camera.core.impl.utils;

import android.opengl.Matrix;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f2978a = new float[16];

    public static void a(float[] fArr, float f10, float f11) {
        Matrix.translateM(fArr, 0, -f10, -f11, 0.0f);
    }

    public static void b(float[] fArr, float f10, float f11) {
        Matrix.translateM(fArr, 0, f10, f11, 0.0f);
    }

    public static void postRotate(float[] fArr, float f10, float f11, float f12) throws Throwable {
        float[] fArr2 = f2978a;
        synchronized (fArr2) {
            try {
                Matrix.setIdentityM(fArr2, 0);
                b(fArr2, f11, f12);
                Matrix.rotateM(fArr2, 0, f10, 0.0f, 0.0f, 1.0f);
                a(fArr2, f11, f12);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
            } catch (Throwable th3) {
                th = th3;
                fArr2 = fArr2;
                Throwable th4 = th;
                throw th4;
            }
        }
    }

    public static void preRotate(float[] fArr, float f10, float f11, float f12) {
        b(fArr, f11, f12);
        Matrix.rotateM(fArr, 0, f10, 0.0f, 0.0f, 1.0f);
        a(fArr, f11, f12);
    }

    public static void preVerticalFlip(float[] fArr, float f10) {
        b(fArr, 0.0f, f10);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        a(fArr, 0.0f, f10);
    }

    public static void setRotate(float[] fArr, float f10, float f11, float f12) {
        Matrix.setIdentityM(fArr, 0);
        preRotate(fArr, f10, f11, f12);
    }

    public static String toString(float[] fArr, int i10) {
        return String.format(Locale.US, "Matrix:\n%2.1f %2.1f %2.1f %2.1f\n%2.1f %2.1f %2.1f %2.1f\n%2.1f %2.1f %2.1f %2.1f\n%2.1f %2.1f %2.1f %2.1f", Float.valueOf(fArr[i10]), Float.valueOf(fArr[i10 + 4]), Float.valueOf(fArr[i10 + 8]), Float.valueOf(fArr[i10 + 12]), Float.valueOf(fArr[i10 + 1]), Float.valueOf(fArr[i10 + 5]), Float.valueOf(fArr[i10 + 9]), Float.valueOf(fArr[i10 + 13]), Float.valueOf(fArr[i10 + 2]), Float.valueOf(fArr[i10 + 6]), Float.valueOf(fArr[i10 + 10]), Float.valueOf(fArr[i10 + 14]), Float.valueOf(fArr[i10 + 3]), Float.valueOf(fArr[i10 + 7]), Float.valueOf(fArr[i10 + 11]), Float.valueOf(fArr[i10 + 15]));
    }
}
