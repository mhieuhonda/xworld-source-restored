package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.h;
import androidx.camera.camera2.internal.compat.m0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class k0 extends j0 {
    public k0(CameraDevice cameraDevice, Object obj) {
        super(cameraDevice, obj);
    }

    public static k0 f(CameraDevice cameraDevice, Handler handler) {
        return new k0(cameraDevice, new m0.a(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.j0, androidx.camera.camera2.internal.compat.m0, androidx.camera.camera2.internal.compat.e0.a
    public void createCaptureSession(a2.q qVar) throws CameraAccessExceptionCompat {
        m0.b(this.f1823a, qVar);
        h.c cVar = new h.c(qVar.getExecutor(), qVar.getStateCallback());
        List<a2.j> outputConfigurations = qVar.getOutputConfigurations();
        Handler handler = ((m0.a) androidx.core.util.i.checkNotNull((m0.a) this.f1824b)).f1825a;
        a2.i inputConfiguration = qVar.getInputConfiguration();
        try {
            if (inputConfiguration != null) {
                InputConfiguration inputConfiguration2 = (InputConfiguration) inputConfiguration.unwrap();
                androidx.core.util.i.checkNotNull(inputConfiguration2);
                this.f1823a.createReprocessableCaptureSessionByConfigurations(inputConfiguration2, a2.q.transformFromCompat(outputConfigurations), cVar, handler);
            } else if (qVar.getSessionType() == 1) {
                this.f1823a.createConstrainedHighSpeedCaptureSession(m0.d(outputConfigurations), cVar, handler);
            } else {
                this.f1823a.createCaptureSessionByOutputConfigurations(a2.q.transformFromCompat(outputConfigurations), cVar, handler);
            }
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e10);
        }
    }
}
