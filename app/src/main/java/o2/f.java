package o2;

import androidx.camera.core.q3;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements q3 {
    public static q3 create(float f10, float f11, float f12, float f13) {
        return new a(f10, f11, f12, f13);
    }

    @Override // androidx.camera.core.q3
    public abstract float getLinearZoom();

    @Override // androidx.camera.core.q3
    public abstract float getMaxZoomRatio();

    @Override // androidx.camera.core.q3
    public abstract float getMinZoomRatio();

    @Override // androidx.camera.core.q3
    public abstract float getZoomRatio();

    public static q3 create(q3 q3Var) {
        return new a(q3Var.getZoomRatio(), q3Var.getMaxZoomRatio(), q3Var.getMinZoomRatio(), q3Var.getLinearZoom());
    }
}
