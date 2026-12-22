package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.c3;
import androidx.camera.core.impl.CameraInternal;

/* JADX INFO: loaded from: classes.dex */
public final class j extends c3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f3060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f3061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CameraInternal f3062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3064e;

    public j(Size size, Rect rect, CameraInternal cameraInternal, int i10, boolean z10) {
        if (size == null) {
            throw new NullPointerException("Null inputSize");
        }
        this.f3060a = size;
        if (rect == null) {
            throw new NullPointerException("Null inputCropRect");
        }
        this.f3061b = rect;
        this.f3062c = cameraInternal;
        this.f3063d = i10;
        this.f3064e = z10;
    }

    public boolean equals(Object obj) {
        CameraInternal cameraInternal;
        if (obj == this) {
            return true;
        }
        if (obj instanceof c3.a) {
            c3.a aVar = (c3.a) obj;
            if (this.f3060a.equals(aVar.getInputSize()) && this.f3061b.equals(aVar.getInputCropRect()) && ((cameraInternal = this.f3062c) != null ? cameraInternal.equals(aVar.getCameraInternal()) : aVar.getCameraInternal() == null) && this.f3063d == aVar.getRotationDegrees() && this.f3064e == aVar.getMirroring()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.c3.a
    public CameraInternal getCameraInternal() {
        return this.f3062c;
    }

    @Override // androidx.camera.core.c3.a
    public Rect getInputCropRect() {
        return this.f3061b;
    }

    @Override // androidx.camera.core.c3.a
    public Size getInputSize() {
        return this.f3060a;
    }

    @Override // androidx.camera.core.c3.a
    public boolean getMirroring() {
        return this.f3064e;
    }

    @Override // androidx.camera.core.c3.a
    public int getRotationDegrees() {
        return this.f3063d;
    }

    public int hashCode() {
        int iHashCode = (((this.f3060a.hashCode() ^ 1000003) * 1000003) ^ this.f3061b.hashCode()) * 1000003;
        CameraInternal cameraInternal = this.f3062c;
        return ((((iHashCode ^ (cameraInternal == null ? 0 : cameraInternal.hashCode())) * 1000003) ^ this.f3063d) * 1000003) ^ (this.f3064e ? 1231 : 1237);
    }

    public String toString() {
        return "CameraInputInfo{inputSize=" + this.f3060a + ", inputCropRect=" + this.f3061b + ", cameraInternal=" + this.f3062c + ", rotationDegrees=" + this.f3063d + ", mirroring=" + this.f3064e + "}";
    }
}
