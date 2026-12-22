package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.impl.h2;
import androidx.camera.core.u0;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class w2 implements androidx.camera.core.impl.h2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.camera.core.impl.h2 f3406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Surface f3407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u0.a f3408f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3403a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3404b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3405c = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u0.a f3409g = new u0.a() { // from class: androidx.camera.core.v2
        @Override // androidx.camera.core.u0.a
        public final void onImageClose(z1 z1Var) {
            w2.b(this.f3398a, z1Var);
        }
    };

    public w2(androidx.camera.core.impl.h2 h2Var) {
        this.f3406d = h2Var;
        this.f3407e = h2Var.getSurface();
    }

    public static /* synthetic */ void a(w2 w2Var, h2.a aVar, androidx.camera.core.impl.h2 h2Var) {
        w2Var.getClass();
        aVar.onImageAvailable(w2Var);
    }

    public static /* synthetic */ void b(w2 w2Var, z1 z1Var) {
        u0.a aVar;
        synchronized (w2Var.f3403a) {
            try {
                int i10 = w2Var.f3404b - 1;
                w2Var.f3404b = i10;
                if (w2Var.f3405c && i10 == 0) {
                    w2Var.close();
                }
                aVar = w2Var.f3408f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            aVar.onImageClose(z1Var);
        }
    }

    @Override // androidx.camera.core.impl.h2
    public z1 acquireLatestImage() {
        z1 z1VarC;
        synchronized (this.f3403a) {
            z1VarC = c(this.f3406d.acquireLatestImage());
        }
        return z1VarC;
    }

    @Override // androidx.camera.core.impl.h2
    public z1 acquireNextImage() {
        z1 z1VarC;
        synchronized (this.f3403a) {
            z1VarC = c(this.f3406d.acquireNextImage());
        }
        return z1VarC;
    }

    public final z1 c(z1 z1Var) {
        if (z1Var == null) {
            return null;
        }
        this.f3404b++;
        a3 a3Var = new a3(z1Var);
        a3Var.addOnImageCloseListener(this.f3409g);
        return a3Var;
    }

    @Override // androidx.camera.core.impl.h2
    public void clearOnImageAvailableListener() {
        synchronized (this.f3403a) {
            this.f3406d.clearOnImageAvailableListener();
        }
    }

    @Override // androidx.camera.core.impl.h2
    public void close() {
        synchronized (this.f3403a) {
            try {
                Surface surface = this.f3407e;
                if (surface != null) {
                    surface.release();
                }
                this.f3406d.close();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int getCapacity() {
        int maxImages;
        synchronized (this.f3403a) {
            maxImages = this.f3406d.getMaxImages() - this.f3404b;
        }
        return maxImages;
    }

    @Override // androidx.camera.core.impl.h2
    public int getHeight() {
        int height;
        synchronized (this.f3403a) {
            height = this.f3406d.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.h2
    public int getImageFormat() {
        int imageFormat;
        synchronized (this.f3403a) {
            imageFormat = this.f3406d.getImageFormat();
        }
        return imageFormat;
    }

    public androidx.camera.core.impl.h2 getImageReaderProxy() {
        androidx.camera.core.impl.h2 h2Var;
        synchronized (this.f3403a) {
            h2Var = this.f3406d;
        }
        return h2Var;
    }

    @Override // androidx.camera.core.impl.h2
    public int getMaxImages() {
        int maxImages;
        synchronized (this.f3403a) {
            maxImages = this.f3406d.getMaxImages();
        }
        return maxImages;
    }

    @Override // androidx.camera.core.impl.h2
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f3403a) {
            surface = this.f3406d.getSurface();
        }
        return surface;
    }

    @Override // androidx.camera.core.impl.h2
    public int getWidth() {
        int width;
        synchronized (this.f3403a) {
            width = this.f3406d.getWidth();
        }
        return width;
    }

    public boolean isClosed() {
        boolean z10;
        synchronized (this.f3403a) {
            z10 = this.f3405c;
        }
        return z10;
    }

    public void safeClose() {
        synchronized (this.f3403a) {
            try {
                this.f3405c = true;
                this.f3406d.clearOnImageAvailableListener();
                if (this.f3404b == 0) {
                    close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.h2
    public void setOnImageAvailableListener(final h2.a aVar, Executor executor) {
        synchronized (this.f3403a) {
            this.f3406d.setOnImageAvailableListener(new h2.a() { // from class: androidx.camera.core.u2
                @Override // androidx.camera.core.impl.h2.a
                public final void onImageAvailable(androidx.camera.core.impl.h2 h2Var) {
                    w2.a(this.f3394a, aVar, h2Var);
                }
            }, executor);
        }
    }

    public void setOnImageCloseListener(u0.a aVar) {
        synchronized (this.f3403a) {
            this.f3408f = aVar;
        }
    }
}
