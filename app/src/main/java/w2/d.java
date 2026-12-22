package w2;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;

/* JADX INFO: loaded from: classes.dex */
public class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraManager f47319a;

    public d(Context context) {
        this.f47319a = (CameraManager) context.getSystemService(CameraManager.class);
    }

    @Override // w2.g
    public e getCameraDeviceSetupCompat(String str) throws CameraAccessException {
        return new c(this.f47319a, str);
    }
}
