package androidx.camera.core.processing;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.c3;
import androidx.camera.core.e2;
import androidx.camera.core.processing.util.GLUtils;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Triple;

/* JADX INFO: loaded from: classes.dex */
public class t implements u0, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f3287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f3288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f3289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f3290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f3291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f3292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f3293g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f3294h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3295i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3296j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f3297k;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static v1.a f3298a = new v1.a() { // from class: androidx.camera.core.processing.s
            @Override // v1.a
            public final Object apply(Object obj) {
                return new t((androidx.camera.core.p0) obj);
            }
        };

        public static u0 newInstance(androidx.camera.core.p0 p0Var) {
            return (u0) f3298a.apply(p0Var);
        }

        public static void setSupplier(v1.a aVar) {
            f3298a = aVar;
        }
    }

    public static abstract class b {
        public static androidx.camera.core.processing.a d(int i10, int i11, CallbackToFutureAdapter.a aVar) {
            return new androidx.camera.core.processing.a(i10, i11, aVar);
        }

        public abstract CallbackToFutureAdapter.a a();

        public abstract int b();

        public abstract int c();
    }

    public t(androidx.camera.core.p0 p0Var) {
        this(p0Var, Collections.EMPTY_MAP);
    }

    public static /* synthetic */ void b(t tVar, SurfaceRequest surfaceRequest, SurfaceTexture surfaceTexture, Surface surface, SurfaceRequest.f fVar) {
        tVar.getClass();
        surfaceRequest.clearTransformationInfoListener();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        tVar.f3295i--;
        tVar.n();
    }

    public static /* synthetic */ void c(t tVar) {
        tVar.f3296j = true;
        tVar.n();
    }

    public static /* synthetic */ void d(t tVar, androidx.camera.core.p0 p0Var, Map map, CallbackToFutureAdapter.a aVar) throws Throwable {
        tVar.getClass();
        try {
            tVar.f3287a.init(p0Var, map);
            aVar.set(null);
        } catch (RuntimeException e10) {
            aVar.setException(e10);
        }
    }

    public static /* synthetic */ Object e(final t tVar, int i10, int i11, final CallbackToFutureAdapter.a aVar) {
        tVar.getClass();
        final androidx.camera.core.processing.a aVarD = b.d(i10, i11, aVar);
        tVar.p(new Runnable() { // from class: androidx.camera.core.processing.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f3242a.f3297k.add(aVarD);
            }
        }, new Runnable() { // from class: androidx.camera.core.processing.q
            @Override // java.lang.Runnable
            public final void run() {
                aVar.setException(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
            }
        });
        return "DefaultSurfaceProcessor#snapshot";
    }

    public static /* synthetic */ void f(t tVar, SurfaceRequest surfaceRequest, SurfaceRequest.g gVar) {
        tVar.getClass();
        GLUtils.InputFormat inputFormat = GLUtils.InputFormat.DEFAULT;
        if (surfaceRequest.getDynamicRange().is10BitHdr() && gVar.hasCameraTransform()) {
            inputFormat = GLUtils.InputFormat.YUV;
        }
        tVar.f3287a.setInputFormat(inputFormat);
    }

    public static /* synthetic */ void g(final t tVar, final c3 c3Var) {
        Surface surface = c3Var.getSurface(tVar.f3289c, new androidx.core.util.b() { // from class: androidx.camera.core.processing.r
            @Override // androidx.core.util.b
            public final void accept(Object obj) {
                t.h(this.f3265a, c3Var, (c3.b) obj);
            }
        });
        tVar.f3287a.registerOutputSurface(surface);
        tVar.f3294h.put(c3Var, surface);
    }

    public static /* synthetic */ void h(t tVar, c3 c3Var, c3.b bVar) {
        tVar.getClass();
        c3Var.close();
        Surface surface = (Surface) tVar.f3294h.remove(c3Var);
        if (surface != null) {
            tVar.f3287a.unregisterOutputSurface(surface);
        }
    }

    public static /* synthetic */ Object i(final t tVar, final androidx.camera.core.p0 p0Var, final Map map, final CallbackToFutureAdapter.a aVar) {
        tVar.getClass();
        tVar.o(new Runnable() { // from class: androidx.camera.core.processing.g
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                t.d(this.f3214a, p0Var, map, aVar);
            }
        });
        return "Init GlRenderer";
    }

    public static /* synthetic */ void j() {
    }

    public static /* synthetic */ void l(final t tVar, final SurfaceRequest surfaceRequest) {
        tVar.f3295i++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(tVar.f3287a.getTextureName());
        surfaceTexture.setDefaultBufferSize(surfaceRequest.getResolution().getWidth(), surfaceRequest.getResolution().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        surfaceRequest.setTransformationInfoListener(tVar.f3289c, new SurfaceRequest.h() { // from class: androidx.camera.core.processing.e
            @Override // androidx.camera.core.SurfaceRequest.h
            public final void onTransformationInfoUpdate(SurfaceRequest.g gVar) {
                t.f(this.f3203a, surfaceRequest, gVar);
            }
        });
        surfaceRequest.provideSurface(surface, tVar.f3289c, new androidx.core.util.b() { // from class: androidx.camera.core.processing.f
            @Override // androidx.core.util.b
            public final void accept(Object obj) {
                t.b(this.f3205a, surfaceRequest, surfaceTexture, surface, (SurfaceRequest.f) obj);
            }
        });
        surfaceTexture.setOnFrameAvailableListener(tVar, tVar.f3290d);
    }

    public static /* synthetic */ void m(t tVar, Runnable runnable, Runnable runnable2) {
        if (tVar.f3296j) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    public final void n() {
        if (this.f3296j && this.f3295i == 0) {
            Iterator it = this.f3294h.keySet().iterator();
            while (it.hasNext()) {
                ((c3) it.next()).close();
            }
            Iterator it2 = this.f3297k.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).a().setException(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            this.f3294h.clear();
            this.f3287a.release();
            this.f3288b.quit();
        }
    }

    public final void o(Runnable runnable) {
        p(runnable, new Runnable() { // from class: androidx.camera.core.processing.h
            @Override // java.lang.Runnable
            public final void run() {
                t.j();
            }
        });
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.f3291e.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        surfaceTexture.getTransformMatrix(this.f3292f);
        Triple triple = null;
        for (Map.Entry entry : this.f3294h.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            c3 c3Var = (c3) entry.getKey();
            c3Var.updateTransformMatrix(this.f3293g, this.f3292f);
            if (c3Var.getFormat() == 34) {
                try {
                    this.f3287a.render(surfaceTexture.getTimestamp(), this.f3293g, surface);
                } catch (RuntimeException e10) {
                    e2.e("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e10);
                }
            } else {
                androidx.core.util.i.checkState(c3Var.getFormat() == 256, "Unsupported format: " + c3Var.getFormat());
                androidx.core.util.i.checkState(triple == null, "Only one JPEG output is supported.");
                triple = new Triple(surface, c3Var.getSize(), (float[]) this.f3293g.clone());
            }
        }
        try {
            t(triple);
        } catch (RuntimeException e11) {
            q(e11);
        }
    }

    @Override // androidx.camera.core.processing.u0, androidx.camera.core.d3
    public void onInputSurface(final SurfaceRequest surfaceRequest) {
        if (this.f3291e.get()) {
            surfaceRequest.willNotProvideSurface();
            return;
        }
        Runnable runnable = new Runnable() { // from class: androidx.camera.core.processing.l
            @Override // java.lang.Runnable
            public final void run() {
                t.l(this.f3231a, surfaceRequest);
            }
        };
        Objects.requireNonNull(surfaceRequest);
        p(runnable, new m(surfaceRequest));
    }

    @Override // androidx.camera.core.processing.u0, androidx.camera.core.d3
    public void onOutputSurface(final c3 c3Var) {
        if (this.f3291e.get()) {
            c3Var.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: androidx.camera.core.processing.j
            @Override // java.lang.Runnable
            public final void run() {
                t.g(this.f3224a, c3Var);
            }
        };
        Objects.requireNonNull(c3Var);
        p(runnable, new k(c3Var));
    }

    public final void p(final Runnable runnable, final Runnable runnable2) {
        try {
            this.f3289c.execute(new Runnable() { // from class: androidx.camera.core.processing.i
                @Override // java.lang.Runnable
                public final void run() {
                    t.m(this.f3220a, runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e10) {
            e2.w("DefaultSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    public final void q(Throwable th2) {
        Iterator it = this.f3297k.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a().setException(th2);
        }
        this.f3297k.clear();
    }

    public final Bitmap r(Size size, float[] fArr, int i10) {
        float[] fArr2 = (float[]) fArr.clone();
        androidx.camera.core.impl.utils.s.preRotate(fArr2, i10, 0.5f, 0.5f);
        androidx.camera.core.impl.utils.s.preVerticalFlip(fArr2, 0.5f);
        return this.f3287a.snapshot(androidx.camera.core.impl.utils.a0.rotateSize(size, i10), fArr2);
    }

    @Override // androidx.camera.core.processing.u0
    public void release() {
        if (this.f3291e.getAndSet(true)) {
            return;
        }
        o(new Runnable() { // from class: androidx.camera.core.processing.n
            @Override // java.lang.Runnable
            public final void run() {
                t.c(this.f3236a);
            }
        });
    }

    public final void s(final androidx.camera.core.p0 p0Var, final Map map) {
        try {
            CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.core.processing.d
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
                public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                    return t.i(this.f3200a, p0Var, map, aVar);
                }
            }).get();
        } catch (InterruptedException | ExecutionException e10) {
            e = e10;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (!(e instanceof RuntimeException)) {
                throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
            }
            throw ((RuntimeException) e);
        }
    }

    @Override // androidx.camera.core.processing.u0
    public ListenableFuture<Void> snapshot(final int i10, final int i11) {
        return n2.n.nonCancellationPropagating(CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.core.processing.o
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return t.e(this.f3238a, i10, i11, aVar);
            }
        }));
    }

    public final void t(Triple triple) {
        if (this.f3297k.isEmpty()) {
            return;
        }
        if (triple == null) {
            q(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator it = this.f3297k.iterator();
                int iC = -1;
                int iB = -1;
                Bitmap bitmapR = null;
                byte[] byteArray = null;
                while (it.hasNext()) {
                    b bVar = (b) it.next();
                    if (iC != bVar.c() || bitmapR == null) {
                        iC = bVar.c();
                        if (bitmapR != null) {
                            bitmapR.recycle();
                        }
                        bitmapR = r((Size) triple.getSecond(), (float[]) triple.getThird(), iC);
                        iB = -1;
                    }
                    if (iB != bVar.b()) {
                        byteArrayOutputStream.reset();
                        iB = bVar.b();
                        bitmapR.compress(Bitmap.CompressFormat.JPEG, iB, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                    }
                    Surface surface = (Surface) triple.getFirst();
                    Objects.requireNonNull(byteArray);
                    ImageProcessingUtil.writeJpegBytesToSurface(surface, byteArray);
                    bVar.a().set(null);
                    it.remove();
                }
                byteArrayOutputStream.close();
            } finally {
            }
        } catch (IOException e10) {
            q(e10);
        }
    }

    public t(androidx.camera.core.p0 p0Var, Map map) {
        this.f3291e = new AtomicBoolean(false);
        this.f3292f = new float[16];
        this.f3293g = new float[16];
        this.f3294h = new LinkedHashMap();
        this.f3295i = 0;
        this.f3296j = false;
        this.f3297k = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.f3288b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f3290d = handler;
        this.f3289c = androidx.camera.core.impl.utils.executor.c.newHandlerExecutor(handler);
        this.f3287a = new a0();
        try {
            s(p0Var, map);
        } catch (RuntimeException e10) {
            release();
            throw e10;
        }
    }
}
