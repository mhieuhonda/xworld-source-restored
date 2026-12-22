package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.d0;
import b2.b;

/* JADX INFO: loaded from: classes.dex */
public class TemporalNoiseQuirk implements CaptureIntentPreviewQuirk {
    public static boolean a() {
        return "Pixel 8".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean b(d0 d0Var) {
        return a() && ((Integer) d0Var.get(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }

    @Override // androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk
    public /* bridge */ /* synthetic */ boolean workaroundByCaptureIntentPreview() {
        return b.a(this);
    }
}
