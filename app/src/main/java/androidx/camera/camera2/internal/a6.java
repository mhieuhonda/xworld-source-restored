package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import androidx.camera.camera2.internal.p5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a6 extends p5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f1738a;

    public a6(List list) {
        ArrayList arrayList = new ArrayList();
        this.f1738a = arrayList;
        arrayList.addAll(list);
    }

    public static p5.c a(p5.c... cVarArr) {
        return new a6(Arrays.asList(cVarArr));
    }

    @Override // androidx.camera.camera2.internal.p5.c
    public void onActive(p5 p5Var) {
        Iterator it = this.f1738a.iterator();
        while (it.hasNext()) {
            ((p5.c) it.next()).onActive(p5Var);
        }
    }

    @Override // androidx.camera.camera2.internal.p5.c
    public void onCaptureQueueEmpty(p5 p5Var) {
        Iterator it = this.f1738a.iterator();
        while (it.hasNext()) {
            ((p5.c) it.next()).onCaptureQueueEmpty(p5Var);
        }
    }

    @Override // androidx.camera.camera2.internal.p5.c
    public void onClosed(p5 p5Var) {
        Iterator it = this.f1738a.iterator();
        while (it.hasNext()) {
            ((p5.c) it.next()).onClosed(p5Var);
        }
    }

    @Override // androidx.camera.camera2.internal.p5.c
    public void onConfigureFailed(p5 p5Var) {
        Iterator it = this.f1738a.iterator();
        while (it.hasNext()) {
            ((p5.c) it.next()).onConfigureFailed(p5Var);
        }
    }

    @Override // androidx.camera.camera2.internal.p5.c
    public void onConfigured(p5 p5Var) {
        Iterator it = this.f1738a.iterator();
        while (it.hasNext()) {
            ((p5.c) it.next()).onConfigured(p5Var);
        }
    }

    @Override // androidx.camera.camera2.internal.p5.c
    public void onReady(p5 p5Var) {
        Iterator it = this.f1738a.iterator();
        while (it.hasNext()) {
            ((p5.c) it.next()).onReady(p5Var);
        }
    }

    @Override // androidx.camera.camera2.internal.p5.c
    public void onSessionFinished(p5 p5Var) {
        Iterator it = this.f1738a.iterator();
        while (it.hasNext()) {
            ((p5.c) it.next()).onSessionFinished(p5Var);
        }
    }

    @Override // androidx.camera.camera2.internal.p5.c
    public void onSurfacePrepared(p5 p5Var, Surface surface) {
        Iterator it = this.f1738a.iterator();
        while (it.hasNext()) {
            ((p5.c) it.next()).onSurfacePrepared(p5Var, surface);
        }
    }

    public static class a extends p5.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CameraCaptureSession.StateCallback f1739a;

        public a(CameraCaptureSession.StateCallback stateCallback) {
            this.f1739a = stateCallback;
        }

        @Override // androidx.camera.camera2.internal.p5.c
        public void onActive(p5 p5Var) {
            this.f1739a.onActive(p5Var.toCameraCaptureSessionCompat().toCameraCaptureSession());
        }

        @Override // androidx.camera.camera2.internal.p5.c
        public void onCaptureQueueEmpty(p5 p5Var) {
            androidx.camera.camera2.internal.compat.e.onCaptureQueueEmpty(this.f1739a, p5Var.toCameraCaptureSessionCompat().toCameraCaptureSession());
        }

        @Override // androidx.camera.camera2.internal.p5.c
        public void onClosed(p5 p5Var) {
            this.f1739a.onClosed(p5Var.toCameraCaptureSessionCompat().toCameraCaptureSession());
        }

        @Override // androidx.camera.camera2.internal.p5.c
        public void onConfigureFailed(p5 p5Var) {
            this.f1739a.onConfigureFailed(p5Var.toCameraCaptureSessionCompat().toCameraCaptureSession());
        }

        @Override // androidx.camera.camera2.internal.p5.c
        public void onConfigured(p5 p5Var) {
            this.f1739a.onConfigured(p5Var.toCameraCaptureSessionCompat().toCameraCaptureSession());
        }

        @Override // androidx.camera.camera2.internal.p5.c
        public void onReady(p5 p5Var) {
            this.f1739a.onReady(p5Var.toCameraCaptureSessionCompat().toCameraCaptureSession());
        }

        @Override // androidx.camera.camera2.internal.p5.c
        public void onSessionFinished(p5 p5Var) {
        }

        @Override // androidx.camera.camera2.internal.p5.c
        public void onSurfacePrepared(p5 p5Var, Surface surface) {
            androidx.camera.camera2.internal.compat.b.onSurfacePrepared(this.f1739a, p5Var.toCameraCaptureSessionCompat().toCameraCaptureSession(), surface);
        }

        public a(List list) {
            this(x2.createComboCallback((List<CameraCaptureSession.StateCallback>) list));
        }
    }
}
