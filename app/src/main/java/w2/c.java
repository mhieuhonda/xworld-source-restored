package w2;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.SessionConfiguration;
import w2.e;

/* JADX INFO: loaded from: classes.dex */
public class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraDevice.CameraDeviceSetup f47318a;

    public c(CameraManager cameraManager, String str) {
        this.f47318a = cameraManager.getCameraDeviceSetup(str);
    }

    public static long getBuildTimeEpochMillis() {
        String property = System.getProperty("ro.build.date.utc");
        if (property == null) {
            return 0L;
        }
        try {
            return Long.parseLong(property) * 1000;
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    @Override // w2.e
    public e.a isSessionConfigurationSupported(SessionConfiguration sessionConfiguration) throws CameraAccessException {
        return new e.a(this.f47318a.isSessionConfigurationSupported(sessionConfiguration) ? 1 : 2, 2, getBuildTimeEpochMillis());
    }

    @Override // w2.e
    public e.a isSessionConfigurationSupportedLegacy(h hVar) {
        throw new IllegalStateException("This device supports CameraDeviceSetup. Please use Camera2 SessionConfiguration for querying instead.");
    }
}
