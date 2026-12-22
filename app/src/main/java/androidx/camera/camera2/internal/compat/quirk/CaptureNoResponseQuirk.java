package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.d0;
import androidx.camera.core.impl.c3;

/* JADX INFO: loaded from: classes.dex */
public class CaptureNoResponseQuirk implements c3 {
    public static boolean a(d0 d0Var) {
        String str = Build.HARDWARE;
        return ("samsungexynos7420".equalsIgnoreCase(str) || "universal7420".equalsIgnoreCase(str)) && ((Integer) d0Var.get(CameraCharacteristics.LENS_FACING)).intValue() == 1;
    }
}
