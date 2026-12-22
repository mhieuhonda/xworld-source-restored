package androidx.compose.material3;

import androidx.compose.ui.graphics.b2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class x2 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7768g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f7769h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f7770i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f7771j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f7772k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f7773l;

    public /* synthetic */ x2(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21);
    }

    /* JADX INFO: renamed from: copy-2qZNXz8$default, reason: not valid java name */
    public static /* synthetic */ x2 m2014copy2qZNXz8$default(x2 x2Var, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, int i10, Object obj) {
        long j22;
        long j23;
        long j24 = (i10 & 1) != 0 ? x2Var.f7762a : j10;
        long j25 = (i10 & 2) != 0 ? x2Var.f7763b : j11;
        long j26 = (i10 & 4) != 0 ? x2Var.f7764c : j12;
        long j27 = (i10 & 8) != 0 ? x2Var.f7765d : j13;
        long j28 = (i10 & 16) != 0 ? x2Var.f7766e : j14;
        long j29 = (i10 & 32) != 0 ? x2Var.f7767f : j15;
        long j30 = (i10 & 64) != 0 ? x2Var.f7768g : j16;
        long j31 = j24;
        long j32 = (i10 & 128) != 0 ? x2Var.f7769h : j17;
        long j33 = (i10 & 256) != 0 ? x2Var.f7770i : j18;
        long j34 = (i10 & 512) != 0 ? x2Var.f7771j : j19;
        long j35 = (i10 & 1024) != 0 ? x2Var.f7772k : j20;
        if ((i10 & 2048) != 0) {
            j23 = j35;
            j22 = x2Var.f7773l;
        } else {
            j22 = j21;
            j23 = j35;
        }
        return x2Var.m2018copy2qZNXz8(j31, j25, j26, j27, j28, j29, j30, j32, j33, j34, j23, j22);
    }

    /* JADX INFO: renamed from: borderColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m2015borderColorWaAFU9c$material3_release(boolean z10, boolean z11) {
        return (z10 && z11) ? this.f7764c : (!z10 || z11) ? (z10 || !z11) ? this.f7773l : this.f7770i : this.f7767f;
    }

    /* JADX INFO: renamed from: containerColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m2016containerColorWaAFU9c$material3_release(boolean z10, boolean z11) {
        return (z10 && z11) ? this.f7762a : (!z10 || z11) ? (z10 || !z11) ? this.f7771j : this.f7768g : this.f7765d;
    }

    /* JADX INFO: renamed from: contentColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m2017contentColorWaAFU9c$material3_release(boolean z10, boolean z11) {
        return (z10 && z11) ? this.f7763b : (!z10 || z11) ? (z10 || !z11) ? this.f7772k : this.f7769h : this.f7766e;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-2qZNXz8, reason: not valid java name */
    public final x2 m2018copy2qZNXz8(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        b2.a aVar = androidx.compose.ui.graphics.b2.Companion;
        return new x2(j10 != aVar.m2349getUnspecified0d7_KjU() ? j10 : this.f7762a, j11 != aVar.m2349getUnspecified0d7_KjU() ? j11 : this.f7763b, j12 != aVar.m2349getUnspecified0d7_KjU() ? j12 : this.f7764c, j13 != aVar.m2349getUnspecified0d7_KjU() ? j13 : this.f7765d, j14 != aVar.m2349getUnspecified0d7_KjU() ? j14 : this.f7766e, j15 != aVar.m2349getUnspecified0d7_KjU() ? j15 : this.f7767f, j16 != aVar.m2349getUnspecified0d7_KjU() ? j16 : this.f7768g, j17 != aVar.m2349getUnspecified0d7_KjU() ? j17 : this.f7769h, j18 != aVar.m2349getUnspecified0d7_KjU() ? j18 : this.f7770i, j19 != aVar.m2349getUnspecified0d7_KjU() ? j19 : this.f7771j, j20 != aVar.m2349getUnspecified0d7_KjU() ? j20 : this.f7772k, j21 != aVar.m2349getUnspecified0d7_KjU() ? j21 : this.f7773l, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x2.class != obj.getClass()) {
            return false;
        }
        x2 x2Var = (x2) obj;
        return androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7764c, x2Var.f7764c) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7763b, x2Var.f7763b) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7762a, x2Var.f7762a) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7767f, x2Var.f7767f) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7766e, x2Var.f7766e) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7765d, x2Var.f7765d) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7770i, x2Var.f7770i) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7769h, x2Var.f7769h) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7768g, x2Var.f7768g) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7773l, x2Var.f7773l) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7772k, x2Var.f7772k) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7771j, x2Var.f7771j);
    }

    /* JADX INFO: renamed from: getActiveBorderColor-0d7_KjU, reason: not valid java name */
    public final long m2019getActiveBorderColor0d7_KjU() {
        return this.f7764c;
    }

    /* JADX INFO: renamed from: getActiveContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2020getActiveContainerColor0d7_KjU() {
        return this.f7762a;
    }

    /* JADX INFO: renamed from: getActiveContentColor-0d7_KjU, reason: not valid java name */
    public final long m2021getActiveContentColor0d7_KjU() {
        return this.f7763b;
    }

    /* JADX INFO: renamed from: getDisabledActiveBorderColor-0d7_KjU, reason: not valid java name */
    public final long m2022getDisabledActiveBorderColor0d7_KjU() {
        return this.f7770i;
    }

    /* JADX INFO: renamed from: getDisabledActiveContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2023getDisabledActiveContainerColor0d7_KjU() {
        return this.f7768g;
    }

    /* JADX INFO: renamed from: getDisabledActiveContentColor-0d7_KjU, reason: not valid java name */
    public final long m2024getDisabledActiveContentColor0d7_KjU() {
        return this.f7769h;
    }

    /* JADX INFO: renamed from: getDisabledInactiveBorderColor-0d7_KjU, reason: not valid java name */
    public final long m2025getDisabledInactiveBorderColor0d7_KjU() {
        return this.f7773l;
    }

    /* JADX INFO: renamed from: getDisabledInactiveContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2026getDisabledInactiveContainerColor0d7_KjU() {
        return this.f7771j;
    }

    /* JADX INFO: renamed from: getDisabledInactiveContentColor-0d7_KjU, reason: not valid java name */
    public final long m2027getDisabledInactiveContentColor0d7_KjU() {
        return this.f7772k;
    }

    /* JADX INFO: renamed from: getInactiveBorderColor-0d7_KjU, reason: not valid java name */
    public final long m2028getInactiveBorderColor0d7_KjU() {
        return this.f7767f;
    }

    /* JADX INFO: renamed from: getInactiveContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2029getInactiveContainerColor0d7_KjU() {
        return this.f7765d;
    }

    /* JADX INFO: renamed from: getInactiveContentColor-0d7_KjU, reason: not valid java name */
    public final long m2030getInactiveContentColor0d7_KjU() {
        return this.f7766e;
    }

    public int hashCode() {
        return (((((((((((((((((((((androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7764c) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7763b)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7762a)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7767f)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7766e)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7765d)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7770i)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7769h)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7768g)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7773l)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7772k)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7771j);
    }

    public x2(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        this.f7762a = j10;
        this.f7763b = j11;
        this.f7764c = j12;
        this.f7765d = j13;
        this.f7766e = j14;
        this.f7767f = j15;
        this.f7768g = j16;
        this.f7769h = j17;
        this.f7770i = j18;
        this.f7771j = j19;
        this.f7772k = j20;
        this.f7773l = j21;
    }
}
