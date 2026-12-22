package androidx.compose.material3;

import androidx.compose.ui.graphics.b2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f7536h;

    public /* synthetic */ k0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17);
    }

    /* JADX INFO: renamed from: copy-FD3wquc$default, reason: not valid java name */
    public static /* synthetic */ k0 m1703copyFD3wquc$default(k0 k0Var, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, int i10, Object obj) {
        long j18;
        long j19;
        long j20 = (i10 & 1) != 0 ? k0Var.f7529a : j10;
        long j21 = (i10 & 2) != 0 ? k0Var.f7530b : j11;
        long j22 = (i10 & 4) != 0 ? k0Var.f7531c : j12;
        long j23 = (i10 & 8) != 0 ? k0Var.f7532d : j13;
        long j24 = (i10 & 16) != 0 ? k0Var.f7533e : j14;
        long j25 = (i10 & 32) != 0 ? k0Var.f7534f : j15;
        long j26 = (i10 & 64) != 0 ? k0Var.f7535g : j16;
        if ((i10 & 128) != 0) {
            j18 = k0Var.f7536h;
            j19 = j20;
        } else {
            j18 = j17;
            j19 = j20;
        }
        return k0Var.m1705copyFD3wquc(j19, j21, j22, j23, j24, j25, j26, j18);
    }

    /* JADX INFO: renamed from: containerColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1704containerColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.f7529a : this.f7533e;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-FD3wquc, reason: not valid java name */
    public final k0 m1705copyFD3wquc(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
        b2.a aVar = androidx.compose.ui.graphics.b2.Companion;
        return new k0(j10 != aVar.m2349getUnspecified0d7_KjU() ? j10 : this.f7529a, j11 != aVar.m2349getUnspecified0d7_KjU() ? j11 : this.f7530b, j12 != aVar.m2349getUnspecified0d7_KjU() ? j12 : this.f7531c, j13 != aVar.m2349getUnspecified0d7_KjU() ? j13 : this.f7532d, j14 != aVar.m2349getUnspecified0d7_KjU() ? j14 : this.f7533e, j15 != aVar.m2349getUnspecified0d7_KjU() ? j15 : this.f7534f, j16 != aVar.m2349getUnspecified0d7_KjU() ? j16 : this.f7535g, j17 != aVar.m2349getUnspecified0d7_KjU() ? j17 : this.f7536h, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7529a, k0Var.f7529a) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7530b, k0Var.f7530b) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7531c, k0Var.f7531c) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7532d, k0Var.f7532d) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7533e, k0Var.f7533e) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7534f, k0Var.f7534f) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7535g, k0Var.f7535g) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7536h, k0Var.f7536h);
    }

    /* JADX INFO: renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1706getContainerColor0d7_KjU() {
        return this.f7529a;
    }

    /* JADX INFO: renamed from: getDisabledContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1707getDisabledContainerColor0d7_KjU() {
        return this.f7533e;
    }

    /* JADX INFO: renamed from: getDisabledLabelColor-0d7_KjU, reason: not valid java name */
    public final long m1708getDisabledLabelColor0d7_KjU() {
        return this.f7534f;
    }

    /* JADX INFO: renamed from: getDisabledLeadingIconContentColor-0d7_KjU, reason: not valid java name */
    public final long m1709getDisabledLeadingIconContentColor0d7_KjU() {
        return this.f7535g;
    }

    /* JADX INFO: renamed from: getDisabledTrailingIconContentColor-0d7_KjU, reason: not valid java name */
    public final long m1710getDisabledTrailingIconContentColor0d7_KjU() {
        return this.f7536h;
    }

    /* JADX INFO: renamed from: getLabelColor-0d7_KjU, reason: not valid java name */
    public final long m1711getLabelColor0d7_KjU() {
        return this.f7530b;
    }

    /* JADX INFO: renamed from: getLeadingIconContentColor-0d7_KjU, reason: not valid java name */
    public final long m1712getLeadingIconContentColor0d7_KjU() {
        return this.f7531c;
    }

    /* JADX INFO: renamed from: getTrailingIconContentColor-0d7_KjU, reason: not valid java name */
    public final long m1713getTrailingIconContentColor0d7_KjU() {
        return this.f7532d;
    }

    public int hashCode() {
        return (((((((((((((androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7529a) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7530b)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7531c)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7532d)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7533e)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7534f)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7535g)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7536h);
    }

    /* JADX INFO: renamed from: labelColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1714labelColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.f7530b : this.f7534f;
    }

    /* JADX INFO: renamed from: leadingIconContentColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1715leadingIconContentColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.f7531c : this.f7535g;
    }

    /* JADX INFO: renamed from: trailingIconContentColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1716trailingIconContentColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.f7532d : this.f7536h;
    }

    public k0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
        this.f7529a = j10;
        this.f7530b = j11;
        this.f7531c = j12;
        this.f7532d = j13;
        this.f7533e = j14;
        this.f7534f = j15;
        this.f7535g = j16;
        this.f7536h = j17;
    }
}
