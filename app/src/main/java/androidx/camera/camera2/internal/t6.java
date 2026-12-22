package androidx.camera.camera2.internal;

/* JADX INFO: loaded from: classes.dex */
public class t6 implements androidx.camera.core.q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f2270d;

    public t6(float f10, float f11) {
        this.f2268b = f10;
        this.f2269c = f11;
    }

    public void a(float f10) {
        if (f10 <= 1.0f && f10 >= 0.0f) {
            this.f2270d = f10;
            this.f2267a = androidx.camera.core.impl.d.getZoomRatioByPercentage(f10, this.f2269c, this.f2268b);
        } else {
            throw new IllegalArgumentException("Requested linearZoom " + f10 + " is not within valid range [0..1]");
        }
    }

    public void b(float f10) {
        float f11 = this.f2268b;
        if (f10 <= f11) {
            float f12 = this.f2269c;
            if (f10 >= f12) {
                this.f2267a = f10;
                this.f2270d = androidx.camera.core.impl.d.getPercentageByRatio(f10, f12, f11);
                return;
            }
        }
        throw new IllegalArgumentException("Requested zoomRatio " + f10 + " is not within valid range [" + this.f2269c + " , " + this.f2268b + "]");
    }

    @Override // androidx.camera.core.q3
    public float getLinearZoom() {
        return this.f2270d;
    }

    @Override // androidx.camera.core.q3
    public float getMaxZoomRatio() {
        return this.f2268b;
    }

    @Override // androidx.camera.core.q3
    public float getMinZoomRatio() {
        return this.f2269c;
    }

    @Override // androidx.camera.core.q3
    public float getZoomRatio() {
        return this.f2267a;
    }
}
