package k2;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.b2;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.w2;
import androidx.camera.core.z1;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class z implements androidx.camera.core.processing.b0 {
    @Override // androidx.camera.core.processing.b0
    public Bitmap apply(androidx.camera.core.processing.c0 c0Var) throws Throwable {
        w2 w2Var;
        Bitmap bitmapRotateBitmap;
        w2 w2Var2 = null;
        try {
            try {
                int format = c0Var.getFormat();
                if (format == 35) {
                    z1 z1Var = (z1) c0Var.getData();
                    boolean z10 = c0Var.getRotationDegrees() % 180 != 0;
                    w2Var = new w2(b2.createIsolatedReader(z10 ? z1Var.getHeight() : z1Var.getWidth(), z10 ? z1Var.getWidth() : z1Var.getHeight(), 1, 2));
                    try {
                        z1 z1VarConvertYUVToRGB = ImageProcessingUtil.convertYUVToRGB(z1Var, w2Var, ByteBuffer.allocateDirect(z1Var.getWidth() * z1Var.getHeight() * 4), c0Var.getRotationDegrees(), false);
                        z1Var.close();
                        if (z1VarConvertYUVToRGB == null) {
                            throw new ImageCaptureException(0, "Can't covert YUV to RGB", null);
                        }
                        bitmapRotateBitmap = ImageUtil.createBitmapFromImageProxy(z1VarConvertYUVToRGB);
                        z1VarConvertYUVToRGB.close();
                    } catch (UnsupportedOperationException e10) {
                        e = e10;
                        throw new ImageCaptureException(0, "Can't convert " + (c0Var.getFormat() == 35 ? "YUV" : "JPEG") + " to bitmap", e);
                    } catch (Throwable th2) {
                        th = th2;
                        w2Var2 = w2Var;
                        if (w2Var2 != null) {
                            w2Var2.close();
                        }
                        throw th;
                    }
                } else {
                    if (format != 256 && format != 4101) {
                        throw new IllegalArgumentException("Invalid postview image format : " + c0Var.getFormat());
                    }
                    z1 z1Var2 = (z1) c0Var.getData();
                    Bitmap bitmapCreateBitmapFromImageProxy = ImageUtil.createBitmapFromImageProxy(z1Var2);
                    z1Var2.close();
                    w2Var = null;
                    bitmapRotateBitmap = ImageUtil.rotateBitmap(bitmapCreateBitmapFromImageProxy, c0Var.getRotationDegrees());
                }
                if (w2Var != null) {
                    w2Var.close();
                }
                return bitmapRotateBitmap;
            } catch (UnsupportedOperationException e11) {
                e = e11;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
