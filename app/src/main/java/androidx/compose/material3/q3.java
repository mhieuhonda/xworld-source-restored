package androidx.compose.material3;

import androidx.compose.ui.graphics.b2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class q3 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f7679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f7680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f7681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f7682k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f7683l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f7684m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f7685n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f7686o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f7687p;

    public /* synthetic */ q3(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25);
    }

    /* JADX INFO: renamed from: copy-Q_H9qLU$default, reason: not valid java name */
    public static /* synthetic */ q3 m1911copyQ_H9qLU$default(q3 q3Var, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, int i10, Object obj) {
        long j26;
        long j27;
        long j28;
        long j29;
        long j30;
        long j31;
        long j32;
        long j33;
        long j34;
        q3 q3Var2;
        long j35;
        long j36;
        long j37;
        long j38;
        long j39;
        long j40;
        long j41 = (i10 & 1) != 0 ? q3Var.f7672a : j10;
        long j42 = (i10 & 2) != 0 ? q3Var.f7673b : j11;
        long j43 = (i10 & 4) != 0 ? q3Var.f7674c : j12;
        long j44 = (i10 & 8) != 0 ? q3Var.f7675d : j13;
        long j45 = (i10 & 16) != 0 ? q3Var.f7676e : j14;
        long j46 = (i10 & 32) != 0 ? q3Var.f7677f : j15;
        long j47 = (i10 & 64) != 0 ? q3Var.f7678g : j16;
        long j48 = j41;
        long j49 = (i10 & 128) != 0 ? q3Var.f7679h : j17;
        long j50 = (i10 & 256) != 0 ? q3Var.f7680i : j18;
        long j51 = (i10 & 512) != 0 ? q3Var.f7681j : j19;
        long j52 = (i10 & 1024) != 0 ? q3Var.f7682k : j20;
        long j53 = (i10 & 2048) != 0 ? q3Var.f7683l : j21;
        long j54 = (i10 & 4096) != 0 ? q3Var.f7684m : j22;
        long j55 = (i10 & 8192) != 0 ? q3Var.f7685n : j23;
        long j56 = (i10 & 16384) != 0 ? q3Var.f7686o : j24;
        if ((i10 & 32768) != 0) {
            j27 = j56;
            j26 = q3Var.f7687p;
            j29 = j50;
            j30 = j51;
            j31 = j52;
            j32 = j53;
            j33 = j54;
            j34 = j55;
            j35 = j42;
            j36 = j43;
            j37 = j44;
            j38 = j45;
            j39 = j46;
            j40 = j47;
            j28 = j49;
            q3Var2 = q3Var;
        } else {
            j26 = j25;
            j27 = j56;
            j28 = j49;
            j29 = j50;
            j30 = j51;
            j31 = j52;
            j32 = j53;
            j33 = j54;
            j34 = j55;
            q3Var2 = q3Var;
            j35 = j42;
            j36 = j43;
            j37 = j44;
            j38 = j45;
            j39 = j46;
            j40 = j47;
        }
        return q3Var2.m1913copyQ_H9qLU(j48, j35, j36, j37, j38, j39, j40, j28, j29, j30, j31, j32, j33, j34, j27, j26);
    }

    /* JADX INFO: renamed from: borderColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m1912borderColorWaAFU9c$material3_release(boolean z10, boolean z11) {
        return z10 ? z11 ? this.f7674c : this.f7678g : z11 ? this.f7682k : this.f7686o;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-Q_H9qLU, reason: not valid java name */
    public final q3 m1913copyQ_H9qLU(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25) {
        b2.a aVar = androidx.compose.ui.graphics.b2.Companion;
        return new q3(j10 != aVar.m2349getUnspecified0d7_KjU() ? j10 : this.f7672a, j11 != aVar.m2349getUnspecified0d7_KjU() ? j11 : this.f7673b, j12 != aVar.m2349getUnspecified0d7_KjU() ? j12 : this.f7674c, j13 != aVar.m2349getUnspecified0d7_KjU() ? j13 : this.f7675d, j14 != aVar.m2349getUnspecified0d7_KjU() ? j14 : this.f7676e, j15 != aVar.m2349getUnspecified0d7_KjU() ? j15 : this.f7677f, j16 != aVar.m2349getUnspecified0d7_KjU() ? j16 : this.f7678g, j17 != aVar.m2349getUnspecified0d7_KjU() ? j17 : this.f7679h, j18 != aVar.m2349getUnspecified0d7_KjU() ? j18 : this.f7680i, j19 != aVar.m2349getUnspecified0d7_KjU() ? j19 : this.f7681j, j20 != aVar.m2349getUnspecified0d7_KjU() ? j20 : this.f7682k, j21 != aVar.m2349getUnspecified0d7_KjU() ? j21 : this.f7683l, j22 != aVar.m2349getUnspecified0d7_KjU() ? j22 : this.f7684m, j23 != aVar.m2349getUnspecified0d7_KjU() ? j23 : this.f7685n, j24 != aVar.m2349getUnspecified0d7_KjU() ? j24 : this.f7686o, j25 != aVar.m2349getUnspecified0d7_KjU() ? j25 : this.f7687p, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof q3)) {
            return false;
        }
        q3 q3Var = (q3) obj;
        return androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7672a, q3Var.f7672a) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7673b, q3Var.f7673b) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7674c, q3Var.f7674c) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7675d, q3Var.f7675d) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7676e, q3Var.f7676e) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7677f, q3Var.f7677f) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7678g, q3Var.f7678g) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7679h, q3Var.f7679h) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7680i, q3Var.f7680i) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7681j, q3Var.f7681j) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7682k, q3Var.f7682k) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7683l, q3Var.f7683l) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7684m, q3Var.f7684m) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7685n, q3Var.f7685n) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7686o, q3Var.f7686o) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7687p, q3Var.f7687p);
    }

    /* JADX INFO: renamed from: getCheckedBorderColor-0d7_KjU, reason: not valid java name */
    public final long m1914getCheckedBorderColor0d7_KjU() {
        return this.f7674c;
    }

    /* JADX INFO: renamed from: getCheckedIconColor-0d7_KjU, reason: not valid java name */
    public final long m1915getCheckedIconColor0d7_KjU() {
        return this.f7675d;
    }

    /* JADX INFO: renamed from: getCheckedThumbColor-0d7_KjU, reason: not valid java name */
    public final long m1916getCheckedThumbColor0d7_KjU() {
        return this.f7672a;
    }

    /* JADX INFO: renamed from: getCheckedTrackColor-0d7_KjU, reason: not valid java name */
    public final long m1917getCheckedTrackColor0d7_KjU() {
        return this.f7673b;
    }

    /* JADX INFO: renamed from: getDisabledCheckedBorderColor-0d7_KjU, reason: not valid java name */
    public final long m1918getDisabledCheckedBorderColor0d7_KjU() {
        return this.f7682k;
    }

    /* JADX INFO: renamed from: getDisabledCheckedIconColor-0d7_KjU, reason: not valid java name */
    public final long m1919getDisabledCheckedIconColor0d7_KjU() {
        return this.f7683l;
    }

    /* JADX INFO: renamed from: getDisabledCheckedThumbColor-0d7_KjU, reason: not valid java name */
    public final long m1920getDisabledCheckedThumbColor0d7_KjU() {
        return this.f7680i;
    }

    /* JADX INFO: renamed from: getDisabledCheckedTrackColor-0d7_KjU, reason: not valid java name */
    public final long m1921getDisabledCheckedTrackColor0d7_KjU() {
        return this.f7681j;
    }

    /* JADX INFO: renamed from: getDisabledUncheckedBorderColor-0d7_KjU, reason: not valid java name */
    public final long m1922getDisabledUncheckedBorderColor0d7_KjU() {
        return this.f7686o;
    }

    /* JADX INFO: renamed from: getDisabledUncheckedIconColor-0d7_KjU, reason: not valid java name */
    public final long m1923getDisabledUncheckedIconColor0d7_KjU() {
        return this.f7687p;
    }

    /* JADX INFO: renamed from: getDisabledUncheckedThumbColor-0d7_KjU, reason: not valid java name */
    public final long m1924getDisabledUncheckedThumbColor0d7_KjU() {
        return this.f7684m;
    }

    /* JADX INFO: renamed from: getDisabledUncheckedTrackColor-0d7_KjU, reason: not valid java name */
    public final long m1925getDisabledUncheckedTrackColor0d7_KjU() {
        return this.f7685n;
    }

    /* JADX INFO: renamed from: getUncheckedBorderColor-0d7_KjU, reason: not valid java name */
    public final long m1926getUncheckedBorderColor0d7_KjU() {
        return this.f7678g;
    }

    /* JADX INFO: renamed from: getUncheckedIconColor-0d7_KjU, reason: not valid java name */
    public final long m1927getUncheckedIconColor0d7_KjU() {
        return this.f7679h;
    }

    /* JADX INFO: renamed from: getUncheckedThumbColor-0d7_KjU, reason: not valid java name */
    public final long m1928getUncheckedThumbColor0d7_KjU() {
        return this.f7676e;
    }

    /* JADX INFO: renamed from: getUncheckedTrackColor-0d7_KjU, reason: not valid java name */
    public final long m1929getUncheckedTrackColor0d7_KjU() {
        return this.f7677f;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7672a) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7673b)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7674c)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7675d)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7676e)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7677f)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7678g)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7679h)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7680i)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7681j)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7682k)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7683l)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7684m)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7685n)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7686o)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7687p);
    }

    /* JADX INFO: renamed from: iconColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m1930iconColorWaAFU9c$material3_release(boolean z10, boolean z11) {
        return z10 ? z11 ? this.f7675d : this.f7679h : z11 ? this.f7683l : this.f7687p;
    }

    /* JADX INFO: renamed from: thumbColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m1931thumbColorWaAFU9c$material3_release(boolean z10, boolean z11) {
        return z10 ? z11 ? this.f7672a : this.f7676e : z11 ? this.f7680i : this.f7684m;
    }

    /* JADX INFO: renamed from: trackColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m1932trackColorWaAFU9c$material3_release(boolean z10, boolean z11) {
        return z10 ? z11 ? this.f7673b : this.f7677f : z11 ? this.f7681j : this.f7685n;
    }

    public q3(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25) {
        this.f7672a = j10;
        this.f7673b = j11;
        this.f7674c = j12;
        this.f7675d = j13;
        this.f7676e = j14;
        this.f7677f = j15;
        this.f7678g = j16;
        this.f7679h = j17;
        this.f7680i = j18;
        this.f7681j = j19;
        this.f7682k = j20;
        this.f7683l = j21;
        this.f7684m = j22;
        this.f7685n = j23;
        this.f7686o = j24;
        this.f7687p = j25;
    }
}
