package androidx.camera.core.impl;

import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class DeferrableSurface {
    public static final Size SIZE_UNDEFINED = new Size(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final boolean f2610k = androidx.camera.core.e2.isDebugEnabled("DeferrableSurface");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicInteger f2611l = new AtomicInteger(0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AtomicInteger f2612m = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CallbackToFutureAdapter.a f2616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ListenableFuture f2617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CallbackToFutureAdapter.a f2618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ListenableFuture f2619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Size f2620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Class f2622j;

    public static final class SurfaceClosedException extends Exception {
        DeferrableSurface mDeferrableSurface;

        public SurfaceClosedException(String str, DeferrableSurface deferrableSurface) {
            super(str);
            this.mDeferrableSurface = deferrableSurface;
        }

        public DeferrableSurface getDeferrableSurface() {
            return this.mDeferrableSurface;
        }
    }

    public static final class SurfaceUnavailableException extends Exception {
        public SurfaceUnavailableException(String str) {
            super(str);
        }
    }

    public DeferrableSurface() {
        this(SIZE_UNDEFINED, 0);
    }

    public static /* synthetic */ Object a(DeferrableSurface deferrableSurface, CallbackToFutureAdapter.a aVar) {
        synchronized (deferrableSurface.f2613a) {
            deferrableSurface.f2616d = aVar;
        }
        return "DeferrableSurface-termination(" + deferrableSurface + ")";
    }

    public static /* synthetic */ Object b(DeferrableSurface deferrableSurface, CallbackToFutureAdapter.a aVar) {
        synchronized (deferrableSurface.f2613a) {
            deferrableSurface.f2618f = aVar;
        }
        return "DeferrableSurface-close(" + deferrableSurface + ")";
    }

    public static /* synthetic */ void c(DeferrableSurface deferrableSurface, String str) {
        deferrableSurface.getClass();
        try {
            deferrableSurface.f2617e.get();
            deferrableSurface.d("Surface terminated", f2612m.decrementAndGet(), f2611l.get());
        } catch (Exception e10) {
            androidx.camera.core.e2.e("DeferrableSurface", "Unexpected surface termination for " + deferrableSurface + "\nStack Trace:\n" + str);
            synchronized (deferrableSurface.f2613a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", deferrableSurface, Boolean.valueOf(deferrableSurface.f2615c), Integer.valueOf(deferrableSurface.f2614b)), e10);
            }
        }
    }

    public void close() {
        CallbackToFutureAdapter.a aVar;
        synchronized (this.f2613a) {
            try {
                if (this.f2615c) {
                    aVar = null;
                } else {
                    this.f2615c = true;
                    this.f2618f.set(null);
                    if (this.f2614b == 0) {
                        aVar = this.f2616d;
                        this.f2616d = null;
                    } else {
                        aVar = null;
                    }
                    if (androidx.camera.core.e2.isDebugEnabled("DeferrableSurface")) {
                        androidx.camera.core.e2.d("DeferrableSurface", "surface closed,  useCount=" + this.f2614b + " closed=true " + this);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            aVar.set(null);
        }
    }

    public final void d(String str, int i10, int i11) {
        if (!f2610k && androidx.camera.core.e2.isDebugEnabled("DeferrableSurface")) {
            androidx.camera.core.e2.d("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        androidx.camera.core.e2.d("DeferrableSurface", str + "[total_surfaces=" + i10 + ", used_surfaces=" + i11 + "](" + this + "}");
    }

    public void decrementUseCount() {
        CallbackToFutureAdapter.a aVar;
        synchronized (this.f2613a) {
            try {
                int i10 = this.f2614b;
                if (i10 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i11 = i10 - 1;
                this.f2614b = i11;
                if (i11 == 0 && this.f2615c) {
                    aVar = this.f2616d;
                    this.f2616d = null;
                } else {
                    aVar = null;
                }
                if (androidx.camera.core.e2.isDebugEnabled("DeferrableSurface")) {
                    androidx.camera.core.e2.d("DeferrableSurface", "use count-1,  useCount=" + this.f2614b + " closed=" + this.f2615c + " " + this);
                    if (this.f2614b == 0) {
                        d("Surface no longer in use", f2612m.get(), f2611l.decrementAndGet());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            aVar.set(null);
        }
    }

    public ListenableFuture<Void> getCloseFuture() {
        return n2.n.nonCancellationPropagating(this.f2619g);
    }

    public Class<?> getContainerClass() {
        return this.f2622j;
    }

    public Size getPrescribedSize() {
        return this.f2620h;
    }

    public int getPrescribedStreamFormat() {
        return this.f2621i;
    }

    public final ListenableFuture<Surface> getSurface() {
        synchronized (this.f2613a) {
            try {
                if (this.f2615c) {
                    return n2.n.immediateFailedFuture(new SurfaceClosedException("DeferrableSurface already closed.", this));
                }
                return provideSurface();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public ListenableFuture<Void> getTerminationFuture() {
        return n2.n.nonCancellationPropagating(this.f2617e);
    }

    public int getUseCount() {
        int i10;
        synchronized (this.f2613a) {
            i10 = this.f2614b;
        }
        return i10;
    }

    public void incrementUseCount() throws SurfaceClosedException {
        synchronized (this.f2613a) {
            try {
                int i10 = this.f2614b;
                if (i10 == 0 && this.f2615c) {
                    throw new SurfaceClosedException("Cannot begin use on a closed surface.", this);
                }
                this.f2614b = i10 + 1;
                if (androidx.camera.core.e2.isDebugEnabled("DeferrableSurface")) {
                    if (this.f2614b == 1) {
                        d("New surface in use", f2612m.get(), f2611l.incrementAndGet());
                    }
                    androidx.camera.core.e2.d("DeferrableSurface", "use count+1, useCount=" + this.f2614b + " " + this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean isClosed() {
        boolean z10;
        synchronized (this.f2613a) {
            z10 = this.f2615c;
        }
        return z10;
    }

    public abstract ListenableFuture<Surface> provideSurface();

    public void setContainerClass(Class<?> cls) {
        this.f2622j = cls;
    }

    public DeferrableSurface(Size size, int i10) {
        this.f2613a = new Object();
        this.f2614b = 0;
        this.f2615c = false;
        this.f2620h = size;
        this.f2621i = i10;
        ListenableFuture future = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.core.impl.n1
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return DeferrableSurface.a(this.f2795a, aVar);
            }
        });
        this.f2617e = future;
        this.f2619g = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.b() { // from class: androidx.camera.core.impl.o1
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.b
            public final Object attachCompleter(CallbackToFutureAdapter.a aVar) {
                return DeferrableSurface.b(this.f2815a, aVar);
            }
        });
        if (androidx.camera.core.e2.isDebugEnabled("DeferrableSurface")) {
            d("Surface created", f2612m.incrementAndGet(), f2611l.get());
            final String stackTraceString = Log.getStackTraceString(new Exception());
            future.addListener(new Runnable() { // from class: androidx.camera.core.impl.p1
                @Override // java.lang.Runnable
                public final void run() {
                    DeferrableSurface.c(this.f2833a, stackTraceString);
                }
            }, androidx.camera.core.impl.utils.executor.c.directExecutor());
        }
    }
}
