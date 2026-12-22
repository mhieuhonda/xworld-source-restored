package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.util.ArrayMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f1843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f1844b = new ArrayMap(4);

    public static final class a extends CameraManager.AvailabilityCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Executor f1845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CameraManager.AvailabilityCallback f1846b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f1847c = new Object();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1848d = false;

        public a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
            this.f1845a = executor;
            this.f1846b = availabilityCallback;
        }

        public void d() {
            synchronized (this.f1847c) {
                this.f1848d = true;
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAccessPrioritiesChanged() {
            synchronized (this.f1847c) {
                try {
                    if (!this.f1848d) {
                        this.f1845a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.o0
                            @Override // java.lang.Runnable
                            public final void run() {
                                g.onCameraAccessPrioritiesChanged(this.f1836a.f1846b);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(final String str) {
            synchronized (this.f1847c) {
                try {
                    if (!this.f1848d) {
                        this.f1845a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.n0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f1831a.f1846b.onCameraAvailable(str);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(final String str) {
            synchronized (this.f1847c) {
                try {
                    if (!this.f1848d) {
                        this.f1845a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.p0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f1839a.f1846b.onCameraUnavailable(str);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public interface b {
        CameraCharacteristics getCameraCharacteristics(String str) throws CameraAccessExceptionCompat;

        String[] getCameraIdList() throws CameraAccessExceptionCompat;

        CameraManager getCameraManager();

        Set<Set<String>> getConcurrentCameraIds() throws CameraAccessExceptionCompat;

        void openCamera(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat;

        void registerAvailabilityCallback(Executor executor, CameraManager.AvailabilityCallback availabilityCallback);

        void unregisterAvailabilityCallback(CameraManager.AvailabilityCallback availabilityCallback);
    }

    public q0(b bVar) {
        this.f1843a = bVar;
    }

    public static q0 from(Context context) {
        return from(context, androidx.camera.core.impl.utils.n.getInstance());
    }

    public d0 getCameraCharacteristicsCompat(String str) throws CameraAccessExceptionCompat {
        d0 cameraCharacteristicsCompat;
        synchronized (this.f1844b) {
            cameraCharacteristicsCompat = (d0) this.f1844b.get(str);
            if (cameraCharacteristicsCompat == null) {
                try {
                    cameraCharacteristicsCompat = d0.toCameraCharacteristicsCompat(this.f1843a.getCameraCharacteristics(str), str);
                    this.f1844b.put(str, cameraCharacteristicsCompat);
                } catch (AssertionError e10) {
                    throw new CameraAccessExceptionCompat(10002, e10.getMessage(), e10);
                }
            }
        }
        return cameraCharacteristicsCompat;
    }

    public String[] getCameraIdList() throws CameraAccessExceptionCompat {
        return this.f1843a.getCameraIdList();
    }

    public Set<Set<String>> getConcurrentCameraIds() throws CameraAccessExceptionCompat {
        return this.f1843a.getConcurrentCameraIds();
    }

    public void openCamera(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat {
        this.f1843a.openCamera(str, executor, stateCallback);
    }

    public void registerAvailabilityCallback(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f1843a.registerAvailabilityCallback(executor, availabilityCallback);
    }

    public void unregisterAvailabilityCallback(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f1843a.unregisterAvailabilityCallback(availabilityCallback);
    }

    public CameraManager unwrap() {
        return this.f1843a.getCameraManager();
    }

    public static q0 from(Context context, Handler handler) {
        return new q0(r0.a(context, handler));
    }

    public static q0 from(b bVar) {
        return new q0(bVar);
    }
}
