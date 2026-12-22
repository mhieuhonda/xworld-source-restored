package androidx.camera.core.impl;

import android.util.Size;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class q extends q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f2838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f2839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Size f2840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f2841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Size f2842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f2843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f2844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f2845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f2846i;

    public q(Size size, Map map, Size size2, Map map2, Size size3, Map map3, Map map4, Map map5, Map map6) {
        if (size == null) {
            throw new NullPointerException("Null analysisSize");
        }
        this.f2838a = size;
        if (map == null) {
            throw new NullPointerException("Null s720pSizeMap");
        }
        this.f2839b = map;
        if (size2 == null) {
            throw new NullPointerException("Null previewSize");
        }
        this.f2840c = size2;
        if (map2 == null) {
            throw new NullPointerException("Null s1440pSizeMap");
        }
        this.f2841d = map2;
        if (size3 == null) {
            throw new NullPointerException("Null recordSize");
        }
        this.f2842e = size3;
        if (map3 == null) {
            throw new NullPointerException("Null maximumSizeMap");
        }
        this.f2843f = map3;
        if (map4 == null) {
            throw new NullPointerException("Null maximum4x3SizeMap");
        }
        this.f2844g = map4;
        if (map5 == null) {
            throw new NullPointerException("Null maximum16x9SizeMap");
        }
        this.f2845h = map5;
        if (map6 == null) {
            throw new NullPointerException("Null ultraMaximumSizeMap");
        }
        this.f2846i = map6;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q3) {
            q3 q3Var = (q3) obj;
            if (this.f2838a.equals(q3Var.getAnalysisSize()) && this.f2839b.equals(q3Var.getS720pSizeMap()) && this.f2840c.equals(q3Var.getPreviewSize()) && this.f2841d.equals(q3Var.getS1440pSizeMap()) && this.f2842e.equals(q3Var.getRecordSize()) && this.f2843f.equals(q3Var.getMaximumSizeMap()) && this.f2844g.equals(q3Var.getMaximum4x3SizeMap()) && this.f2845h.equals(q3Var.getMaximum16x9SizeMap()) && this.f2846i.equals(q3Var.getUltraMaximumSizeMap())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.q3
    public Size getAnalysisSize() {
        return this.f2838a;
    }

    @Override // androidx.camera.core.impl.q3
    public Map<Integer, Size> getMaximum16x9SizeMap() {
        return this.f2845h;
    }

    @Override // androidx.camera.core.impl.q3
    public Map<Integer, Size> getMaximum4x3SizeMap() {
        return this.f2844g;
    }

    @Override // androidx.camera.core.impl.q3
    public Map<Integer, Size> getMaximumSizeMap() {
        return this.f2843f;
    }

    @Override // androidx.camera.core.impl.q3
    public Size getPreviewSize() {
        return this.f2840c;
    }

    @Override // androidx.camera.core.impl.q3
    public Size getRecordSize() {
        return this.f2842e;
    }

    @Override // androidx.camera.core.impl.q3
    public Map<Integer, Size> getS1440pSizeMap() {
        return this.f2841d;
    }

    @Override // androidx.camera.core.impl.q3
    public Map<Integer, Size> getS720pSizeMap() {
        return this.f2839b;
    }

    @Override // androidx.camera.core.impl.q3
    public Map<Integer, Size> getUltraMaximumSizeMap() {
        return this.f2846i;
    }

    public int hashCode() {
        return ((((((((((((((((this.f2838a.hashCode() ^ 1000003) * 1000003) ^ this.f2839b.hashCode()) * 1000003) ^ this.f2840c.hashCode()) * 1000003) ^ this.f2841d.hashCode()) * 1000003) ^ this.f2842e.hashCode()) * 1000003) ^ this.f2843f.hashCode()) * 1000003) ^ this.f2844g.hashCode()) * 1000003) ^ this.f2845h.hashCode()) * 1000003) ^ this.f2846i.hashCode();
    }

    public String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f2838a + ", s720pSizeMap=" + this.f2839b + ", previewSize=" + this.f2840c + ", s1440pSizeMap=" + this.f2841d + ", recordSize=" + this.f2842e + ", maximumSizeMap=" + this.f2843f + ", maximum4x3SizeMap=" + this.f2844g + ", maximum16x9SizeMap=" + this.f2845h + ", ultraMaximumSizeMap=" + this.f2846i + "}";
    }
}
