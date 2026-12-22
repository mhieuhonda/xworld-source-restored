package androidx.compose.foundation;

import android.graphics.Rect;
import android.view.SurfaceHolder;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c extends BaseAndroidExternalSurfaceState implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4778g;

    public c(@NotNull CoroutineScope coroutineScope) {
        super(coroutineScope);
        this.f4777f = -1;
        this.f4778g = -1;
    }

    public final int getLastHeight() {
        return this.f4778g;
    }

    public final int getLastWidth() {
        return this.f4777f;
    }

    public final void setLastHeight(int i10) {
        this.f4778g = i10;
    }

    public final void setLastWidth(int i10) {
        this.f4777f = i10;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(@NotNull SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        if (this.f4777f == i11 && this.f4778g == i12) {
            return;
        }
        this.f4777f = i11;
        this.f4778g = i12;
        dispatchSurfaceChanged(surfaceHolder.getSurface(), i11, i12);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(@NotNull SurfaceHolder surfaceHolder) {
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        this.f4777f = surfaceFrame.width();
        this.f4778g = surfaceFrame.height();
        dispatchSurfaceCreated(surfaceHolder.getSurface(), this.f4777f, this.f4778g);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(@NotNull SurfaceHolder surfaceHolder) {
        dispatchSurfaceDestroyed(surfaceHolder.getSurface());
    }
}
