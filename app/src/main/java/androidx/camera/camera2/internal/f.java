package androidx.camera.camera2.internal;

import android.util.Range;
import androidx.camera.camera2.internal.SupportedSurfaceCombination;

/* JADX INFO: loaded from: classes.dex */
public final class f extends SupportedSurfaceCombination.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Range f1972i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f1973j;

    public f(int i10, boolean z10, int i11, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, Range range, boolean z16) {
        this.f1964a = i10;
        this.f1965b = z10;
        this.f1966c = i11;
        this.f1967d = z11;
        this.f1968e = z12;
        this.f1969f = z13;
        this.f1970g = z14;
        this.f1971h = z15;
        if (range == null) {
            throw new NullPointerException("Null getTargetFpsRange");
        }
        this.f1972i = range;
        this.f1973j = z16;
    }

    @Override // androidx.camera.camera2.internal.SupportedSurfaceCombination.c
    public int a() {
        return this.f1964a;
    }

    @Override // androidx.camera.camera2.internal.SupportedSurfaceCombination.c
    public int b() {
        return this.f1966c;
    }

    @Override // androidx.camera.camera2.internal.SupportedSurfaceCombination.c
    public Range c() {
        return this.f1972i;
    }

    @Override // androidx.camera.camera2.internal.SupportedSurfaceCombination.c
    public boolean d() {
        return this.f1965b;
    }

    @Override // androidx.camera.camera2.internal.SupportedSurfaceCombination.c
    public boolean e() {
        return this.f1970g;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SupportedSurfaceCombination.c) {
            SupportedSurfaceCombination.c cVar = (SupportedSurfaceCombination.c) obj;
            if (this.f1964a == cVar.a() && this.f1965b == cVar.d() && this.f1966c == cVar.b() && this.f1967d == cVar.g() && this.f1968e == cVar.i() && this.f1969f == cVar.f() && this.f1970g == cVar.e() && this.f1971h == cVar.k() && this.f1972i.equals(cVar.c()) && this.f1973j == cVar.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.camera2.internal.SupportedSurfaceCombination.c
    public boolean f() {
        return this.f1969f;
    }

    @Override // androidx.camera.camera2.internal.SupportedSurfaceCombination.c
    public boolean g() {
        return this.f1967d;
    }

    @Override // androidx.camera.camera2.internal.SupportedSurfaceCombination.c
    public boolean h() {
        return this.f1973j;
    }

    public int hashCode() {
        return ((((((((((((((((((this.f1964a ^ 1000003) * 1000003) ^ (this.f1965b ? 1231 : 1237)) * 1000003) ^ this.f1966c) * 1000003) ^ (this.f1967d ? 1231 : 1237)) * 1000003) ^ (this.f1968e ? 1231 : 1237)) * 1000003) ^ (this.f1969f ? 1231 : 1237)) * 1000003) ^ (this.f1970g ? 1231 : 1237)) * 1000003) ^ (this.f1971h ? 1231 : 1237)) * 1000003) ^ this.f1972i.hashCode()) * 1000003) ^ (this.f1973j ? 1231 : 1237);
    }

    @Override // androidx.camera.camera2.internal.SupportedSurfaceCombination.c
    public boolean i() {
        return this.f1968e;
    }

    @Override // androidx.camera.camera2.internal.SupportedSurfaceCombination.c
    public boolean k() {
        return this.f1971h;
    }

    public String toString() {
        return "FeatureSettings{getCameraMode=" + this.f1964a + ", hasVideoCapture=" + this.f1965b + ", getRequiredMaxBitDepth=" + this.f1966c + ", isPreviewStabilizationOn=" + this.f1967d + ", isUltraHdrOn=" + this.f1968e + ", isHighSpeedOn=" + this.f1969f + ", isFeatureComboInvocation=" + this.f1970g + ", requiresFeatureComboQuery=" + this.f1971h + ", getTargetFpsRange=" + this.f1972i + ", isStrictFpsRequired=" + this.f1973j + "}";
    }
}
