package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes.dex */
public final class i2 extends DeferrableSurface {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Surface f2746n;

    public i2(Surface surface, Size size, int i10) {
        super(size, i10);
        this.f2746n = surface;
    }

    @Override // androidx.camera.core.impl.DeferrableSurface
    public ListenableFuture<Surface> provideSurface() {
        return n2.n.immediateFuture(this.f2746n);
    }

    public i2(Surface surface) {
        this.f2746n = surface;
    }
}
