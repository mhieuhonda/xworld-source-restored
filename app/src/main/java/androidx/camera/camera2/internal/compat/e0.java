package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {
    public static final int SESSION_OPERATION_MODE_CONSTRAINED_HIGH_SPEED = 1;
    public static final int SESSION_OPERATION_MODE_NORMAL = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f1785a;

    public interface a {
        void createCaptureSession(a2.q qVar) throws CameraAccessExceptionCompat;

        CameraDevice unwrap();
    }

    public static final class b extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CameraDevice.StateCallback f1786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Executor f1787b;

        public b(Executor executor, CameraDevice.StateCallback stateCallback) {
            this.f1787b = executor;
            this.f1786a = stateCallback;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(final CameraDevice cameraDevice) {
            this.f1787b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.f0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1788a.f1786a.onClosed(cameraDevice);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(final CameraDevice cameraDevice) {
            this.f1787b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.h0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1798a.f1786a.onDisconnected(cameraDevice);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(final CameraDevice cameraDevice, final int i10) {
            this.f1787b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.g0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1790a.f1786a.onError(cameraDevice, i10);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(final CameraDevice cameraDevice) {
            this.f1787b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.i0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1805a.f1786a.onOpened(cameraDevice);
                }
            });
        }
    }

    public e0(CameraDevice cameraDevice, Handler handler) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            this.f1785a = new l0(cameraDevice);
        } else if (i10 >= 24) {
            this.f1785a = k0.f(cameraDevice, handler);
        } else {
            this.f1785a = j0.e(cameraDevice, handler);
        }
    }

    public static e0 toCameraDeviceCompat(CameraDevice cameraDevice) {
        return toCameraDeviceCompat(cameraDevice, androidx.camera.core.impl.utils.n.getInstance());
    }

    public void createCaptureSession(a2.q qVar) throws CameraAccessExceptionCompat {
        this.f1785a.createCaptureSession(qVar);
    }

    public CameraDevice toCameraDevice() {
        return this.f1785a.unwrap();
    }

    public static e0 toCameraDeviceCompat(CameraDevice cameraDevice, Handler handler) {
        return new e0(cameraDevice, handler);
    }
}
