package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import androidx.camera.core.c1;
import androidx.camera.core.impl.h2;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.os.OperationCanceledException;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class f1 implements h2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c1.a f2528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f2529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f2530c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f2532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f2533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Executor f2534g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w2 f2535h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageWriter f2536i;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ByteBuffer f2541n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ByteBuffer f2542o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ByteBuffer f2543p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ByteBuffer f2544q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ByteBuffer f2545r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ByteBuffer f2546s;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f2531d = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f2537j = new Rect();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f2538k = new Rect();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Matrix f2539l = new Matrix();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Matrix f2540m = new Matrix();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f2547t = new Object();
    protected boolean mIsAttached = true;

    public static /* synthetic */ void a(f1 f1Var, z1 z1Var, Matrix matrix, z1 z1Var2, Rect rect, c1.a aVar, CallbackToFutureAdapter.a aVar2) {
        if (!f1Var.mIsAttached) {
            aVar2.setException(new OperationCanceledException("ImageAnalysis is detached"));
            return;
        }
        z2 z2Var = new z2(z1Var2, c2.create(z1Var.getImageInfo().getTagBundle(), z1Var.getImageInfo().getTimestamp(), f1Var.f2532e ? 0 : f1Var.f2529b, matrix, z1Var.getImageInfo().getFlashState()));
        if (!rect.isEmpty()) {
            z2Var.setCropRect(rect);
        }
        aVar.analyze(z2Var);
        aVar2.set(null);
    }

    public static /* synthetic */ Object b(final f1 f1Var, Executor executor, final z1 z1Var, final Matrix matrix, final z1 z1Var2, final Rect rect, final c1.a aVar, final CallbackToFutureAdapter.a aVar2) {
        f1Var.getClass();
        executor.execute(new Runnable() { // from class: androidx.camera.core.e1
            @Override // java.lang.Runnable
            public final void run() {
                f1.a(this.f2512a, z1Var, matrix, z1Var2, rect, aVar, aVar2);
            }
        });
        return "analyzeImage";
    }

    public static w2 g(int i10, int i11, int i12, int i13, int i14) {
        boolean z10 = i12 == 90 || i12 == 270;
        int i15 = z10 ? i11 : i10;
        if (!z10) {
            i10 = i11;
        }
        return new w2(b2.createIsolatedReader(i15, i10, i13, i14));
    }

    public static Matrix i(int i10, int i11, int i12, int i13, int i14) {
        Matrix matrix = new Matrix();
        if (i14 > 0) {
            matrix.setRectToRect(new RectF(0.0f, 0.0f, i10, i11), androidx.camera.core.impl.utils.a0.NORMALIZED_RECT, Matrix.ScaleToFit.FILL);
            matrix.postRotate(i14);
            matrix.postConcat(androidx.camera.core.impl.utils.a0.getNormalizedToBuffer(new RectF(0.0f, 0.0f, i12, i13)));
        }
        return matrix;
    }

    public static Rect j(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    public abstract z1 c(androidx.camera.core.impl.h2 h2Var);

    public ListenableFuture d(final z1 z1Var) throws Throwable {
        Object obj;
        final Executor executor;
        final c1.a aVar;
        boolean z10;
        w2 w2Var;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        ByteBuffer byteBuffer5;
        ByteBuffer byteBuffer6;
        z1 z1VarRotateYUVAndConvertToNV21;
        z1 z1Var2;
        int i10 = this.f2532e ? this.f2529b : 0;
        Object obj2 = this.f2547t;
        synchronized (obj2) {
            try {
                try {
                    executor = this.f2534g;
                    aVar = this.f2528a;
                    z10 = this.f2532e && i10 != this.f2530c;
                    if (z10) {
                        m(z1Var, i10);
                    }
                    if (this.f2532e || this.f2531d == 3) {
                        f(z1Var);
                    }
                    try {
                        w2Var = this.f2535h;
                        try {
                            imageWriter = this.f2536i;
                            byteBuffer = this.f2541n;
                            byteBuffer2 = this.f2542o;
                            byteBuffer3 = this.f2543p;
                            byteBuffer4 = this.f2544q;
                            byteBuffer5 = this.f2545r;
                            byteBuffer6 = this.f2546s;
                        } catch (Throwable th2) {
                            th = th2;
                            obj = obj2;
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj = obj2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                obj = obj2;
            }
        }
        if (aVar == null || executor == null || !this.mIsAttached) {
            return n2.n.immediateFailedFuture(new OperationCanceledException("No analyzer or executor currently set."));
        }
        if (w2Var != null) {
            if (this.f2531d == 2) {
                z1VarRotateYUVAndConvertToNV21 = ImageProcessingUtil.convertYUVToRGB(z1Var, w2Var, byteBuffer, i10, this.f2533f);
            } else {
                if (this.f2531d == 1) {
                    if (this.f2533f) {
                        ImageProcessingUtil.applyPixelShiftForYUV(z1Var);
                    }
                    if (imageWriter != null && byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null) {
                        z1VarRotateYUVAndConvertToNV21 = ImageProcessingUtil.rotateYUV(z1Var, w2Var, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i10);
                    }
                }
                z1Var2 = null;
            }
            z1Var2 = z1VarRotateYUVAndConvertToNV21;
        } else {
            if (this.f2531d == 3) {
                if (this.f2533f) {
                    ImageProcessingUtil.applyPixelShiftForYUV(z1Var);
                }
                if (byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null && byteBuffer5 != null && byteBuffer6 != null) {
                    z1VarRotateYUVAndConvertToNV21 = ImageProcessingUtil.rotateYUVAndConvertToNV21(z1Var, byteBuffer2, byteBuffer3, byteBuffer4, byteBuffer5, byteBuffer6, i10);
                    z1Var2 = z1VarRotateYUVAndConvertToNV21;
                }
            }
            z1Var2 = null;
        }
        boolean z11 = z1Var2 == null;
        final z1 z1Var3 = z11 ? z1Var : z1Var2;
        final Rect rect = new Rect();
        final Matrix matrix = new Matrix();
        synchronized (this.f2547t) {
            if (z10 && !z11) {
                try {
                    l(z1Var.getWidth(), z1Var.getHeight(), z1Var3.getWidth(), z1Var3.getHeight());
                } finally {
                }
            }
            this.f2530c = i10;
            rect.set(this.f2538k);
            matrix.set(this.f2540m);
        }
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.core.d1
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar2) {
                return f1.b(this.f2504a, executor, z1Var, matrix, z1Var3, rect, aVar, aVar2);
            }
        });
    }

    public abstract void e();

    public final void f(z1 z1Var) {
        if (this.f2531d != 1 && this.f2531d != 3) {
            if (this.f2531d == 2 && this.f2541n == null) {
                this.f2541n = ByteBuffer.allocateDirect(z1Var.getWidth() * z1Var.getHeight() * 4);
                return;
            }
            return;
        }
        if (this.f2542o == null) {
            this.f2542o = ByteBuffer.allocateDirect(z1Var.getWidth() * z1Var.getHeight());
        }
        this.f2542o.position(0);
        if (this.f2543p == null) {
            this.f2543p = ByteBuffer.allocateDirect((z1Var.getWidth() * z1Var.getHeight()) / 4);
        }
        this.f2543p.position(0);
        if (this.f2544q == null) {
            this.f2544q = ByteBuffer.allocateDirect((z1Var.getWidth() * z1Var.getHeight()) / 4);
        }
        this.f2544q.position(0);
        if (this.f2531d == 3) {
            if (this.f2545r == null) {
                this.f2545r = ByteBuffer.allocateDirect(z1Var.getWidth() * z1Var.getHeight());
            }
            this.f2545r.position(0);
            if (this.f2546s == null) {
                this.f2546s = ByteBuffer.allocateDirect((z1Var.getWidth() * z1Var.getHeight()) / 2);
            }
            this.f2546s.position(0);
        }
    }

    public void h() {
        this.mIsAttached = false;
        e();
    }

    public abstract void k(z1 z1Var);

    public final void l(int i10, int i11, int i12, int i13) {
        Matrix matrixI = i(i10, i11, i12, i13, this.f2529b);
        this.f2538k = j(this.f2537j, matrixI);
        this.f2540m.setConcat(this.f2539l, matrixI);
    }

    public final void m(z1 z1Var, int i10) {
        w2 w2Var = this.f2535h;
        if (w2Var == null) {
            return;
        }
        w2Var.safeClose();
        this.f2535h = g(z1Var.getWidth(), z1Var.getHeight(), i10, this.f2535h.getImageFormat(), this.f2535h.getMaxImages());
        if (this.f2531d == 1) {
            ImageWriter imageWriter = this.f2536i;
            if (imageWriter != null) {
                p2.a.close(imageWriter);
            }
            this.f2536i = p2.a.newInstance(this.f2535h.getSurface(), this.f2535h.getMaxImages());
        }
    }

    public void n(Executor executor, c1.a aVar) {
        if (aVar == null) {
            e();
        }
        synchronized (this.f2547t) {
            this.f2528a = aVar;
            this.f2534g = executor;
        }
    }

    public void o(boolean z10) {
        this.f2533f = z10;
    }

    @Override // androidx.camera.core.impl.h2.a
    public void onImageAvailable(androidx.camera.core.impl.h2 h2Var) {
        try {
            z1 z1VarC = c(h2Var);
            if (z1VarC != null) {
                k(z1VarC);
            }
        } catch (IllegalStateException e10) {
            e2.e("ImageAnalysisAnalyzer", "Failed to acquire image.", e10);
        }
    }

    public void p(int i10) {
        this.f2531d = i10;
    }

    public void q(boolean z10) {
        this.f2532e = z10;
    }

    public void r(w2 w2Var) {
        synchronized (this.f2547t) {
            this.f2535h = w2Var;
        }
    }

    public void s(int i10) {
        this.f2529b = i10;
    }

    public void t(Matrix matrix) {
        synchronized (this.f2547t) {
            this.f2539l = matrix;
            this.f2540m = new Matrix(this.f2539l);
        }
    }

    public void u(Rect rect) {
        synchronized (this.f2547t) {
            this.f2537j = rect;
            this.f2538k = new Rect(this.f2537j);
        }
    }
}
