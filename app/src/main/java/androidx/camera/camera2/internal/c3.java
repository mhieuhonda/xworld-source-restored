package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;

/* JADX INFO: loaded from: classes.dex */
public abstract class c3 {
    public static CameraUnavailableException createFrom(CameraAccessExceptionCompat cameraAccessExceptionCompat) {
        int reason = cameraAccessExceptionCompat.getReason();
        int i10 = 1;
        if (reason != 1) {
            i10 = 2;
            if (reason != 2) {
                i10 = 3;
                if (reason != 3) {
                    i10 = 4;
                    if (reason != 4) {
                        i10 = 5;
                        if (reason != 5) {
                            i10 = reason != 10001 ? 0 : 6;
                        }
                    }
                }
            }
        }
        return new CameraUnavailableException(i10, cameraAccessExceptionCompat);
    }
}
