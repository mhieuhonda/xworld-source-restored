package o2;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f33994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f33995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f33996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f33997d;

    public a(float f10, float f11, float f12, float f13) {
        this.f33994a = f10;
        this.f33995b = f11;
        this.f33996c = f12;
        this.f33997d = f13;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Float.floatToIntBits(this.f33994a) == Float.floatToIntBits(fVar.getZoomRatio()) && Float.floatToIntBits(this.f33995b) == Float.floatToIntBits(fVar.getMaxZoomRatio()) && Float.floatToIntBits(this.f33996c) == Float.floatToIntBits(fVar.getMinZoomRatio()) && Float.floatToIntBits(this.f33997d) == Float.floatToIntBits(fVar.getLinearZoom())) {
                return true;
            }
        }
        return false;
    }

    @Override // o2.f, androidx.camera.core.q3
    public float getLinearZoom() {
        return this.f33997d;
    }

    @Override // o2.f, androidx.camera.core.q3
    public float getMaxZoomRatio() {
        return this.f33995b;
    }

    @Override // o2.f, androidx.camera.core.q3
    public float getMinZoomRatio() {
        return this.f33996c;
    }

    @Override // o2.f, androidx.camera.core.q3
    public float getZoomRatio() {
        return this.f33994a;
    }

    public int hashCode() {
        return ((((((Float.floatToIntBits(this.f33994a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f33995b)) * 1000003) ^ Float.floatToIntBits(this.f33996c)) * 1000003) ^ Float.floatToIntBits(this.f33997d);
    }

    public String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f33994a + ", maxZoomRatio=" + this.f33995b + ", minZoomRatio=" + this.f33996c + ", linearZoom=" + this.f33997d + "}";
    }
}
