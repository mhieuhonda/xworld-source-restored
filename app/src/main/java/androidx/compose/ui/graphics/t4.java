package androidx.compose.ui.graphics;

import android.graphics.Shader;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class t4 extends v5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f8859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f8860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f8861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f8862g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8863h;

    public /* synthetic */ t4(List list, List list2, long j10, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, j10, j11, i10);
    }

    @Override // androidx.compose.ui.graphics.v5
    @NotNull
    /* JADX INFO: renamed from: createShader-uvyYCjk */
    public Shader mo2467createShaderuvyYCjk(long j10) {
        return w5.m2798LinearGradientShaderVjE6UOU(z3.g.Offset(z3.f.m6847getXimpl(this.f8861f) == Float.POSITIVE_INFINITY ? z3.l.m6916getWidthimpl(j10) : z3.f.m6847getXimpl(this.f8861f), z3.f.m6848getYimpl(this.f8861f) == Float.POSITIVE_INFINITY ? z3.l.m6913getHeightimpl(j10) : z3.f.m6848getYimpl(this.f8861f)), z3.g.Offset(z3.f.m6847getXimpl(this.f8862g) == Float.POSITIVE_INFINITY ? z3.l.m6916getWidthimpl(j10) : z3.f.m6847getXimpl(this.f8862g), z3.f.m6848getYimpl(this.f8862g) == Float.POSITIVE_INFINITY ? z3.l.m6913getHeightimpl(j10) : z3.f.m6848getYimpl(this.f8862g)), this.f8859d, this.f8860e, this.f8863h);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t4)) {
            return false;
        }
        t4 t4Var = (t4) obj;
        return Intrinsics.areEqual(this.f8859d, t4Var.f8859d) && Intrinsics.areEqual(this.f8860e, t4Var.f8860e) && z3.f.m6844equalsimpl0(this.f8861f, t4Var.f8861f) && z3.f.m6844equalsimpl0(this.f8862g, t4Var.f8862g) && f6.m2476equalsimpl0(this.f8863h, t4Var.f8863h);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    @Override // androidx.compose.ui.graphics.q1
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long mo2647getIntrinsicSizeNHjbRc() {
        /*
            r5 = this;
            long r0 = r5.f8861f
            float r0 = z3.f.m6847getXimpl(r0)
            boolean r1 = java.lang.Float.isInfinite(r0)
            r2 = 2143289344(0x7fc00000, float:NaN)
            if (r1 != 0) goto L38
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L38
            long r0 = r5.f8862g
            float r0 = z3.f.m6847getXimpl(r0)
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L38
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L38
            long r0 = r5.f8861f
            float r0 = z3.f.m6847getXimpl(r0)
            long r3 = r5.f8862g
            float r1 = z3.f.m6847getXimpl(r3)
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            goto L39
        L38:
            r0 = r2
        L39:
            long r3 = r5.f8861f
            float r1 = z3.f.m6848getYimpl(r3)
            boolean r3 = java.lang.Float.isInfinite(r1)
            if (r3 != 0) goto L6e
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L6e
            long r3 = r5.f8862g
            float r1 = z3.f.m6848getYimpl(r3)
            boolean r3 = java.lang.Float.isInfinite(r1)
            if (r3 != 0) goto L6e
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L6e
            long r1 = r5.f8861f
            float r1 = z3.f.m6848getYimpl(r1)
            long r2 = r5.f8862g
            float r2 = z3.f.m6848getYimpl(r2)
            float r1 = r1 - r2
            float r2 = java.lang.Math.abs(r1)
        L6e:
            long r0 = z3.m.Size(r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.t4.mo2647getIntrinsicSizeNHjbRc():long");
    }

    public int hashCode() {
        int iHashCode = this.f8859d.hashCode() * 31;
        List list = this.f8860e;
        return ((((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + z3.f.m6849hashCodeimpl(this.f8861f)) * 31) + z3.f.m6849hashCodeimpl(this.f8862g)) * 31) + f6.m2477hashCodeimpl(this.f8863h);
    }

    @NotNull
    public String toString() {
        String str;
        String str2 = "";
        if (z3.g.m6864isFinitek4lQ0M(this.f8861f)) {
            str = "start=" + ((Object) z3.f.m6855toStringimpl(this.f8861f)) + ", ";
        } else {
            str = "";
        }
        if (z3.g.m6864isFinitek4lQ0M(this.f8862g)) {
            str2 = "end=" + ((Object) z3.f.m6855toStringimpl(this.f8862g)) + ", ";
        }
        return "LinearGradient(colors=" + this.f8859d + ", stops=" + this.f8860e + ", " + str + str2 + "tileMode=" + ((Object) f6.m2478toStringimpl(this.f8863h)) + ')';
    }

    public /* synthetic */ t4(List list, List list2, long j10, long j11, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? null : list2, j10, j11, (i11 & 16) != 0 ? f6.Companion.m2480getClamp3opZhB0() : i10, null);
    }

    public t4(List list, List list2, long j10, long j11, int i10) {
        this.f8859d = list;
        this.f8860e = list2;
        this.f8861f = j10;
        this.f8862g = j11;
        this.f8863h = i10;
    }
}
