package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.h;
import androidx.camera.camera2.internal.compat.m0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class j0 extends m0 {
    public j0(CameraDevice cameraDevice, Object obj) {
        super(cameraDevice, obj);
    }

    public static j0 e(CameraDevice cameraDevice, Handler handler) {
        return new j0(cameraDevice, new m0.a(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.m0, androidx.camera.camera2.internal.compat.e0.a
    public void createCaptureSession(a2.q qVar) throws CameraAccessExceptionCompat {
        m0.b(this.f1823a, qVar);
        h.c cVar = new h.c(qVar.getExecutor(), qVar.getStateCallback());
        List<Surface> listD = m0.d(qVar.getOutputConfigurations());
        Handler handler = ((m0.a) androidx.core.util.i.checkNotNull((m0.a) this.f1824b)).f1825a;
        a2.i inputConfiguration = qVar.getInputConfiguration();
        try {
            if (inputConfiguration != null) {
                InputConfiguration inputConfiguration2 = (InputConfiguration) inputConfiguration.unwrap();
                androidx.core.util.i.checkNotNull(inputConfiguration2);
                this.f1823a.createReprocessableCaptureSession(inputConfiguration2, listD, cVar, handler);
            } else if (qVar.getSessionType() == 1) {
                this.f1823a.createConstrainedHighSpeedCaptureSession(listD, cVar, handler);
            } else {
                c(this.f1823a, listD, cVar, handler);
            }
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e10);
        }
    }
}
