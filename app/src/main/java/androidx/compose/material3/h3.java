package androidx.compose.material3;

import androidx.compose.ui.graphics.b2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h3 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f7464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f7465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f7466j;

    public /* synthetic */ h3(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19);
    }

    /* JADX INFO: renamed from: copy--K518z4$default, reason: not valid java name */
    public static /* synthetic */ h3 m1640copyK518z4$default(h3 h3Var, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, int i10, Object obj) {
        long j20;
        long j21;
        long j22 = (i10 & 1) != 0 ? h3Var.f7457a : j10;
        long j23 = (i10 & 2) != 0 ? h3Var.f7458b : j11;
        long j24 = (i10 & 4) != 0 ? h3Var.f7459c : j12;
        long j25 = (i10 & 8) != 0 ? h3Var.f7460d : j13;
        long j26 = (i10 & 16) != 0 ? h3Var.f7461e : j14;
        long j27 = (i10 & 32) != 0 ? h3Var.f7462f : j15;
        long j28 = (i10 & 64) != 0 ? h3Var.f7463g : j16;
        long j29 = j22;
        long j30 = (i10 & 128) != 0 ? h3Var.f7464h : j17;
        long j31 = (i10 & 256) != 0 ? h3Var.f7465i : j18;
        if ((i10 & 512) != 0) {
            j21 = j31;
            j20 = h3Var.f7466j;
        } else {
            j20 = j19;
            j21 = j31;
        }
        return h3Var.m1641copyK518z4(j29, j23, j24, j25, j26, j27, j28, j30, j21, j20);
    }

    @NotNull
    /* JADX INFO: renamed from: copy--K518z4, reason: not valid java name */
    public final h3 m1641copyK518z4(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19) {
        b2.a aVar = androidx.compose.ui.graphics.b2.Companion;
        return new h3(j10 != aVar.m2349getUnspecified0d7_KjU() ? j10 : this.f7457a, j11 != aVar.m2349getUnspecified0d7_KjU() ? j11 : this.f7458b, j12 != aVar.m2349getUnspecified0d7_KjU() ? j12 : this.f7459c, j13 != aVar.m2349getUnspecified0d7_KjU() ? j13 : this.f7460d, j14 != aVar.m2349getUnspecified0d7_KjU() ? j14 : this.f7461e, j15 != aVar.m2349getUnspecified0d7_KjU() ? j15 : this.f7462f, j16 != aVar.m2349getUnspecified0d7_KjU() ? j16 : this.f7463g, j17 != aVar.m2349getUnspecified0d7_KjU() ? j17 : this.f7464h, j18 != aVar.m2349getUnspecified0d7_KjU() ? j18 : this.f7465i, j19 != aVar.m2349getUnspecified0d7_KjU() ? j19 : this.f7466j, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof h3)) {
            return false;
        }
        h3 h3Var = (h3) obj;
        return androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7457a, h3Var.f7457a) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7458b, h3Var.f7458b) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7459c, h3Var.f7459c) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7460d, h3Var.f7460d) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7461e, h3Var.f7461e) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7462f, h3Var.f7462f) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7463g, h3Var.f7463g) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7464h, h3Var.f7464h) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7465i, h3Var.f7465i) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7466j, h3Var.f7466j);
    }

    /* JADX INFO: renamed from: getActiveTickColor-0d7_KjU, reason: not valid java name */
    public final long m1642getActiveTickColor0d7_KjU() {
        return this.f7459c;
    }

    /* JADX INFO: renamed from: getActiveTrackColor-0d7_KjU, reason: not valid java name */
    public final long m1643getActiveTrackColor0d7_KjU() {
        return this.f7458b;
    }

    /* JADX INFO: renamed from: getDisabledActiveTickColor-0d7_KjU, reason: not valid java name */
    public final long m1644getDisabledActiveTickColor0d7_KjU() {
        return this.f7464h;
    }

    /* JADX INFO: renamed from: getDisabledActiveTrackColor-0d7_KjU, reason: not valid java name */
    public final long m1645getDisabledActiveTrackColor0d7_KjU() {
        return this.f7463g;
    }

    /* JADX INFO: renamed from: getDisabledInactiveTickColor-0d7_KjU, reason: not valid java name */
    public final long m1646getDisabledInactiveTickColor0d7_KjU() {
        return this.f7466j;
    }

    /* JADX INFO: renamed from: getDisabledInactiveTrackColor-0d7_KjU, reason: not valid java name */
    public final long m1647getDisabledInactiveTrackColor0d7_KjU() {
        return this.f7465i;
    }

    /* JADX INFO: renamed from: getDisabledThumbColor-0d7_KjU, reason: not valid java name */
    public final long m1648getDisabledThumbColor0d7_KjU() {
        return this.f7462f;
    }

    /* JADX INFO: renamed from: getInactiveTickColor-0d7_KjU, reason: not valid java name */
    public final long m1649getInactiveTickColor0d7_KjU() {
        return this.f7461e;
    }

    /* JADX INFO: renamed from: getInactiveTrackColor-0d7_KjU, reason: not valid java name */
    public final long m1650getInactiveTrackColor0d7_KjU() {
        return this.f7460d;
    }

    /* JADX INFO: renamed from: getThumbColor-0d7_KjU, reason: not valid java name */
    public final long m1651getThumbColor0d7_KjU() {
        return this.f7457a;
    }

    public int hashCode() {
        return (((((((((((((((((androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7457a) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7458b)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7459c)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7460d)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7461e)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7462f)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7463g)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7464h)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7465i)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7466j);
    }

    /* JADX INFO: renamed from: thumbColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1652thumbColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.f7457a : this.f7462f;
    }

    /* JADX INFO: renamed from: tickColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m1653tickColorWaAFU9c$material3_release(boolean z10, boolean z11) {
        return z10 ? z11 ? this.f7459c : this.f7461e : z11 ? this.f7464h : this.f7466j;
    }

    /* JADX INFO: renamed from: trackColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m1654trackColorWaAFU9c$material3_release(boolean z10, boolean z11) {
        return z10 ? z11 ? this.f7458b : this.f7460d : z11 ? this.f7463g : this.f7465i;
    }

    public h3(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19) {
        this.f7457a = j10;
        this.f7458b = j11;
        this.f7459c = j12;
        this.f7460d = j13;
        this.f7461e = j14;
        this.f7462f = j15;
        this.f7463g = j16;
        this.f7464h = j17;
        this.f7465i = j18;
        this.f7466j = j19;
    }
}
