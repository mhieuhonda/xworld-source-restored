package k2;

import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.a2;
import androidx.camera.core.b2;
import androidx.camera.core.e2;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.i2;
import androidx.camera.core.u0;
import androidx.camera.core.w2;
import androidx.camera.core.z1;
import j$.util.Objects;
import java.util.List;
import k2.a1;
import k2.t0;
import k2.x;

/* JADX INFO: loaded from: classes.dex */
public class x implements androidx.camera.core.processing.z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w2 f29953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public w2 f29954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w2 f29955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t0.a f29956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f29957f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u0 f29952a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i0 f29958g = null;

    public class a extends androidx.camera.core.impl.r {
        public a() {
        }

        public static /* synthetic */ void a(a aVar) {
            u0 u0Var = x.this.f29952a;
            if (u0Var != null) {
                u0Var.o();
            }
        }

        public static /* synthetic */ void b(a aVar, int i10) {
            u0 u0Var = x.this.f29952a;
            if (u0Var != null) {
                u0Var.n(i10);
            }
        }

        @Override // androidx.camera.core.impl.r
        public void onCaptureProcessProgressed(int i10, final int i11) {
            androidx.camera.core.impl.utils.executor.c.mainThreadExecutor().execute(new Runnable() { // from class: k2.v
                @Override // java.lang.Runnable
                public final void run() {
                    x.a.b(this.f29947a, i11);
                }
            });
        }

        @Override // androidx.camera.core.impl.r
        public void onCaptureStarted(int i10) {
            androidx.camera.core.impl.utils.executor.c.mainThreadExecutor().execute(new Runnable() { // from class: k2.w
                @Override // java.lang.Runnable
                public final void run() {
                    x.a.a(this.f29950a);
                }
            });
        }
    }

    public class b implements n2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ u0 f29960a;

        public b(u0 u0Var) {
            this.f29960a = u0Var;
        }

        @Override // n2.c
        public void onFailure(Throwable th2) {
            androidx.camera.core.impl.utils.z.checkMainThread();
            if (this.f29960a == x.this.f29952a) {
                e2.w("CaptureNode", "request aborted, id=" + x.this.f29952a.getRequestId());
                if (x.this.f29958g != null) {
                    x.this.f29958g.c();
                }
                x.this.f29952a = null;
            }
        }

        @Override // n2.c
        public void onSuccess(Void r12) {
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.camera.core.impl.r f29963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public DeferrableSurface f29964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public DeferrableSurface f29965d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.camera.core.impl.r f29962a = new a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public DeferrableSurface f29966e = null;

        public class a extends androidx.camera.core.impl.r {
            public a() {
            }
        }

        public static c n(Size size, int i10, List list, boolean z10, a2 a2Var, j0 j0Var) {
            return new k2.b(size, i10, list, z10, a2Var, j0Var, new androidx.camera.core.processing.u(), new androidx.camera.core.processing.u());
        }

        public androidx.camera.core.impl.r a() {
            return this.f29962a;
        }

        public abstract androidx.camera.core.processing.u b();

        public abstract a2 c();

        public abstract int d();

        public abstract List e();

        public abstract j0 f();

        public DeferrableSurface g() {
            return this.f29966e;
        }

        public abstract androidx.camera.core.processing.u h();

        public androidx.camera.core.impl.r i() {
            return this.f29963b;
        }

        public DeferrableSurface j() {
            return this.f29965d;
        }

        public abstract Size k();

        public DeferrableSurface l() {
            DeferrableSurface deferrableSurface = this.f29964c;
            Objects.requireNonNull(deferrableSurface);
            return deferrableSurface;
        }

        public abstract boolean m();

        public void o(androidx.camera.core.impl.r rVar) {
            this.f29962a = rVar;
        }

        public void p(Surface surface, Size size, int i10) {
            this.f29966e = new i2(surface, size, i10);
        }

        public void q(androidx.camera.core.impl.r rVar) {
            this.f29963b = rVar;
        }

        public void r(Surface surface) {
            androidx.core.util.i.checkState(this.f29965d == null, "The secondary surface is already set.");
            this.f29965d = new i2(surface, k(), d());
        }

        public void s(Surface surface) {
            androidx.core.util.i.checkState(this.f29964c == null, "The surface is already set.");
            this.f29964c = new i2(surface, k(), d());
        }
    }

    public static /* synthetic */ void a(x xVar, h2 h2Var) {
        xVar.getClass();
        try {
            z1 z1VarAcquireLatestImage = h2Var.acquireLatestImage();
            if (z1VarAcquireLatestImage != null) {
                xVar.j(z1VarAcquireLatestImage);
                return;
            }
            u0 u0Var = xVar.f29952a;
            if (u0Var != null) {
                xVar.n(a1.a.c(u0Var.getRequestId(), new ImageCaptureException(2, "Failed to acquire latest image", null)));
            }
        } catch (IllegalStateException e10) {
            u0 u0Var2 = xVar.f29952a;
            if (u0Var2 != null) {
                xVar.n(a1.a.c(u0Var2.getRequestId(), new ImageCaptureException(2, "Failed to acquire latest image", e10)));
            }
        }
    }

    public static /* synthetic */ void b(x xVar, u0 u0Var) {
        xVar.k(u0Var);
        xVar.f29958g.b(u0Var);
    }

    public static /* synthetic */ void d(w2 w2Var) {
        if (w2Var != null) {
            w2Var.safeClose();
        }
    }

    public static /* synthetic */ void e(x xVar, h2 h2Var) {
        xVar.getClass();
        try {
            z1 z1VarAcquireLatestImage = h2Var.acquireLatestImage();
            if (z1VarAcquireLatestImage != null) {
                xVar.l(z1VarAcquireLatestImage);
            }
        } catch (IllegalStateException e10) {
            e2.e("CaptureNode", "Failed to acquire latest image of postview", e10);
        }
    }

    public static /* synthetic */ void f(w2 w2Var) {
        if (w2Var != null) {
            w2Var.safeClose();
        }
    }

    public static h2 h(a2 a2Var, int i10, int i11, int i12) {
        return a2Var != null ? a2Var.a(i10, i11, i12, 4, 0L) : b2.createIsolatedReader(i10, i11, i12, 4);
    }

    public int getCapacity() {
        androidx.camera.core.impl.utils.z.checkMainThread();
        androidx.core.util.i.checkState(this.f29953b != null, "The ImageReader is not initialized.");
        return this.f29953b.getCapacity();
    }

    public w2 getSafeCloseImageReaderProxy() {
        w2 w2Var = this.f29953b;
        Objects.requireNonNull(w2Var);
        return w2Var;
    }

    public final void i(z1 z1Var) {
        u0 u0Var;
        u0 u0Var2;
        androidx.camera.core.impl.utils.z.checkMainThread();
        t0.a aVar = this.f29956e;
        Objects.requireNonNull(aVar);
        aVar.a().accept(t0.b.c(this.f29952a, z1Var));
        u0 u0Var3 = this.f29952a;
        c cVar = this.f29957f;
        boolean z10 = cVar != null && cVar.e().size() > 1;
        if (z10 && (u0Var2 = this.f29952a) != null) {
            u0Var2.j().n(z1Var.getFormat(), true);
        }
        if (!z10 || ((u0Var = this.f29952a) != null && u0Var.j().l())) {
            this.f29952a = null;
        }
        u0Var3.r();
    }

    public void j(z1 z1Var) {
        androidx.camera.core.impl.utils.z.checkMainThread();
        if (this.f29952a == null) {
            e2.w("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + z1Var);
            z1Var.close();
            return;
        }
        if (((Integer) z1Var.getImageInfo().getTagBundle().getTag(this.f29952a.i())) != null) {
            i(z1Var);
        } else {
            e2.w("CaptureNode", "Discarding ImageProxy which was acquired for aborted request");
            z1Var.close();
        }
    }

    public void k(u0 u0Var) {
        androidx.camera.core.impl.utils.z.checkMainThread();
        androidx.core.util.i.checkState(u0Var.h().size() == 1, "only one capture stage is supported.");
        androidx.core.util.i.checkState(getCapacity() > 0, "Too many acquire images. Close image to be able to process next.");
        this.f29952a = u0Var;
        n2.n.addCallback(u0Var.a(), new b(u0Var), androidx.camera.core.impl.utils.executor.c.directExecutor());
    }

    public final void l(z1 z1Var) {
        if (this.f29952a == null) {
            e2.w("CaptureNode", "Postview image is closed due to request completed or aborted");
            z1Var.close();
        } else {
            t0.a aVar = this.f29956e;
            Objects.requireNonNull(aVar);
            aVar.d().accept(t0.b.c(this.f29952a, z1Var));
        }
    }

    public final void m(c cVar, final w2 w2Var, final w2 w2Var2, final w2 w2Var3) {
        cVar.l().close();
        cVar.l().getTerminationFuture().addListener(new Runnable() { // from class: k2.r
            @Override // java.lang.Runnable
            public final void run() {
                w2Var.safeClose();
            }
        }, androidx.camera.core.impl.utils.executor.c.mainThreadExecutor());
        if (cVar.g() != null) {
            cVar.g().close();
            cVar.g().getTerminationFuture().addListener(new Runnable() { // from class: k2.s
                @Override // java.lang.Runnable
                public final void run() {
                    x.f(w2Var3);
                }
            }, androidx.camera.core.impl.utils.executor.c.mainThreadExecutor());
        }
        if (cVar.e().size() <= 1 || cVar.j() == null) {
            return;
        }
        cVar.j().close();
        cVar.j().getTerminationFuture().addListener(new Runnable() { // from class: k2.t
            @Override // java.lang.Runnable
            public final void run() {
                x.d(w2Var2);
            }
        }, androidx.camera.core.impl.utils.executor.c.mainThreadExecutor());
    }

    public void n(a1.a aVar) {
        androidx.camera.core.impl.utils.z.checkMainThread();
        u0 u0Var = this.f29952a;
        if (u0Var == null || u0Var.getRequestId() != aVar.b()) {
            return;
        }
        this.f29952a.m(aVar.a());
    }

    public final void o(h2 h2Var) {
        h2Var.setOnImageAvailableListener(new h2.a() { // from class: k2.u
            @Override // androidx.camera.core.impl.h2.a
            public final void onImageAvailable(h2 h2Var2) {
                x.a(this.f29935a, h2Var2);
            }
        }, androidx.camera.core.impl.utils.executor.c.mainThreadExecutor());
    }

    @Override // androidx.camera.core.processing.z
    public void release() {
        androidx.camera.core.impl.utils.z.checkMainThread();
        c cVar = this.f29957f;
        Objects.requireNonNull(cVar);
        w2 w2Var = this.f29953b;
        Objects.requireNonNull(w2Var);
        m(cVar, w2Var, this.f29954c, this.f29955d);
    }

    public void setOnImageCloseListener(u0.a aVar) {
        androidx.camera.core.impl.utils.z.checkMainThread();
        androidx.core.util.i.checkState(this.f29953b != null, "The ImageReader is not initialized.");
        this.f29953b.setOnImageCloseListener(aVar);
    }

    @Override // androidx.camera.core.processing.z
    public t0.a transform(c cVar) {
        h2 h2Var;
        androidx.camera.core.h2 h2Var2;
        androidx.core.util.b bVar;
        androidx.camera.core.impl.r rVarCreateComboCallback;
        h2 h2Var3;
        androidx.core.util.i.checkState(this.f29957f == null && this.f29953b == null, "CaptureNode does not support recreation yet.");
        this.f29957f = cVar;
        Size sizeK = cVar.k();
        int iD = cVar.d();
        boolean zM = cVar.m();
        androidx.camera.core.impl.r aVar = new a();
        boolean z10 = cVar.e().size() > 1;
        if (zM) {
            cVar.c();
            i0 i0Var = new i0(h(null, sizeK.getWidth(), sizeK.getHeight(), iD));
            this.f29958g = i0Var;
            h2Var = i0Var;
            h2Var2 = null;
            bVar = new androidx.core.util.b() { // from class: k2.o
                @Override // androidx.core.util.b
                public final void accept(Object obj) {
                    x.b(this.f29904a, (u0) obj);
                }
            };
            rVarCreateComboCallback = null;
        } else {
            cVar.c();
            if (z10) {
                androidx.camera.core.h2 h2Var4 = new androidx.camera.core.h2(sizeK.getWidth(), sizeK.getHeight(), 256, 4);
                androidx.camera.core.impl.r rVarCreateComboCallback2 = androidx.camera.core.impl.s.createComboCallback(aVar, h2Var4.getCameraCaptureCallback());
                h2Var2 = new androidx.camera.core.h2(sizeK.getWidth(), sizeK.getHeight(), 32, 4);
                rVarCreateComboCallback = androidx.camera.core.impl.s.createComboCallback(aVar, h2Var2.getCameraCaptureCallback());
                aVar = rVarCreateComboCallback2;
                h2Var3 = h2Var4;
            } else {
                androidx.camera.core.h2 h2Var5 = new androidx.camera.core.h2(sizeK.getWidth(), sizeK.getHeight(), iD, 4);
                aVar = androidx.camera.core.impl.s.createComboCallback(aVar, h2Var5.getCameraCaptureCallback());
                rVarCreateComboCallback = null;
                h2Var2 = null;
                h2Var3 = h2Var5;
            }
            bVar = new androidx.core.util.b() { // from class: k2.n
                @Override // androidx.core.util.b
                public final void accept(Object obj) {
                    this.f29901a.k((u0) obj);
                }
            };
            h2Var = h2Var3;
        }
        cVar.o(aVar);
        if (z10 && rVarCreateComboCallback != null) {
            cVar.q(rVarCreateComboCallback);
        }
        Surface surface = h2Var.getSurface();
        Objects.requireNonNull(surface);
        cVar.s(surface);
        this.f29953b = new w2(h2Var);
        o(h2Var);
        j0 j0VarF = cVar.f();
        if (j0VarF != null) {
            cVar.c();
            h2 h2VarH = h(null, j0VarF.getResolution().getWidth(), j0VarF.getResolution().getHeight(), j0VarF.getInputFormat());
            h2VarH.setOnImageAvailableListener(new h2.a() { // from class: k2.p
                @Override // androidx.camera.core.impl.h2.a
                public final void onImageAvailable(h2 h2Var6) {
                    x.e(this.f29907a, h2Var6);
                }
            }, androidx.camera.core.impl.utils.executor.c.mainThreadExecutor());
            this.f29955d = new w2(h2VarH);
            cVar.p(h2VarH.getSurface(), j0VarF.getResolution(), j0VarF.getInputFormat());
        }
        if (z10 && h2Var2 != null) {
            cVar.r(h2Var2.getSurface());
            this.f29954c = new w2(h2Var2);
            o(h2Var2);
        }
        cVar.h().setListener(bVar);
        cVar.b().setListener(new androidx.core.util.b() { // from class: k2.q
            @Override // androidx.core.util.b
            public final void accept(Object obj) {
                this.f29910a.n((a1.a) obj);
            }
        });
        t0.a aVarE = t0.a.e(cVar.d(), cVar.e());
        this.f29956e = aVarE;
        return aVarE;
    }
}
