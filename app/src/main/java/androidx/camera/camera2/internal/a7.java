package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;

/* JADX INFO: loaded from: classes.dex */
public abstract class a7 {
    public static boolean isCapabilitySupported(androidx.camera.camera2.internal.compat.d0 d0Var, int i10) {
        int[] iArr = (int[]) d0Var.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
        }
        return false;
    }
}
