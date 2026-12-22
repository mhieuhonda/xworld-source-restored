package k2;

import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.s3;
import androidx.camera.core.z1;
import androidx.camera.core.z2;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class i0 implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h2 f29888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u0 f29889b;

    public i0(h2 h2Var) {
        this.f29888a = h2Var;
    }

    public static /* synthetic */ void a(i0 i0Var, h2.a aVar, h2 h2Var) {
        i0Var.getClass();
        aVar.onImageAvailable(i0Var);
    }

    @Override // androidx.camera.core.impl.h2
    public z1 acquireLatestImage() {
        return d(this.f29888a.acquireLatestImage());
    }

    @Override // androidx.camera.core.impl.h2
    public z1 acquireNextImage() {
        return d(this.f29888a.acquireNextImage());
    }

    public void b(u0 u0Var) {
        androidx.core.util.i.checkState(this.f29889b == null, "Pending request should be null");
        this.f29889b = u0Var;
    }

    public void c() {
        this.f29889b = null;
    }

    @Override // androidx.camera.core.impl.h2
    public void clearOnImageAvailableListener() {
        this.f29888a.clearOnImageAvailableListener();
    }

    @Override // androidx.camera.core.impl.h2
    public void close() {
        this.f29888a.close();
    }

    public final z1 d(z1 z1Var) {
        if (z1Var == null) {
            return null;
        }
        s3 s3VarEmptyBundle = this.f29889b == null ? s3.emptyBundle() : s3.create(new Pair(this.f29889b.i(), this.f29889b.h().get(0)));
        this.f29889b = null;
        return new z2(z1Var, new Size(z1Var.getWidth(), z1Var.getHeight()), new o2.b(new v2.l(s3VarEmptyBundle, z1Var.getImageInfo().getTimestamp())));
    }

    @Override // androidx.camera.core.impl.h2
    public int getHeight() {
        return this.f29888a.getHeight();
    }

    @Override // androidx.camera.core.impl.h2
    public int getImageFormat() {
        return this.f29888a.getImageFormat();
    }

    @Override // androidx.camera.core.impl.h2
    public int getMaxImages() {
        return this.f29888a.getMaxImages();
    }

    @Override // androidx.camera.core.impl.h2
    public Surface getSurface() {
        return this.f29888a.getSurface();
    }

    @Override // androidx.camera.core.impl.h2
    public int getWidth() {
        return this.f29888a.getWidth();
    }

    @Override // androidx.camera.core.impl.h2
    public void setOnImageAvailableListener(final h2.a aVar, Executor executor) {
        this.f29888a.setOnImageAvailableListener(new h2.a() { // from class: k2.h0
            @Override // androidx.camera.core.impl.h2.a
            public final void onImageAvailable(h2 h2Var) {
                i0.a(this.f29875a, aVar, h2Var);
            }
        }, executor);
    }
}
