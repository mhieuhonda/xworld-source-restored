package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.SurfaceRequest;

/* JADX INFO: loaded from: classes.dex */
public final class m extends SurfaceRequest.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f3111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Matrix f3115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3116f;

    public m(Rect rect, int i10, int i11, boolean z10, Matrix matrix, boolean z11) {
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f3111a = rect;
        this.f3112b = i10;
        this.f3113c = i11;
        this.f3114d = z10;
        if (matrix == null) {
            throw new NullPointerException("Null getSensorToBufferTransform");
        }
        this.f3115e = matrix;
        this.f3116f = z11;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SurfaceRequest.g) {
            SurfaceRequest.g gVar = (SurfaceRequest.g) obj;
            if (this.f3111a.equals(gVar.getCropRect()) && this.f3112b == gVar.getRotationDegrees() && this.f3113c == gVar.getTargetRotation() && this.f3114d == gVar.hasCameraTransform() && this.f3115e.equals(gVar.getSensorToBufferTransform()) && this.f3116f == gVar.isMirroring()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.SurfaceRequest.g
    public Rect getCropRect() {
        return this.f3111a;
    }

    @Override // androidx.camera.core.SurfaceRequest.g
    public int getRotationDegrees() {
        return this.f3112b;
    }

    @Override // androidx.camera.core.SurfaceRequest.g
    public Matrix getSensorToBufferTransform() {
        return this.f3115e;
    }

    @Override // androidx.camera.core.SurfaceRequest.g
    public int getTargetRotation() {
        return this.f3113c;
    }

    @Override // androidx.camera.core.SurfaceRequest.g
    public boolean hasCameraTransform() {
        return this.f3114d;
    }

    public int hashCode() {
        return ((((((((((this.f3111a.hashCode() ^ 1000003) * 1000003) ^ this.f3112b) * 1000003) ^ this.f3113c) * 1000003) ^ (this.f3114d ? 1231 : 1237)) * 1000003) ^ this.f3115e.hashCode()) * 1000003) ^ (this.f3116f ? 1231 : 1237);
    }

    @Override // androidx.camera.core.SurfaceRequest.g
    public boolean isMirroring() {
        return this.f3116f;
    }

    public String toString() {
        return "TransformationInfo{getCropRect=" + this.f3111a + ", getRotationDegrees=" + this.f3112b + ", getTargetRotation=" + this.f3113c + ", hasCameraTransform=" + this.f3114d + ", getSensorToBufferTransform=" + this.f3115e + ", isMirroring=" + this.f3116f + "}";
    }
}
