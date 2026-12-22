package androidx.camera.core.processing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.camera.core.impl.utils.h f3181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Size f3183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f3184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Matrix f3186g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.camera.core.impl.u f3187h;

    public b(Object obj, androidx.camera.core.impl.utils.h hVar, int i10, Size size, Rect rect, int i11, Matrix matrix, androidx.camera.core.impl.u uVar) {
        if (obj == null) {
            throw new NullPointerException("Null data");
        }
        this.f3180a = obj;
        this.f3181b = hVar;
        this.f3182c = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f3183d = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f3184e = rect;
        this.f3185f = i11;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f3186g = matrix;
        if (uVar == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.f3187h = uVar;
    }

    public boolean equals(Object obj) {
        androidx.camera.core.impl.utils.h hVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            if (this.f3180a.equals(c0Var.getData()) && ((hVar = this.f3181b) != null ? hVar.equals(c0Var.getExif()) : c0Var.getExif() == null) && this.f3182c == c0Var.getFormat() && this.f3183d.equals(c0Var.getSize()) && this.f3184e.equals(c0Var.getCropRect()) && this.f3185f == c0Var.getRotationDegrees() && this.f3186g.equals(c0Var.getSensorToBufferTransform()) && this.f3187h.equals(c0Var.getCameraCaptureResult())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.processing.c0
    public androidx.camera.core.impl.u getCameraCaptureResult() {
        return this.f3187h;
    }

    @Override // androidx.camera.core.processing.c0
    public Rect getCropRect() {
        return this.f3184e;
    }

    @Override // androidx.camera.core.processing.c0
    public Object getData() {
        return this.f3180a;
    }

    @Override // androidx.camera.core.processing.c0
    public androidx.camera.core.impl.utils.h getExif() {
        return this.f3181b;
    }

    @Override // androidx.camera.core.processing.c0
    public int getFormat() {
        return this.f3182c;
    }

    @Override // androidx.camera.core.processing.c0
    public int getRotationDegrees() {
        return this.f3185f;
    }

    @Override // androidx.camera.core.processing.c0
    public Matrix getSensorToBufferTransform() {
        return this.f3186g;
    }

    @Override // androidx.camera.core.processing.c0
    public Size getSize() {
        return this.f3183d;
    }

    public int hashCode() {
        int iHashCode = (this.f3180a.hashCode() ^ 1000003) * 1000003;
        androidx.camera.core.impl.utils.h hVar = this.f3181b;
        return ((((((((((((iHashCode ^ (hVar == null ? 0 : hVar.hashCode())) * 1000003) ^ this.f3182c) * 1000003) ^ this.f3183d.hashCode()) * 1000003) ^ this.f3184e.hashCode()) * 1000003) ^ this.f3185f) * 1000003) ^ this.f3186g.hashCode()) * 1000003) ^ this.f3187h.hashCode();
    }

    public String toString() {
        return "Packet{data=" + this.f3180a + ", exif=" + this.f3181b + ", format=" + this.f3182c + ", size=" + this.f3183d + ", cropRect=" + this.f3184e + ", rotationDegrees=" + this.f3185f + ", sensorToBufferTransform=" + this.f3186g + ", cameraCaptureResult=" + this.f3187h + "}";
    }
}
