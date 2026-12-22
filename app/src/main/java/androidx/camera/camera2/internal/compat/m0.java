package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.e0;
import androidx.camera.camera2.internal.compat.h;
import androidx.camera.core.e2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 implements e0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraDevice f1823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1824b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f1825a;

        public a(Handler handler) {
            this.f1825a = handler;
        }
    }

    public m0(CameraDevice cameraDevice, Object obj) {
        this.f1823a = (CameraDevice) androidx.core.util.i.checkNotNull(cameraDevice);
        this.f1824b = obj;
    }

    public static void a(CameraDevice cameraDevice, List list) {
        String id2 = cameraDevice.getId();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String physicalCameraId = ((a2.j) it.next()).getPhysicalCameraId();
            if (physicalCameraId != null && !physicalCameraId.isEmpty()) {
                e2.w("CameraDeviceCompat", "Camera " + id2 + ": Camera doesn't support physicalCameraId " + physicalCameraId + ". Ignoring.");
            }
        }
    }

    public static void b(CameraDevice cameraDevice, a2.q qVar) {
        androidx.core.util.i.checkNotNull(cameraDevice);
        androidx.core.util.i.checkNotNull(qVar);
        androidx.core.util.i.checkNotNull(qVar.getStateCallback());
        List<a2.j> outputConfigurations = qVar.getOutputConfigurations();
        if (outputConfigurations == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        }
        if (qVar.getExecutor() == null) {
            throw new IllegalArgumentException("Invalid executor");
        }
        a(cameraDevice, outputConfigurations);
    }

    public static List d(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((a2.j) it.next()).getSurface());
        }
        return arrayList;
    }

    public void c(CameraDevice cameraDevice, List list, CameraCaptureSession.StateCallback stateCallback, Handler handler) {
        try {
            cameraDevice.createCaptureSession(list, stateCallback, handler);
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e10);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.e0.a
    public void createCaptureSession(a2.q qVar) throws CameraAccessExceptionCompat {
        b(this.f1823a, qVar);
        if (qVar.getInputConfiguration() != null) {
            throw new IllegalArgumentException("Reprocessing sessions not supported until API 23");
        }
        if (qVar.getSessionType() == 1) {
            throw new IllegalArgumentException("High speed capture sessions not supported until API 23");
        }
        h.c cVar = new h.c(qVar.getExecutor(), qVar.getStateCallback());
        c(this.f1823a, d(qVar.getOutputConfigurations()), cVar, ((a) this.f1824b).f1825a);
    }

    @Override // androidx.camera.camera2.internal.compat.e0.a
    public CameraDevice unwrap() {
        return this.f1823a;
    }
}
