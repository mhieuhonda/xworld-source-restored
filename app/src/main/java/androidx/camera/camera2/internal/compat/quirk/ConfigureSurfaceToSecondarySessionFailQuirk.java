package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.camera2.internal.compat.d0;
import androidx.camera.core.impl.c3;

/* JADX INFO: loaded from: classes.dex */
public class ConfigureSurfaceToSecondarySessionFailQuirk implements c3 {
    public static boolean a(d0 d0Var) {
        Integer num = (Integer) d0Var.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }
}
