package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class SurfaceRequest {
    public static final Range<Integer> FRAME_RATE_RANGE_UNSPECIFIED = androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Size f2423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p0 f2424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Range f2425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CameraInternal f2426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ListenableFuture f2429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CallbackToFutureAdapter.a f2430i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ListenableFuture f2431j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CallbackToFutureAdapter.a f2432k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CallbackToFutureAdapter.a f2433l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final DeferrableSurface f2434m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public g f2435n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public h f2436o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Executor f2437p;

    public static final class RequestCancelledException extends RuntimeException {
        public RequestCancelledException(String str, Throwable th2) {
            super(str, th2);
        }
    }

    public class a implements n2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CallbackToFutureAdapter.a f2438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ListenableFuture f2439b;

        public a(CallbackToFutureAdapter.a aVar, ListenableFuture listenableFuture) {
            this.f2438a = aVar;
            this.f2439b = listenableFuture;
        }

        @Override // n2.c
        public void onFailure(Throwable th2) {
            if (th2 instanceof RequestCancelledException) {
                androidx.core.util.i.checkState(this.f2439b.cancel(false));
            } else {
                androidx.core.util.i.checkState(this.f2438a.set(null));
            }
        }

        @Override // n2.c
        public void onSuccess(Void r22) {
            androidx.core.util.i.checkState(this.f2438a.set(null));
        }
    }

    public class b extends DeferrableSurface {
        public b(Size size, int i10) {
            super(size, i10);
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        public ListenableFuture<Surface> provideSurface() {
            return SurfaceRequest.this.f2429h;
        }
    }

    public class c implements n2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ListenableFuture f2442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CallbackToFutureAdapter.a f2443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f2444c;

        public c(ListenableFuture listenableFuture, CallbackToFutureAdapter.a aVar, String str) {
            this.f2442a = listenableFuture;
            this.f2443b = aVar;
            this.f2444c = str;
        }

        @Override // n2.c
        public void onFailure(Throwable th2) {
            if (!(th2 instanceof CancellationException)) {
                this.f2443b.set(null);
                return;
            }
            androidx.core.util.i.checkState(this.f2443b.setException(new RequestCancelledException(this.f2444c + " cancelled.", th2)));
        }

        @Override // n2.c
        public void onSuccess(Surface surface) {
            n2.n.propagate(this.f2442a, this.f2443b);
        }
    }

    public class d implements n2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.core.util.b f2446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Surface f2447b;

        public d(androidx.core.util.b bVar, Surface surface) {
            this.f2446a = bVar;
            this.f2447b = surface;
        }

        @Override // n2.c
        public void onFailure(Throwable th2) {
            androidx.core.util.i.checkState(th2 instanceof RequestCancelledException, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th2);
            this.f2446a.accept(f.a(1, this.f2447b));
        }

        @Override // n2.c
        public void onSuccess(Void r32) {
            this.f2446a.accept(f.a(0, this.f2447b));
        }
    }

    public class e implements n2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f2449a;

        public e(Runnable runnable) {
            this.f2449a = runnable;
        }

        @Override // n2.c
        public void onFailure(Throwable th2) {
        }

        @Override // n2.c
        public void onSuccess(Void r12) {
            this.f2449a.run();
        }
    }

    public static abstract class f {
        public static final int RESULT_INVALID_SURFACE = 2;
        public static final int RESULT_REQUEST_CANCELLED = 1;
        public static final int RESULT_SURFACE_ALREADY_PROVIDED = 3;
        public static final int RESULT_SURFACE_USED_SUCCESSFULLY = 0;
        public static final int RESULT_WILL_NOT_PROVIDE_SURFACE = 4;

        public static f a(int i10, Surface surface) {
            return new l(i10, surface);
        }

        public abstract int getResultCode();

        public abstract Surface getSurface();
    }

    public static abstract class g {
        public static g of(Rect rect, int i10, int i11, boolean z10, Matrix matrix, boolean z11) {
            return new m(rect, i10, i11, z10, matrix, z11);
        }

        public abstract Rect getCropRect();

        public abstract int getRotationDegrees();

        public abstract Matrix getSensorToBufferTransform();

        public abstract int getTargetRotation();

        public abstract boolean hasCameraTransform();

        public abstract boolean isMirroring();
    }

    public interface h {
        void onTransformationInfoUpdate(g gVar);
    }

    public SurfaceRequest(Size size, CameraInternal cameraInternal, Runnable runnable) {
        this(size, cameraInternal, p0.SDR, FRAME_RATE_RANGE_UNSPECIFIED, runnable);
    }

    public static /* synthetic */ Object a(AtomicReference atomicReference, String str, CallbackToFutureAdapter.a aVar) {
        atomicReference.set(aVar);
        return str + "-cancellation";
    }

    public static /* synthetic */ Object c(AtomicReference atomicReference, String str, CallbackToFutureAdapter.a aVar) {
        atomicReference.set(aVar);
        return str + "-Surface";
    }

    public static /* synthetic */ Object g(SurfaceRequest surfaceRequest, AtomicReference atomicReference, CallbackToFutureAdapter.a aVar) {
        surfaceRequest.getClass();
        atomicReference.set(aVar);
        return "SurfaceRequest-surface-recreation(" + surfaceRequest.hashCode() + ")";
    }

    public static /* synthetic */ Object j(AtomicReference atomicReference, String str, CallbackToFutureAdapter.a aVar) {
        atomicReference.set(aVar);
        return str + "-status";
    }

    @SuppressLint({"PairedRegistration"})
    public void addRequestCancellationListener(Executor executor, Runnable runnable) {
        this.f2433l.addCancellationListener(runnable, executor);
    }

    public void clearTransformationInfoListener() {
        synchronized (this.f2422a) {
            this.f2436o = null;
            this.f2437p = null;
        }
    }

    public CameraInternal getCamera() {
        return this.f2426e;
    }

    public DeferrableSurface getDeferrableSurface() {
        return this.f2434m;
    }

    public p0 getDynamicRange() {
        return this.f2424c;
    }

    public Range<Integer> getExpectedFrameRate() {
        return this.f2425d;
    }

    public Size getResolution() {
        return this.f2423b;
    }

    public int getSessionType() {
        return this.f2428g;
    }

    public boolean invalidate() {
        willNotProvideSurface();
        return this.f2432k.set(null);
    }

    public boolean isPrimary() {
        return this.f2427f;
    }

    public boolean isServiced() {
        return this.f2429h.isDone();
    }

    public final CallbackToFutureAdapter.a k(Executor executor, Runnable runnable) {
        final AtomicReference atomicReference = new AtomicReference(null);
        n2.n.addCallback(CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.core.n3
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return SurfaceRequest.g(this.f3130a, atomicReference, aVar);
            }
        }), new e(runnable), executor);
        return (CallbackToFutureAdapter.a) androidx.core.util.i.checkNotNull((CallbackToFutureAdapter.a) atomicReference.get());
    }

    public void provideSurface(final Surface surface, Executor executor, final androidx.core.util.b bVar) {
        if (!surface.isValid()) {
            executor.execute(new Runnable() { // from class: androidx.camera.core.g3
                @Override // java.lang.Runnable
                public final void run() {
                    bVar.accept(SurfaceRequest.f.a(2, surface));
                }
            });
            return;
        }
        if (this.f2430i.set(surface) || this.f2429h.isCancelled()) {
            n2.n.addCallback(this.f2431j, new d(bVar, surface), executor);
            return;
        }
        androidx.core.util.i.checkState(this.f2429h.isDone());
        try {
            this.f2429h.get();
            executor.execute(new Runnable() { // from class: androidx.camera.core.h3
                @Override // java.lang.Runnable
                public final void run() {
                    bVar.accept(SurfaceRequest.f.a(3, surface));
                }
            });
        } catch (InterruptedException | ExecutionException unused) {
            executor.execute(new Runnable() { // from class: androidx.camera.core.i3
                @Override // java.lang.Runnable
                public final void run() {
                    bVar.accept(SurfaceRequest.f.a(4, surface));
                }
            });
        }
    }

    public void setTransformationInfoListener(Executor executor, final h hVar) {
        final g gVar;
        synchronized (this.f2422a) {
            this.f2436o = hVar;
            this.f2437p = executor;
            gVar = this.f2435n;
        }
        if (gVar != null) {
            executor.execute(new Runnable() { // from class: androidx.camera.core.f3
                @Override // java.lang.Runnable
                public final void run() {
                    hVar.onTransformationInfoUpdate(gVar);
                }
            });
        }
    }

    public void updateTransformationInfo(final g gVar) {
        final h hVar;
        Executor executor;
        synchronized (this.f2422a) {
            this.f2435n = gVar;
            hVar = this.f2436o;
            executor = this.f2437p;
        }
        if (hVar == null || executor == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: androidx.camera.core.e3
            @Override // java.lang.Runnable
            public final void run() {
                hVar.onTransformationInfoUpdate(gVar);
            }
        });
    }

    public boolean willNotProvideSurface() {
        return this.f2430i.setException(new DeferrableSurface.SurfaceUnavailableException("Surface request will not complete."));
    }

    public SurfaceRequest(Size size, CameraInternal cameraInternal, p0 p0Var, Range<Integer> range, Runnable runnable) {
        this(size, cameraInternal, true, p0Var, 0, range, runnable);
    }

    public SurfaceRequest(Size size, CameraInternal cameraInternal, boolean z10, p0 p0Var, int i10, Range<Integer> range, Runnable runnable) {
        this.f2422a = new Object();
        this.f2423b = size;
        this.f2426e = cameraInternal;
        this.f2427f = z10;
        androidx.core.util.i.checkArgument(p0Var.isFullySpecified(), "SurfaceRequest's DynamicRange must always be fully specified.");
        this.f2424c = p0Var;
        this.f2428g = i10;
        this.f2425d = range;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        ListenableFuture future = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.core.j3
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return SurfaceRequest.a(atomicReference, str, aVar);
            }
        });
        CallbackToFutureAdapter.a aVar = (CallbackToFutureAdapter.a) androidx.core.util.i.checkNotNull((CallbackToFutureAdapter.a) atomicReference.get());
        this.f2433l = aVar;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        ListenableFuture future2 = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.core.k3
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar2) {
                return SurfaceRequest.j(atomicReference2, str, aVar2);
            }
        });
        this.f2431j = future2;
        n2.n.addCallback(future2, new a(aVar, future), androidx.camera.core.impl.utils.executor.c.directExecutor());
        CallbackToFutureAdapter.a aVar2 = (CallbackToFutureAdapter.a) androidx.core.util.i.checkNotNull((CallbackToFutureAdapter.a) atomicReference2.get());
        final AtomicReference atomicReference3 = new AtomicReference(null);
        ListenableFuture future3 = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.core.l3
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar3) {
                return SurfaceRequest.c(atomicReference3, str, aVar3);
            }
        });
        this.f2429h = future3;
        this.f2430i = (CallbackToFutureAdapter.a) androidx.core.util.i.checkNotNull((CallbackToFutureAdapter.a) atomicReference3.get());
        b bVar = new b(size, 34);
        this.f2434m = bVar;
        ListenableFuture<Void> terminationFuture = bVar.getTerminationFuture();
        n2.n.addCallback(future3, new c(terminationFuture, aVar2, str), androidx.camera.core.impl.utils.executor.c.directExecutor());
        terminationFuture.addListener(new Runnable() { // from class: androidx.camera.core.m3
            @Override // java.lang.Runnable
            public final void run() {
                this.f3120a.f2429h.cancel(true);
            }
        }, androidx.camera.core.impl.utils.executor.c.directExecutor());
        this.f2432k = k(androidx.camera.core.impl.utils.executor.c.directExecutor(), runnable);
    }
}
