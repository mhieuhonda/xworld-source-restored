package androidx.compose.ui.graphics;

import android.graphics.Shader;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class k5 extends v5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f8817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f8818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f8819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f8820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8821h;

    public /* synthetic */ k5(List list, List list2, long j10, float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, j10, f10, i10);
    }

    @Override // androidx.compose.ui.graphics.v5
    @NotNull
    /* JADX INFO: renamed from: createShader-uvyYCjk */
    public Shader mo2467createShaderuvyYCjk(long j10) {
        float fM6916getWidthimpl;
        float fM6913getHeightimpl;
        if (z3.g.m6868isUnspecifiedk4lQ0M(this.f8819f)) {
            long jM6926getCenteruvyYCjk = z3.m.m6926getCenteruvyYCjk(j10);
            fM6916getWidthimpl = z3.f.m6847getXimpl(jM6926getCenteruvyYCjk);
            fM6913getHeightimpl = z3.f.m6848getYimpl(jM6926getCenteruvyYCjk);
        } else {
            fM6916getWidthimpl = z3.f.m6847getXimpl(this.f8819f) == Float.POSITIVE_INFINITY ? z3.l.m6916getWidthimpl(j10) : z3.f.m6847getXimpl(this.f8819f);
            fM6913getHeightimpl = z3.f.m6848getYimpl(this.f8819f) == Float.POSITIVE_INFINITY ? z3.l.m6913getHeightimpl(j10) : z3.f.m6848getYimpl(this.f8819f);
        }
        List list = this.f8817d;
        List list2 = this.f8818e;
        long jOffset = z3.g.Offset(fM6916getWidthimpl, fM6913getHeightimpl);
        float fM6915getMinDimensionimpl = this.f8820g;
        if (fM6915getMinDimensionimpl == Float.POSITIVE_INFINITY) {
            fM6915getMinDimensionimpl = z3.l.m6915getMinDimensionimpl(j10) / 2;
        }
        return w5.m2800RadialGradientShader8uybcMk(jOffset, fM6915getMinDimensionimpl, list, list2, this.f8821h);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k5)) {
            return false;
        }
        k5 k5Var = (k5) obj;
        return Intrinsics.areEqual(this.f8817d, k5Var.f8817d) && Intrinsics.areEqual(this.f8818e, k5Var.f8818e) && z3.f.m6844equalsimpl0(this.f8819f, k5Var.f8819f) && this.f8820g == k5Var.f8820g && f6.m2476equalsimpl0(this.f8821h, k5Var.f8821h);
    }

    @Override // androidx.compose.ui.graphics.q1
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc, reason: not valid java name */
    public long mo2647getIntrinsicSizeNHjbRc() {
        float f10 = this.f8820g;
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            return z3.l.Companion.m6924getUnspecifiedNHjbRc();
        }
        float f11 = this.f8820g;
        float f12 = 2;
        return z3.m.Size(f11 * f12, f11 * f12);
    }

    public int hashCode() {
        int iHashCode = this.f8817d.hashCode() * 31;
        List list = this.f8818e;
        return ((((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + z3.f.m6849hashCodeimpl(this.f8819f)) * 31) + Float.floatToIntBits(this.f8820g)) * 31) + f6.m2477hashCodeimpl(this.f8821h);
    }

    @NotNull
    public String toString() {
        String str;
        String str2 = "";
        if (z3.g.m6866isSpecifiedk4lQ0M(this.f8819f)) {
            str = "center=" + ((Object) z3.f.m6855toStringimpl(this.f8819f)) + ", ";
        } else {
            str = "";
        }
        float f10 = this.f8820g;
        if (!Float.isInfinite(f10) && !Float.isNaN(f10)) {
            str2 = "radius=" + this.f8820g + ", ";
        }
        return "RadialGradient(colors=" + this.f8817d + ", stops=" + this.f8818e + ", " + str + str2 + "tileMode=" + ((Object) f6.m2478toStringimpl(this.f8821h)) + ')';
    }

    public /* synthetic */ k5(List list, List list2, long j10, float f10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? null : list2, j10, f10, (i11 & 16) != 0 ? f6.Companion.m2480getClamp3opZhB0() : i10, null);
    }

    public k5(List list, List list2, long j10, float f10, int i10) {
        this.f8817d = list;
        this.f8818e = list2;
        this.f8819f = j10;
        this.f8820g = f10;
        this.f8821h = i10;
    }
}
