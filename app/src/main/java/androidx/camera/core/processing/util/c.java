package androidx.camera.core.processing.util;

import android.opengl.EGLSurface;

/* JADX INFO: loaded from: classes.dex */
public final class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EGLSurface f3322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3324c;

    public c(EGLSurface eGLSurface, int i10, int i11) {
        if (eGLSurface == null) {
            throw new NullPointerException("Null eglSurface");
        }
        this.f3322a = eGLSurface;
        this.f3323b = i10;
        this.f3324c = i11;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f3322a.equals(fVar.getEglSurface()) && this.f3323b == fVar.getWidth() && this.f3324c == fVar.getHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.processing.util.f
    public EGLSurface getEglSurface() {
        return this.f3322a;
    }

    @Override // androidx.camera.core.processing.util.f
    public int getHeight() {
        return this.f3324c;
    }

    @Override // androidx.camera.core.processing.util.f
    public int getWidth() {
        return this.f3323b;
    }

    public int hashCode() {
        return ((((this.f3322a.hashCode() ^ 1000003) * 1000003) ^ this.f3323b) * 1000003) ^ this.f3324c;
    }

    public String toString() {
        return "OutputSurface{eglSurface=" + this.f3322a + ", width=" + this.f3323b + ", height=" + this.f3324c + "}";
    }
}
