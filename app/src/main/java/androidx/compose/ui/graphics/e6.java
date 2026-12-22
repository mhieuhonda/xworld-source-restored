package androidx.compose.ui.graphics;

import android.graphics.Shader;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e6 extends v5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f8730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f8731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f8732f;

    public /* synthetic */ e6(long j10, List list, List list2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, list, list2);
    }

    @Override // androidx.compose.ui.graphics.v5
    @NotNull
    /* JADX INFO: renamed from: createShader-uvyYCjk, reason: not valid java name */
    public Shader mo2467createShaderuvyYCjk(long j10) {
        long jOffset;
        if (z3.g.m6868isUnspecifiedk4lQ0M(this.f8730d)) {
            jOffset = z3.m.m6926getCenteruvyYCjk(j10);
        } else {
            jOffset = z3.g.Offset(z3.f.m6847getXimpl(this.f8730d) == Float.POSITIVE_INFINITY ? z3.l.m6916getWidthimpl(j10) : z3.f.m6847getXimpl(this.f8730d), z3.f.m6848getYimpl(this.f8730d) == Float.POSITIVE_INFINITY ? z3.l.m6913getHeightimpl(j10) : z3.f.m6848getYimpl(this.f8730d));
        }
        return w5.m2802SweepGradientShader9KIMszo(jOffset, this.f8731e, this.f8732f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e6)) {
            return false;
        }
        e6 e6Var = (e6) obj;
        return z3.f.m6844equalsimpl0(this.f8730d, e6Var.f8730d) && Intrinsics.areEqual(this.f8731e, e6Var.f8731e) && Intrinsics.areEqual(this.f8732f, e6Var.f8732f);
    }

    public int hashCode() {
        int iM6849hashCodeimpl = ((z3.f.m6849hashCodeimpl(this.f8730d) * 31) + this.f8731e.hashCode()) * 31;
        List list = this.f8732f;
        return iM6849hashCodeimpl + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str;
        if (z3.g.m6866isSpecifiedk4lQ0M(this.f8730d)) {
            str = "center=" + ((Object) z3.f.m6855toStringimpl(this.f8730d)) + ", ";
        } else {
            str = "";
        }
        return "SweepGradient(" + str + "colors=" + this.f8731e + ", stops=" + this.f8732f + ')';
    }

    public /* synthetic */ e6(long j10, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, list, (i10 & 4) != 0 ? null : list2, null);
    }

    public e6(long j10, List list, List list2) {
        this.f8730d = j10;
        this.f8731e = list;
        this.f8732f = list2;
    }
}
