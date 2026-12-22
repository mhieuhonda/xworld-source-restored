package c2;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.core.impl.g3;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static boolean shouldCloseCamera(g3 g3Var) {
        return g3Var.contains(LegacyCameraOutputConfigNullPointerQuirk.class) || g3Var.contains(CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk.class);
    }
}
