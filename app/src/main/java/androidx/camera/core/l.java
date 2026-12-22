package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.SurfaceRequest;

/* JADX INFO: loaded from: classes.dex */
public final class l extends SurfaceRequest.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Surface f3090b;

    public l(int i10, Surface surface) {
        this.f3089a = i10;
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f3090b = surface;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SurfaceRequest.f) {
            SurfaceRequest.f fVar = (SurfaceRequest.f) obj;
            if (this.f3089a == fVar.getResultCode() && this.f3090b.equals(fVar.getSurface())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.SurfaceRequest.f
    public int getResultCode() {
        return this.f3089a;
    }

    @Override // androidx.camera.core.SurfaceRequest.f
    public Surface getSurface() {
        return this.f3090b;
    }

    public int hashCode() {
        return ((this.f3089a ^ 1000003) * 1000003) ^ this.f3090b.hashCode();
    }

    public String toString() {
        return "Result{resultCode=" + this.f3089a + ", surface=" + this.f3090b + "}";
    }
}
