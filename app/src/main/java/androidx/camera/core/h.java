package androidx.camera.core;

import android.graphics.Matrix;
import androidx.camera.core.impl.s3;

/* JADX INFO: loaded from: classes.dex */
public final class h extends c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s3 f2564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix f2567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2568e;

    public h(s3 s3Var, long j10, int i10, Matrix matrix, int i11) {
        if (s3Var == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.f2564a = s3Var;
        this.f2565b = j10;
        this.f2566c = i10;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        this.f2567d = matrix;
        this.f2568e = i11;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c2) {
            c2 c2Var = (c2) obj;
            if (this.f2564a.equals(c2Var.getTagBundle()) && this.f2565b == c2Var.getTimestamp() && this.f2566c == c2Var.getRotationDegrees() && this.f2567d.equals(c2Var.getSensorToBufferTransformMatrix()) && this.f2568e == c2Var.getFlashState()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.c2, androidx.camera.core.u1
    public int getFlashState() {
        return this.f2568e;
    }

    @Override // androidx.camera.core.c2, androidx.camera.core.u1
    public int getRotationDegrees() {
        return this.f2566c;
    }

    @Override // androidx.camera.core.c2, androidx.camera.core.u1
    public Matrix getSensorToBufferTransformMatrix() {
        return this.f2567d;
    }

    @Override // androidx.camera.core.c2, androidx.camera.core.u1
    public s3 getTagBundle() {
        return this.f2564a;
    }

    @Override // androidx.camera.core.c2, androidx.camera.core.u1
    public long getTimestamp() {
        return this.f2565b;
    }

    public int hashCode() {
        int iHashCode = (this.f2564a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f2565b;
        return ((((((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.f2566c) * 1000003) ^ this.f2567d.hashCode()) * 1000003) ^ this.f2568e;
    }

    public String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.f2564a + ", timestamp=" + this.f2565b + ", rotationDegrees=" + this.f2566c + ", sensorToBufferTransformMatrix=" + this.f2567d + ", flashState=" + this.f2568e + "}";
    }
}
