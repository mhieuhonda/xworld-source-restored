package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.h;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class x implements h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraCaptureSession f1898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1899b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f1900a;

        public a(Handler handler) {
            this.f1900a = handler;
        }
    }

    public x(CameraCaptureSession cameraCaptureSession, Object obj) {
        this.f1898a = (CameraCaptureSession) androidx.core.util.i.checkNotNull(cameraCaptureSession);
        this.f1899b = obj;
    }

    public static h.a a(CameraCaptureSession cameraCaptureSession, Handler handler) {
        return new x(cameraCaptureSession, new a(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.h.a
    public int captureBurstRequests(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f1898a.captureBurst(list, new h.b(executor, captureCallback), ((a) this.f1899b).f1900a);
    }

    @Override // androidx.camera.camera2.internal.compat.h.a
    public int captureSingleRequest(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f1898a.capture(captureRequest, new h.b(executor, captureCallback), ((a) this.f1899b).f1900a);
    }

    @Override // androidx.camera.camera2.internal.compat.h.a
    public int setRepeatingBurstRequests(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f1898a.setRepeatingBurst(list, new h.b(executor, captureCallback), ((a) this.f1899b).f1900a);
    }

    @Override // androidx.camera.camera2.internal.compat.h.a
    public int setSingleRepeatingRequest(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f1898a.setRepeatingRequest(captureRequest, new h.b(executor, captureCallback), ((a) this.f1899b).f1900a);
    }

    @Override // androidx.camera.camera2.internal.compat.h.a
    public CameraCaptureSession unwrap() {
        return this.f1898a;
    }
}
