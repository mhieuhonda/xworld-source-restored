package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.camera2.internal.compat.d0;
import androidx.camera.core.impl.c3;

/* JADX INFO: loaded from: classes.dex */
public class CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk implements c3 {
    public static boolean a(d0 d0Var) {
        return b(d0Var);
    }

    public static boolean b(d0 d0Var) {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e20".equalsIgnoreCase(Build.MODEL) && d0Var.getCameraId().equals("1");
    }
}
