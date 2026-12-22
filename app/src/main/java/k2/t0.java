package k2;

import android.graphics.Bitmap;
import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.e2;
import androidx.camera.core.impl.g3;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.q1;
import androidx.camera.core.z1;
import java.util.List;
import java.util.concurrent.Executor;
import k2.a0;
import k2.j;
import k2.t0;

/* JADX INFO: loaded from: classes.dex */
public class t0 implements androidx.camera.core.processing.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f29920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.camera.core.processing.y f29921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CameraCharacteristics f29922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f29923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.camera.core.processing.b0 f29924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.camera.core.processing.b0 f29925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.camera.core.processing.b0 f29926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.camera.core.processing.b0 f29927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.camera.core.processing.b0 f29928i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.camera.core.processing.b0 f29929j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.camera.core.processing.b0 f29930k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.camera.core.processing.b0 f29931l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.camera.core.processing.b0 f29932m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final g3 f29933n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f29934o;

    public static abstract class a {
        public static a e(int i10, List list) {
            return new f(new androidx.camera.core.processing.u(), new androidx.camera.core.processing.u(), i10, list);
        }

        public abstract androidx.camera.core.processing.u a();

        public abstract int b();

        public abstract List c();

        public abstract androidx.camera.core.processing.u d();
    }

    public static abstract class b {
        public static b c(u0 u0Var, z1 z1Var) {
            return new g(u0Var, z1Var);
        }

        public abstract z1 a();

        public abstract u0 b();
    }

    public t0(Executor executor, CameraCharacteristics cameraCharacteristics, androidx.camera.core.processing.y yVar) {
        this(executor, cameraCharacteristics, yVar, q2.c.getAll());
    }

    public static /* synthetic */ void b(final t0 t0Var, final b bVar) {
        t0Var.getClass();
        if (bVar.b().k()) {
            bVar.a().close();
        } else {
            t0Var.f29920a.execute(new Runnable() { // from class: k2.o0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f29905a.k(bVar);
                }
            });
        }
    }

    public static /* synthetic */ void d(final t0 t0Var, final b bVar) {
        t0Var.getClass();
        if (!bVar.b().k()) {
            t0Var.f29920a.execute(new Runnable() { // from class: k2.n0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f29902a.m(bVar);
                }
            });
        } else {
            e2.w("ProcessingNode", "The postview image is closed due to request aborted");
            bVar.a().close();
        }
    }

    public final androidx.camera.core.processing.c0 i(androidx.camera.core.processing.c0 c0Var, int i10) {
        androidx.core.util.i.checkState(ImageUtil.isJpegFormats(c0Var.getFormat()));
        androidx.camera.core.processing.c0 c0Var2 = (androidx.camera.core.processing.c0) this.f29928i.apply(c0Var);
        androidx.camera.core.processing.b0 b0Var = this.f29932m;
        if (b0Var != null) {
            c0Var2 = (androidx.camera.core.processing.c0) b0Var.apply(c0Var2);
        }
        return (androidx.camera.core.processing.c0) this.f29926g.apply(j.b.of(c0Var2, i10));
    }

    public z1 j(b bVar) {
        u0 u0VarB = bVar.b();
        androidx.camera.core.processing.c0 c0Var = (androidx.camera.core.processing.c0) this.f29924e.apply(bVar);
        List listC = this.f29923d.c();
        androidx.core.util.i.checkArgument(!listC.isEmpty());
        int iIntValue = ((Integer) listC.get(0)).intValue();
        if ((c0Var.getFormat() == 35 || this.f29932m != null || this.f29934o) && iIntValue == 256) {
            androidx.camera.core.processing.c0 c0VarI = (androidx.camera.core.processing.c0) this.f29925f.apply(a0.a.c(c0Var, u0VarB.c()));
            if (this.f29932m != null) {
                c0VarI = i(c0VarI, u0VarB.c());
            }
            c0Var = (androidx.camera.core.processing.c0) this.f29930k.apply(c0VarI);
        }
        z1 z1Var = (z1) this.f29929j.apply(c0Var);
        if (listC.size() > 1) {
            u0VarB.j().n(z1Var.getFormat(), true);
        }
        return z1Var;
    }

    public void k(b bVar) {
        final u0 u0VarB = bVar.b();
        try {
            boolean z10 = true;
            if (this.f29923d.c().size() <= 1) {
                z10 = false;
            }
            if (bVar.b().l()) {
                final z1 z1VarJ = j(bVar);
                androidx.camera.core.impl.utils.executor.c.mainThreadExecutor().execute(new Runnable() { // from class: k2.p0
                    @Override // java.lang.Runnable
                    public final void run() {
                        u0VarB.q(z1VarJ);
                    }
                });
                return;
            }
            final q1.h hVarL = l(bVar);
            if (z10 && !u0VarB.j().l()) {
                return;
            }
            androidx.camera.core.impl.utils.executor.c.mainThreadExecutor().execute(new Runnable() { // from class: k2.q0
                @Override // java.lang.Runnable
                public final void run() {
                    u0VarB.p(hVarL);
                }
            });
        } catch (ImageCaptureException e10) {
            n(u0VarB, e10);
        } catch (OutOfMemoryError e11) {
            n(u0VarB, new ImageCaptureException(0, "Processing failed due to low memory.", e11));
        } catch (RuntimeException e12) {
            n(u0VarB, new ImageCaptureException(0, "Processing failed.", e12));
        }
    }

    public q1.h l(b bVar) {
        List listC = this.f29923d.c();
        androidx.core.util.i.checkArgument(!listC.isEmpty());
        Integer num = (Integer) listC.get(0);
        int iIntValue = num.intValue();
        androidx.core.util.i.checkArgument(ImageUtil.isJpegFormats(iIntValue) || ImageUtil.isRawFormats(iIntValue), String.format("On-disk capture only support JPEG and JPEG/R and RAW output formats. Output format: %s", num));
        u0 u0VarB = bVar.b();
        u0VarB.d();
        androidx.core.util.i.checkArgument(false, "OutputFileOptions cannot be empty");
        androidx.camera.core.processing.c0 c0Var = (androidx.camera.core.processing.c0) this.f29924e.apply(bVar);
        if (listC.size() <= 1) {
            if (iIntValue != 32) {
                u0VarB.d();
                throw null;
            }
            u0VarB.d();
            throw null;
        }
        u0VarB.d();
        androidx.core.util.i.checkArgument(false, "The number of OutputFileOptions for simultaneous capture should be at least two");
        if (c0Var.getFormat() != 32) {
            u0VarB.f();
            throw null;
        }
        u0VarB.d();
        throw null;
    }

    public void m(b bVar) {
        final u0 u0VarB = bVar.b();
        try {
            androidx.camera.core.processing.c0 c0Var = (androidx.camera.core.processing.c0) this.f29924e.apply(bVar);
            int format = c0Var.getFormat();
            androidx.core.util.i.checkArgument(format == 35 || format == 256 || format == 4101, String.format("Postview only supports to convert YUV, JPEG and JPEG_R format image to the postview output bitmap. Image format: %s", Integer.valueOf(format)));
            final Bitmap bitmap = (Bitmap) this.f29931l.apply(c0Var);
            androidx.camera.core.impl.utils.executor.c.mainThreadExecutor().execute(new Runnable() { // from class: k2.r0
                @Override // java.lang.Runnable
                public final void run() {
                    u0VarB.s(bitmap);
                }
            });
        } catch (Exception e10) {
            bVar.a().close();
            e2.e("ProcessingNode", "process postview input packet failed.", e10);
        }
    }

    public final void n(final u0 u0Var, final ImageCaptureException imageCaptureException) {
        androidx.camera.core.impl.utils.executor.c.mainThreadExecutor().execute(new Runnable() { // from class: k2.s0
            @Override // java.lang.Runnable
            public final void run() {
                u0Var.t(imageCaptureException);
            }
        });
    }

    public t0(Executor executor, CameraCharacteristics cameraCharacteristics, androidx.camera.core.processing.y yVar, g3 g3Var) {
        if (q2.c.get(LowMemoryQuirk.class) != null) {
            this.f29920a = androidx.camera.core.impl.utils.executor.c.newSequentialExecutor(executor);
        } else {
            this.f29920a = executor;
        }
        this.f29921b = yVar;
        this.f29922c = cameraCharacteristics;
        this.f29933n = g3Var;
        this.f29934o = g3Var.contains(IncorrectJpegMetadataQuirk.class);
    }

    @Override // androidx.camera.core.processing.z
    public Void transform(a aVar) {
        this.f29923d = aVar;
        aVar.a().setListener(new androidx.core.util.b() { // from class: k2.l0
            @Override // androidx.core.util.b
            public final void accept(Object obj) {
                t0.b(this.f29897a, (t0.b) obj);
            }
        });
        aVar.d().setListener(new androidx.core.util.b() { // from class: k2.m0
            @Override // androidx.core.util.b
            public final void accept(Object obj) {
                t0.d(this.f29900a, (t0.b) obj);
            }
        });
        this.f29924e = new k0();
        this.f29925f = new a0(this.f29933n);
        this.f29928i = new d0();
        this.f29926g = new j();
        this.f29927h = new e0();
        this.f29929j = new g0();
        this.f29931l = new z();
        if (aVar.b() == 35 || this.f29921b != null || this.f29934o) {
            this.f29930k = new f0();
        }
        androidx.camera.core.processing.y yVar = this.f29921b;
        if (yVar == null) {
            return null;
        }
        this.f29932m = new k(yVar);
        return null;
    }

    @Override // androidx.camera.core.processing.z
    public void release() {
    }
}
