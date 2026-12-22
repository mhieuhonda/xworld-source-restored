package p2;

import android.hardware.Camera;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static boolean a() {
        if (Camera.getNumberOfCameras() < 1) {
            return false;
        }
        try {
            Camera.getCameraInfo(0, new Camera.CameraInfo());
            return !r0.canDisableShutterSound;
        } catch (RuntimeException unused) {
            return false;
        }
    }
}
