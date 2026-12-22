package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.SupportedSurfaceCombination;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e extends SupportedSurfaceCombination.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f1944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f1945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1948e;

    public e(List list, List list2, int i10, int i11, int i12) {
        this.f1944a = list;
        this.f1945b = list2;
        this.f1946c = i10;
        this.f1947d = i11;
        this.f1948e = i12;
    }

    @Override // androidx.camera.camera2.internal.SupportedSurfaceCombination.b
    public List a() {
        return this.f1944a;
    }

    @Override // androidx.camera.camera2.internal.SupportedSurfaceCombination.b
    public List b() {
        return this.f1945b;
    }

    @Override // androidx.camera.camera2.internal.SupportedSurfaceCombination.b
    public int c() {
        return this.f1948e;
    }

    @Override // androidx.camera.camera2.internal.SupportedSurfaceCombination.b
    public int d() {
        return this.f1946c;
    }

    @Override // androidx.camera.camera2.internal.SupportedSurfaceCombination.b
    public int e() {
        return this.f1947d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SupportedSurfaceCombination.b) {
            SupportedSurfaceCombination.b bVar = (SupportedSurfaceCombination.b) obj;
            List list = this.f1944a;
            if (list != null ? list.equals(bVar.a()) : bVar.a() == null) {
                List list2 = this.f1945b;
                if (list2 != null ? list2.equals(bVar.b()) : bVar.b() == null) {
                    if (this.f1946c == bVar.d() && this.f1947d == bVar.e() && this.f1948e == bVar.c()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        List list = this.f1944a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        List list2 = this.f1945b;
        return ((((((iHashCode ^ (list2 != null ? list2.hashCode() : 0)) * 1000003) ^ this.f1946c) * 1000003) ^ this.f1947d) * 1000003) ^ this.f1948e;
    }

    public String toString() {
        return "BestSizesAndMaxFpsForConfigs{bestSizes=" + this.f1944a + ", bestSizesForStreamUseCase=" + this.f1945b + ", maxFpsForBestSizes=" + this.f1946c + ", maxFpsForStreamUseCase=" + this.f1947d + ", maxFpsForAllSizes=" + this.f1948e + "}";
    }
}
