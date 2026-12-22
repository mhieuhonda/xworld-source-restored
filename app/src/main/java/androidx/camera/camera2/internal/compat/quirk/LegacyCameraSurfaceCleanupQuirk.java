package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.d0;
import androidx.camera.core.impl.c3;

/* JADX INFO: loaded from: classes.dex */
public class LegacyCameraSurfaceCleanupQuirk implements c3 {
    public static boolean a(d0 d0Var) {
        Integer num = (Integer) d0Var.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    public static boolean b(d0 d0Var) {
        int i10 = Build.VERSION.SDK_INT;
        return i10 > 23 && i10 < 29 && a(d0Var);
    }
}
