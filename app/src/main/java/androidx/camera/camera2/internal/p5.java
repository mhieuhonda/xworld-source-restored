package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public interface p5 {

    public interface a {
        a2.q createSessionConfigurationCompat(int i10, List<a2.j> list, c cVar);

        Executor getExecutor();

        ListenableFuture<Void> openCaptureSession(CameraDevice cameraDevice, a2.q qVar, List<DeferrableSurface> list);

        ListenableFuture<List<Surface>> startWithDeferrableSurface(List<DeferrableSurface> list, long j10);

        boolean stop();
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Executor f2159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ScheduledExecutorService f2160b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Handler f2161c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final s3 f2162d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final androidx.camera.core.impl.g3 f2163e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final androidx.camera.core.impl.g3 f2164f;

        public b(Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler, s3 s3Var, androidx.camera.core.impl.g3 g3Var, androidx.camera.core.impl.g3 g3Var2) {
            this.f2159a = executor;
            this.f2160b = scheduledExecutorService;
            this.f2161c = handler;
            this.f2162d = s3Var;
            this.f2163e = g3Var;
            this.f2164f = g3Var2;
        }

        public a a() {
            return new z5(this.f2163e, this.f2164f, this.f2162d, this.f2159a, this.f2160b, this.f2161c);
        }
    }

    public static abstract class c {
        public void onActive(p5 p5Var) {
        }

        public void onCaptureQueueEmpty(p5 p5Var) {
        }

        public void onClosed(p5 p5Var) {
        }

        public void onConfigureFailed(p5 p5Var) {
        }

        public void onConfigured(p5 p5Var) {
        }

        public void onReady(p5 p5Var) {
        }

        public void onSessionFinished(p5 p5Var) {
        }

        public void onSurfacePrepared(p5 p5Var, Surface surface) {
        }
    }

    void abortCaptures() throws CameraAccessException;

    int captureBurstRequests(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int captureBurstRequests(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int captureSingleRequest(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int captureSingleRequest(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    void close();

    List<CaptureRequest> createHighSpeedRequestList(CaptureRequest captureRequest) throws CameraAccessException;

    void finishClose();

    CameraDevice getDevice();

    Surface getInputSurface();

    ListenableFuture<Void> getOpeningBlocker();

    c getStateCallback();

    void onCameraDeviceError(int i10);

    int setRepeatingBurstRequests(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int setRepeatingBurstRequests(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int setSingleRepeatingRequest(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int setSingleRepeatingRequest(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    void stopRepeating() throws CameraAccessException;

    androidx.camera.camera2.internal.compat.h toCameraCaptureSessionCompat();
}
