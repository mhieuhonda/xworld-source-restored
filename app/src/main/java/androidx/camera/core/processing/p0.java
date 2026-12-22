package androidx.camera.core.processing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.c3;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.o3;
import androidx.camera.core.processing.p0;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f3245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f3247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o3 f3250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3251h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3252i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public SurfaceRequest f3254k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f3255l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3253j = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Set f3256m = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3257n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final List f3258o = new ArrayList();

    public static class a extends DeferrableSurface {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final ListenableFuture f3259n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public CallbackToFutureAdapter.a f3260o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public DeferrableSurface f3261p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public s0 f3262q;

        public a(Size size, int i10) {
            super(size, i10);
            this.f3259n = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.core.processing.o0
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
                public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                    return p0.a.f(this.f3241a, aVar);
                }
            });
        }

        public static /* synthetic */ void e(a aVar) {
            s0 s0Var = aVar.f3262q;
            if (s0Var != null) {
                s0Var.requestClose();
            }
            if (aVar.f3261p == null) {
                aVar.f3260o.setCancelled();
            }
            aVar.f3261p = null;
        }

        public static /* synthetic */ Object f(a aVar, CallbackToFutureAdapter.a aVar2) {
            aVar.f3260o = aVar2;
            return "SettableFuture hashCode: " + aVar.hashCode();
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        public void close() {
            super.close();
            androidx.camera.core.impl.utils.z.runOnMain(new Runnable() { // from class: androidx.camera.core.processing.m0
                @Override // java.lang.Runnable
                public final void run() {
                    p0.a.e(this.f3235a);
                }
            });
        }

        public boolean g() {
            androidx.camera.core.impl.utils.z.checkMainThread();
            return this.f3261p == null && !isClosed();
        }

        public boolean h() {
            return this.f3261p != null;
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        public ListenableFuture<Surface> provideSurface() {
            return this.f3259n;
        }

        public void setConsumer(s0 s0Var) {
            androidx.core.util.i.checkState(this.f3262q == null, "Consumer can only be linked once.");
            this.f3262q = s0Var;
        }

        public boolean setProvider(final DeferrableSurface deferrableSurface, Runnable runnable) throws DeferrableSurface.SurfaceClosedException {
            androidx.camera.core.impl.utils.z.checkMainThread();
            androidx.core.util.i.checkNotNull(deferrableSurface);
            DeferrableSurface deferrableSurface2 = this.f3261p;
            if (deferrableSurface2 == deferrableSurface) {
                return false;
            }
            androidx.core.util.i.checkState(deferrableSurface2 == null, "A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider");
            androidx.core.util.i.checkArgument(getPrescribedSize().equals(deferrableSurface.getPrescribedSize()), String.format("The provider's size(%s) must match the parent(%s)", getPrescribedSize(), deferrableSurface.getPrescribedSize()));
            androidx.core.util.i.checkArgument(getPrescribedStreamFormat() == deferrableSurface.getPrescribedStreamFormat(), String.format("The provider's format(%s) must match the parent(%s)", Integer.valueOf(getPrescribedStreamFormat()), Integer.valueOf(deferrableSurface.getPrescribedStreamFormat())));
            androidx.core.util.i.checkState(!isClosed(), "The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.");
            this.f3261p = deferrableSurface;
            n2.n.propagate(deferrableSurface.getSurface(), this.f3260o);
            deferrableSurface.incrementUseCount();
            getTerminationFuture().addListener(new Runnable() { // from class: androidx.camera.core.processing.n0
                @Override // java.lang.Runnable
                public final void run() {
                    deferrableSurface.decrementUseCount();
                }
            }, androidx.camera.core.impl.utils.executor.c.directExecutor());
            deferrableSurface.getCloseFuture().addListener(runnable, androidx.camera.core.impl.utils.executor.c.mainThreadExecutor());
            return true;
        }
    }

    public p0(int i10, int i11, o3 o3Var, Matrix matrix, boolean z10, Rect rect, int i12, int i13, boolean z11) {
        this.f3249f = i10;
        this.f3244a = i11;
        this.f3250g = o3Var;
        this.f3245b = matrix;
        this.f3246c = z10;
        this.f3247d = rect;
        this.f3252i = i12;
        this.f3251h = i13;
        this.f3248e = z11;
        this.f3255l = new a(o3Var.getResolution(), i11);
    }

    public static /* synthetic */ void a(final p0 p0Var) {
        p0Var.getClass();
        androidx.camera.core.impl.utils.executor.c.mainThreadExecutor().execute(new Runnable() { // from class: androidx.camera.core.processing.l0
            @Override // java.lang.Runnable
            public final void run() {
                p0.b(this.f3233a);
            }
        });
    }

    public static /* synthetic */ void b(p0 p0Var) {
        if (p0Var.f3257n) {
            return;
        }
        p0Var.invalidate();
    }

    public static /* synthetic */ void c(p0 p0Var, int i10, int i11) {
        boolean z10;
        boolean z11 = true;
        if (p0Var.f3252i != i10) {
            p0Var.f3252i = i10;
            z10 = true;
        } else {
            z10 = false;
        }
        if (p0Var.f3251h != i11) {
            p0Var.f3251h = i11;
        } else {
            z11 = z10;
        }
        if (z11) {
            p0Var.g();
        }
    }

    public static /* synthetic */ ListenableFuture d(p0 p0Var, final a aVar, int i10, c3.a aVar2, c3.a aVar3, Surface surface) {
        p0Var.getClass();
        androidx.core.util.i.checkNotNull(surface);
        try {
            aVar.incrementUseCount();
            s0 s0Var = new s0(surface, p0Var.getTargets(), i10, p0Var.f3250g.getResolution(), aVar2, aVar3, p0Var.f3245b);
            s0Var.getCloseFuture().addListener(new Runnable() { // from class: androidx.camera.core.processing.k0
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.decrementUseCount();
                }
            }, androidx.camera.core.impl.utils.executor.c.directExecutor());
            aVar.setConsumer(s0Var);
            return n2.n.immediateFuture(s0Var);
        } catch (DeferrableSurface.SurfaceClosedException e10) {
            return n2.n.immediateFailedFuture(e10);
        }
    }

    public void addOnInvalidatedListener(Runnable runnable) {
        androidx.camera.core.impl.utils.z.checkMainThread();
        f();
        this.f3256m.add(runnable);
    }

    public void addTransformationUpdateListener(androidx.core.util.b bVar) {
        androidx.core.util.i.checkNotNull(bVar);
        this.f3258o.add(bVar);
    }

    public final void close() {
        androidx.camera.core.impl.utils.z.checkMainThread();
        this.f3255l.close();
        this.f3257n = true;
        this.f3258o.clear();
        this.f3256m.clear();
    }

    public ListenableFuture<c3> createSurfaceOutputFuture(final int i10, final c3.a aVar, final c3.a aVar2) {
        androidx.camera.core.impl.utils.z.checkMainThread();
        f();
        e();
        final a aVar3 = this.f3255l;
        return n2.n.transformAsync(aVar3.getSurface(), new n2.a() { // from class: androidx.camera.core.processing.f0
            @Override // n2.a
            public final ListenableFuture apply(Object obj) {
                return p0.d(this.f3209a, aVar3, i10, aVar, aVar2, (Surface) obj);
            }
        }, androidx.camera.core.impl.utils.executor.c.mainThreadExecutor());
    }

    public SurfaceRequest createSurfaceRequest(CameraInternal cameraInternal) {
        return createSurfaceRequest(cameraInternal, true);
    }

    public final void disconnect() {
        androidx.camera.core.impl.utils.z.checkMainThread();
        f();
        this.f3255l.close();
    }

    public final void e() {
        androidx.core.util.i.checkState(!this.f3253j, "Consumer can only be linked once.");
        this.f3253j = true;
    }

    public final void f() {
        androidx.core.util.i.checkState(!this.f3257n, "Edge is already closed.");
    }

    public final void g() {
        androidx.camera.core.impl.utils.z.checkMainThread();
        SurfaceRequest.g gVarOf = SurfaceRequest.g.of(this.f3247d, this.f3252i, this.f3251h, hasCameraTransform(), this.f3245b, this.f3248e);
        SurfaceRequest surfaceRequest = this.f3254k;
        if (surfaceRequest != null) {
            surfaceRequest.updateTransformationInfo(gVarOf);
        }
        Iterator it = this.f3258o.iterator();
        while (it.hasNext()) {
            ((androidx.core.util.b) it.next()).accept(gVarOf);
        }
    }

    public Rect getCropRect() {
        return this.f3247d;
    }

    public DeferrableSurface getDeferrableSurface() {
        androidx.camera.core.impl.utils.z.checkMainThread();
        f();
        e();
        return this.f3255l;
    }

    public DeferrableSurface getDeferrableSurfaceForTesting() {
        return this.f3255l;
    }

    public int getFormat() {
        return this.f3244a;
    }

    public int getRotationDegrees() {
        return this.f3252i;
    }

    public Matrix getSensorToBufferTransform() {
        return this.f3245b;
    }

    public o3 getStreamSpec() {
        return this.f3250g;
    }

    public int getTargets() {
        return this.f3249f;
    }

    public boolean hasCameraTransform() {
        return this.f3246c;
    }

    public boolean hasProvider() {
        return this.f3255l.h();
    }

    public void invalidate() {
        androidx.camera.core.impl.utils.z.checkMainThread();
        f();
        if (this.f3255l.g()) {
            return;
        }
        this.f3253j = false;
        this.f3255l.close();
        this.f3255l = new a(this.f3250g.getResolution(), this.f3244a);
        Iterator it = this.f3256m.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public boolean isClosed() {
        return this.f3257n;
    }

    public boolean isMirroring() {
        return this.f3248e;
    }

    public void removeTransformationUpdateListener(androidx.core.util.b bVar) {
        androidx.core.util.i.checkNotNull(bVar);
        this.f3258o.remove(bVar);
    }

    public void setProvider(DeferrableSurface deferrableSurface) throws DeferrableSurface.SurfaceClosedException {
        androidx.camera.core.impl.utils.z.checkMainThread();
        f();
        a aVar = this.f3255l;
        Objects.requireNonNull(aVar);
        aVar.setProvider(deferrableSurface, new h0(aVar));
    }

    public String toString() {
        return "SurfaceEdge{targets=" + this.f3249f + ", format=" + this.f3244a + ", resolution=" + this.f3250g.getResolution() + ", cropRect=" + this.f3247d + ", rotationDegrees=" + this.f3252i + ", mirroring=" + this.f3248e + ", sensorToBufferTransform= " + this.f3245b + ", rotationInTransform= " + androidx.camera.core.impl.utils.a0.getRotationDegrees(this.f3245b) + ", isMirrorInTransform= " + androidx.camera.core.impl.utils.a0.isMirrored(this.f3245b) + ", isClosed=" + this.f3257n + kotlinx.serialization.json.internal.b.END_OBJ;
    }

    public void updateTransformation(int i10) {
        updateTransformation(i10, -1);
    }

    public SurfaceRequest createSurfaceRequest(CameraInternal cameraInternal, boolean z10) {
        androidx.camera.core.impl.utils.z.checkMainThread();
        f();
        SurfaceRequest surfaceRequest = new SurfaceRequest(this.f3250g.getResolution(), cameraInternal, z10, this.f3250g.getDynamicRange(), this.f3250g.getSessionType(), this.f3250g.getExpectedFrameRateRange(), new Runnable() { // from class: androidx.camera.core.processing.g0
            @Override // java.lang.Runnable
            public final void run() {
                p0.a(this.f3218a);
            }
        });
        try {
            final DeferrableSurface deferrableSurface = surfaceRequest.getDeferrableSurface();
            a aVar = this.f3255l;
            Objects.requireNonNull(aVar);
            if (aVar.setProvider(deferrableSurface, new h0(aVar))) {
                ListenableFuture<Void> terminationFuture = aVar.getTerminationFuture();
                Objects.requireNonNull(deferrableSurface);
                terminationFuture.addListener(new Runnable() { // from class: androidx.camera.core.processing.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        deferrableSurface.close();
                    }
                }, androidx.camera.core.impl.utils.executor.c.directExecutor());
            }
            this.f3254k = surfaceRequest;
            g();
            return surfaceRequest;
        } catch (DeferrableSurface.SurfaceClosedException e10) {
            throw new AssertionError("Surface is somehow already closed", e10);
        } catch (RuntimeException e11) {
            surfaceRequest.willNotProvideSurface();
            throw e11;
        }
    }

    public void updateTransformation(final int i10, final int i11) {
        androidx.camera.core.impl.utils.z.runOnMain(new Runnable() { // from class: androidx.camera.core.processing.j0
            @Override // java.lang.Runnable
            public final void run() {
                p0.c(this.f3226a, i10, i11);
            }
        });
    }
}
