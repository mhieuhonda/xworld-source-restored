package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Looper;
import android.util.Range;
import androidx.camera.camera2.internal.a0;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import z1.a;

/* JADX INFO: loaded from: classes.dex */
public final class s6 {
    public static final float DEFAULT_ZOOM_RATIO = 1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f2242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f2243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t6 f2244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.k0 f2245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f2246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2247f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a0.c f2248g = new a();

    public class a implements a0.c {
        public a() {
        }

        @Override // androidx.camera.camera2.internal.a0.c
        public boolean onCaptureResult(TotalCaptureResult totalCaptureResult) {
            s6.this.f2246e.onCaptureResult(totalCaptureResult);
            return false;
        }
    }

    public interface b {
        void addRequestOption(a.C0714a c0714a);

        Rect getCropSensorRegion();

        float getMaxZoom();

        float getMinZoom();

        void onCaptureResult(TotalCaptureResult totalCaptureResult);

        void resetZoom();

        void setZoomRatio(float f10, CallbackToFutureAdapter.a aVar);
    }

    public s6(a0 a0Var, androidx.camera.camera2.internal.compat.d0 d0Var, Executor executor) {
        this.f2242a = a0Var;
        this.f2243b = executor;
        b bVarF = f(d0Var);
        this.f2246e = bVarF;
        t6 t6Var = new t6(bVarF.getMaxZoom(), bVarF.getMinZoom());
        this.f2244c = t6Var;
        t6Var.b(1.0f);
        this.f2245d = new androidx.lifecycle.k0(o2.f.create(t6Var));
        a0Var.m(this.f2248g);
    }

    public static /* synthetic */ Object c(final s6 s6Var, final androidx.camera.core.q3 q3Var, final CallbackToFutureAdapter.a aVar) {
        s6Var.f2243b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.r6
            @Override // java.lang.Runnable
            public final void run() {
                this.f2216a.o(aVar, q3Var);
            }
        });
        return "setLinearZoom";
    }

    public static /* synthetic */ Object d(final s6 s6Var, final androidx.camera.core.q3 q3Var, final CallbackToFutureAdapter.a aVar) {
        s6Var.f2243b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.q6
            @Override // java.lang.Runnable
            public final void run() {
                this.f2206a.o(aVar, q3Var);
            }
        });
        return "setZoomRatio";
    }

    public static b f(androidx.camera.camera2.internal.compat.d0 d0Var) {
        return k(d0Var) ? new c(d0Var) : new t3(d0Var);
    }

    public static androidx.camera.core.q3 h(androidx.camera.camera2.internal.compat.d0 d0Var) {
        b bVarF = f(d0Var);
        t6 t6Var = new t6(bVarF.getMaxZoom(), bVarF.getMinZoom());
        t6Var.b(1.0f);
        return o2.f.create(t6Var);
    }

    public static Range i(androidx.camera.camera2.internal.compat.d0 d0Var) {
        try {
            return (Range) d0Var.get(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        } catch (AssertionError e10) {
            androidx.camera.core.e2.w("ZoomControl", "AssertionError, fail to get camera characteristic.", e10);
            return null;
        }
    }

    public static boolean k(androidx.camera.camera2.internal.compat.d0 d0Var) {
        return Build.VERSION.SDK_INT >= 30 && i(d0Var) != null;
    }

    public void e(a.C0714a c0714a) {
        this.f2246e.addRequestOption(c0714a);
    }

    public Rect g() {
        return this.f2246e.getCropSensorRegion();
    }

    public androidx.lifecycle.g0 j() {
        return this.f2245d;
    }

    public void l(boolean z10) {
        androidx.camera.core.q3 q3VarCreate;
        if (this.f2247f == z10) {
            return;
        }
        this.f2247f = z10;
        if (z10) {
            return;
        }
        synchronized (this.f2244c) {
            this.f2244c.b(1.0f);
            q3VarCreate = o2.f.create(this.f2244c);
        }
        p(q3VarCreate);
        this.f2246e.resetZoom();
        this.f2242a.Q();
    }

    public ListenableFuture m(float f10) {
        final androidx.camera.core.q3 q3VarCreate;
        synchronized (this.f2244c) {
            try {
                this.f2244c.a(f10);
                q3VarCreate = o2.f.create(this.f2244c);
            } catch (IllegalArgumentException e10) {
                return n2.n.immediateFailedFuture(e10);
            }
        }
        p(q3VarCreate);
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.camera2.internal.p6
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return s6.c(this.f2165a, q3VarCreate, aVar);
            }
        });
    }

    public ListenableFuture n(float f10) {
        final androidx.camera.core.q3 q3VarCreate;
        synchronized (this.f2244c) {
            try {
                this.f2244c.b(f10);
                q3VarCreate = o2.f.create(this.f2244c);
            } catch (IllegalArgumentException e10) {
                return n2.n.immediateFailedFuture(e10);
            }
        }
        p(q3VarCreate);
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.camera2.internal.o6
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return s6.d(this.f2142a, q3VarCreate, aVar);
            }
        });
    }

    public final void o(CallbackToFutureAdapter.a aVar, androidx.camera.core.q3 q3Var) {
        androidx.camera.core.q3 q3VarCreate;
        if (this.f2247f) {
            this.f2246e.setZoomRatio(q3Var.getZoomRatio(), aVar);
            this.f2242a.Q();
            return;
        }
        synchronized (this.f2244c) {
            this.f2244c.b(1.0f);
            q3VarCreate = o2.f.create(this.f2244c);
        }
        p(q3VarCreate);
        aVar.setException(new CameraControl.OperationCanceledException("Camera is not active."));
    }

    public final void p(androidx.camera.core.q3 q3Var) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.f2245d.setValue(q3Var);
        } else {
            this.f2245d.postValue(q3Var);
        }
    }
}
