package androidx.compose.foundation;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a extends BaseAndroidExternalSurfaceState implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Matrix f4773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Surface f4774h;

    public a(@NotNull CoroutineScope coroutineScope) {
        super(coroutineScope);
        this.f4772f = o4.u.Companion.m5767getZeroYbymL2g();
        this.f4773g = new Matrix();
    }

    @NotNull
    public final Matrix getMatrix() {
        return this.f4773g;
    }

    /* JADX INFO: renamed from: getSurfaceSize-YbymL2g, reason: not valid java name */
    public final long m375getSurfaceSizeYbymL2g() {
        return this.f4772f;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(@NotNull SurfaceTexture surfaceTexture, int i10, int i11) {
        if (!o4.u.m5760equalsimpl0(this.f4772f, o4.u.Companion.m5767getZeroYbymL2g())) {
            i10 = o4.u.m5762getWidthimpl(this.f4772f);
            i11 = o4.u.m5761getHeightimpl(this.f4772f);
            surfaceTexture.setDefaultBufferSize(i10, i11);
        }
        Surface surface = new Surface(surfaceTexture);
        this.f4774h = surface;
        dispatchSurfaceCreated(surface, i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(@NotNull SurfaceTexture surfaceTexture) {
        Surface surface = this.f4774h;
        Intrinsics.checkNotNull(surface);
        dispatchSurfaceDestroyed(surface);
        this.f4774h = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(@NotNull SurfaceTexture surfaceTexture, int i10, int i11) {
        if (!o4.u.m5760equalsimpl0(this.f4772f, o4.u.Companion.m5767getZeroYbymL2g())) {
            i10 = o4.u.m5762getWidthimpl(this.f4772f);
            i11 = o4.u.m5761getHeightimpl(this.f4772f);
            surfaceTexture.setDefaultBufferSize(i10, i11);
        }
        Surface surface = this.f4774h;
        Intrinsics.checkNotNull(surface);
        dispatchSurfaceChanged(surface, i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(@NotNull SurfaceTexture surfaceTexture) {
    }

    /* JADX INFO: renamed from: setSurfaceSize-ozmzZPI, reason: not valid java name */
    public final void m376setSurfaceSizeozmzZPI(long j10) {
        this.f4772f = j10;
    }
}
