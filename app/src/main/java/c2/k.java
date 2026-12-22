package c2;

import android.annotation.SuppressLint;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import z1.a;

/* JADX INFO: loaded from: classes.dex */
public class k {
    @SuppressLint({"NewApi"})
    public void toggleHDRPlus(int i10, a.C0714a c0714a) {
        if (((ImageCapturePixelHDRPlusQuirk) b2.f.get(ImageCapturePixelHDRPlusQuirk.class)) == null) {
            return;
        }
        if (i10 == 0) {
            c0714a.setCaptureRequestOption(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE);
        } else {
            if (i10 != 1) {
                return;
            }
            c0714a.setCaptureRequestOption(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE);
        }
    }
}
