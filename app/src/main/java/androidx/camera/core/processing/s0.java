package androidx.camera.core.processing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.c3;
import androidx.camera.core.e2;
import androidx.camera.core.impl.CameraInternal;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class s0 implements c3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Surface f3270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Size f3273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c3.a f3274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c3.a f3275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f3276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f3277i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f3278j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f3279k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.core.util.b f3280l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Executor f3281m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ListenableFuture f3284p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CallbackToFutureAdapter.a f3285q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Matrix f3286r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3269a = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3282n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3283o = false;

    public s0(Surface surface, int i10, int i11, Size size, c3.a aVar, c3.a aVar2, Matrix matrix) {
        float[] fArr = new float[16];
        this.f3276h = fArr;
        float[] fArr2 = new float[16];
        this.f3277i = fArr2;
        float[] fArr3 = new float[16];
        this.f3278j = fArr3;
        float[] fArr4 = new float[16];
        this.f3279k = fArr4;
        this.f3270b = surface;
        this.f3271c = i10;
        this.f3272d = i11;
        this.f3273e = size;
        this.f3274f = aVar;
        this.f3275g = aVar2;
        this.f3286r = matrix;
        c(fArr, fArr3, aVar);
        c(fArr2, fArr4, aVar2);
        this.f3284p = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.core.processing.q0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar3) {
                return s0.a(this.f3264a, aVar3);
            }
        });
    }

    public static /* synthetic */ Object a(s0 s0Var, CallbackToFutureAdapter.a aVar) {
        s0Var.f3285q = aVar;
        return "SurfaceOutputImpl close future complete";
    }

    public static /* synthetic */ void b(s0 s0Var, AtomicReference atomicReference) {
        s0Var.getClass();
        ((androidx.core.util.b) atomicReference.get()).accept(c3.b.of(0, s0Var));
    }

    public static void c(float[] fArr, float[] fArr2, c3.a aVar) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        if (aVar == null) {
            return;
        }
        androidx.camera.core.impl.utils.s.preVerticalFlip(fArr, 0.5f);
        androidx.camera.core.impl.utils.s.preRotate(fArr, aVar.getRotationDegrees(), 0.5f, 0.5f);
        if (aVar.getMirroring()) {
            android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Matrix rectToRect = androidx.camera.core.impl.utils.a0.getRectToRect(androidx.camera.core.impl.utils.a0.sizeToRectF(aVar.getInputSize()), androidx.camera.core.impl.utils.a0.sizeToRectF(androidx.camera.core.impl.utils.a0.rotateSize(aVar.getInputSize(), aVar.getRotationDegrees())), aVar.getRotationDegrees(), aVar.getMirroring());
        RectF rectF = new RectF(aVar.getInputCropRect());
        rectToRect.mapRect(rectF);
        float width = rectF.left / r1.getWidth();
        float height = ((r1.getHeight() - rectF.height()) - rectF.top) / r1.getHeight();
        float fWidth = rectF.width() / r1.getWidth();
        float fHeight = rectF.height() / r1.getHeight();
        android.opengl.Matrix.translateM(fArr, 0, width, height, 0.0f);
        android.opengl.Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        d(fArr2, aVar.getCameraInternal());
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    public static void d(float[] fArr, CameraInternal cameraInternal) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        androidx.camera.core.impl.utils.s.preVerticalFlip(fArr, 0.5f);
        if (cameraInternal != null) {
            androidx.core.util.i.checkState(cameraInternal.getHasTransform(), "Camera has no transform.");
            androidx.camera.core.impl.utils.s.preRotate(fArr, cameraInternal.getCameraInfo().getSensorRotationDegrees(), 0.5f, 0.5f);
            if (cameraInternal.isFrontFacing()) {
                android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
                android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        android.opengl.Matrix.invertM(fArr, 0, fArr, 0);
    }

    @Override // androidx.camera.core.c3, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f3269a) {
            try {
                if (!this.f3283o) {
                    this.f3283o = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f3285q.set(null);
    }

    public CameraInternal getCamera() {
        return this.f3274f.getCameraInternal();
    }

    public ListenableFuture<Void> getCloseFuture() {
        return this.f3284p;
    }

    @Override // androidx.camera.core.c3
    public int getFormat() {
        return this.f3272d;
    }

    public Rect getInputCropRect() {
        return this.f3274f.getInputCropRect();
    }

    public Size getInputSize() {
        return this.f3274f.getInputSize();
    }

    public int getRotationDegrees() {
        return this.f3274f.getRotationDegrees();
    }

    @Override // androidx.camera.core.c3
    public Matrix getSensorToBufferTransform() {
        return new Matrix(this.f3286r);
    }

    @Override // androidx.camera.core.c3
    public Size getSize() {
        return this.f3273e;
    }

    @Override // androidx.camera.core.c3
    public Surface getSurface(Executor executor, androidx.core.util.b bVar) {
        boolean z10;
        synchronized (this.f3269a) {
            this.f3281m = executor;
            this.f3280l = bVar;
            z10 = this.f3282n;
        }
        if (z10) {
            requestClose();
        }
        return this.f3270b;
    }

    @Override // androidx.camera.core.c3
    public int getTargets() {
        return this.f3271c;
    }

    public boolean isClosed() {
        boolean z10;
        synchronized (this.f3269a) {
            z10 = this.f3283o;
        }
        return z10;
    }

    public boolean isMirroring() {
        return this.f3274f.getMirroring();
    }

    public void requestClose() {
        Executor executor;
        androidx.core.util.b bVar;
        final AtomicReference atomicReference = new AtomicReference();
        synchronized (this.f3269a) {
            try {
                if (this.f3281m == null || (bVar = this.f3280l) == null) {
                    this.f3282n = true;
                } else if (!this.f3283o) {
                    atomicReference.set(bVar);
                    executor = this.f3281m;
                    this.f3282n = false;
                }
                executor = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new Runnable() { // from class: androidx.camera.core.processing.r0
                    @Override // java.lang.Runnable
                    public final void run() {
                        s0.b(this.f3267a, atomicReference);
                    }
                });
            } catch (RejectedExecutionException e10) {
                e2.d("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e10);
            }
        }
    }

    @Override // androidx.camera.core.c3
    public void updateTransformMatrix(float[] fArr, float[] fArr2) {
        updateTransformMatrix(fArr, fArr2, true);
    }

    @Override // androidx.camera.core.c3
    public void updateTransformMatrix(float[] fArr, float[] fArr2, boolean z10) {
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, z10 ? this.f3276h : this.f3277i, 0);
    }
}
