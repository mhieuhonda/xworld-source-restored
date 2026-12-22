package k2;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.q1;
import androidx.camera.core.z1;

/* JADX INFO: loaded from: classes.dex */
public interface z0 {
    boolean isAborted();

    void onCaptureFailure(ImageCaptureException imageCaptureException);

    void onCaptureProcessProgressed(int i10);

    void onCaptureStarted();

    void onFinalResult(q1.h hVar);

    void onFinalResult(z1 z1Var);

    void onImageCaptured();

    void onPostviewBitmapAvailable(Bitmap bitmap);

    void onProcessFailure(ImageCaptureException imageCaptureException);
}
