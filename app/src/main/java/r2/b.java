package r2;

import androidx.camera.core.impl.g1;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.z1;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public boolean isRotationOptionSupported() {
        ImageCaptureRotationOptionQuirk imageCaptureRotationOptionQuirk = (ImageCaptureRotationOptionQuirk) q2.c.get(ImageCaptureRotationOptionQuirk.class);
        return imageCaptureRotationOptionQuirk == null || imageCaptureRotationOptionQuirk.isSupported(g1.OPTION_ROTATION);
    }

    public boolean shouldUseExifOrientation(z1 z1Var) {
        return isRotationOptionSupported() && ImageUtil.isJpegFormats(z1Var.getFormat());
    }
}
