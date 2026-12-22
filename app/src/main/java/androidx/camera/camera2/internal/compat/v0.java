package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.e0;
import androidx.camera.camera2.internal.compat.q0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class v0 implements q0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraManager f1889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1890b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map f1891a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Handler f1892b;

        public a(Handler handler) {
            this.f1892b = handler;
        }
    }

    public v0(Context context, Object obj) {
        this.f1889a = (CameraManager) context.getSystemService("camera");
        this.f1890b = obj;
    }

    public static v0 a(Context context, Handler handler) {
        return new v0(context, new a(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.q0.b
    public CameraCharacteristics getCameraCharacteristics(String str) throws CameraAccessExceptionCompat {
        try {
            return this.f1889a.getCameraCharacteristics(str);
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e10);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.q0.b
    public String[] getCameraIdList() throws CameraAccessExceptionCompat {
        try {
            return this.f1889a.getCameraIdList();
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e10);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.q0.b
    public CameraManager getCameraManager() {
        return this.f1889a;
    }

    @Override // androidx.camera.camera2.internal.compat.q0.b
    public Set<Set<String>> getConcurrentCameraIds() throws CameraAccessExceptionCompat {
        return Collections.EMPTY_SET;
    }

    @Override // androidx.camera.camera2.internal.compat.q0.b
    public void openCamera(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat {
        androidx.core.util.i.checkNotNull(executor);
        androidx.core.util.i.checkNotNull(stateCallback);
        try {
            this.f1889a.openCamera(str, new e0.b(executor, stateCallback), ((a) this.f1890b).f1892b);
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e10);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.q0.b
    public void registerAvailabilityCallback(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        q0.a aVar;
        if (executor == null) {
            throw new IllegalArgumentException("executor was null");
        }
        a aVar2 = (a) this.f1890b;
        if (availabilityCallback != null) {
            synchronized (aVar2.f1891a) {
                try {
                    aVar = (q0.a) aVar2.f1891a.get(availabilityCallback);
                    if (aVar == null) {
                        aVar = new q0.a(executor, availabilityCallback);
                        aVar2.f1891a.put(availabilityCallback, aVar);
                    }
                } finally {
                }
            }
        } else {
            aVar = null;
        }
        this.f1889a.registerAvailabilityCallback(aVar, aVar2.f1892b);
    }

    @Override // androidx.camera.camera2.internal.compat.q0.b
    public void unregisterAvailabilityCallback(CameraManager.AvailabilityCallback availabilityCallback) {
        q0.a aVar;
        if (availabilityCallback != null) {
            a aVar2 = (a) this.f1890b;
            synchronized (aVar2.f1891a) {
                aVar = (q0.a) aVar2.f1891a.remove(availabilityCallback);
            }
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.d();
        }
        this.f1889a.unregisterAvailabilityCallback(aVar);
    }
}
