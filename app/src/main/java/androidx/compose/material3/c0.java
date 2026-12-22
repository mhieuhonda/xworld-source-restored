package androidx.compose.material3;

import androidx.compose.ui.graphics.b2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7350d;

    public /* synthetic */ c0(long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13);
    }

    /* JADX INFO: renamed from: copy-jRlVdoo$default, reason: not valid java name */
    public static /* synthetic */ c0 m1567copyjRlVdoo$default(c0 c0Var, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = c0Var.f7347a;
        }
        long j14 = j10;
        if ((i10 & 2) != 0) {
            j11 = c0Var.f7348b;
        }
        long j15 = j11;
        if ((i10 & 4) != 0) {
            j12 = c0Var.f7349c;
        }
        return c0Var.m1570copyjRlVdoo(j14, j15, j12, (i10 & 8) != 0 ? c0Var.f7350d : j13);
    }

    /* JADX INFO: renamed from: containerColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1568containerColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.f7347a : this.f7349c;
    }

    /* JADX INFO: renamed from: contentColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1569contentColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.f7348b : this.f7350d;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-jRlVdoo, reason: not valid java name */
    public final c0 m1570copyjRlVdoo(long j10, long j11, long j12, long j13) {
        b2.a aVar = androidx.compose.ui.graphics.b2.Companion;
        if (j10 == aVar.m2349getUnspecified0d7_KjU()) {
            j10 = this.f7347a;
        }
        return new c0(j10, j11 != aVar.m2349getUnspecified0d7_KjU() ? j11 : this.f7348b, j12 != aVar.m2349getUnspecified0d7_KjU() ? j12 : this.f7349c, j13 != aVar.m2349getUnspecified0d7_KjU() ? j13 : this.f7350d, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7347a, c0Var.f7347a) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7348b, c0Var.f7348b) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7349c, c0Var.f7349c) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7350d, c0Var.f7350d);
    }

    /* JADX INFO: renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1571getContainerColor0d7_KjU() {
        return this.f7347a;
    }

    /* JADX INFO: renamed from: getContentColor-0d7_KjU, reason: not valid java name */
    public final long m1572getContentColor0d7_KjU() {
        return this.f7348b;
    }

    /* JADX INFO: renamed from: getDisabledContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1573getDisabledContainerColor0d7_KjU() {
        return this.f7349c;
    }

    /* JADX INFO: renamed from: getDisabledContentColor-0d7_KjU, reason: not valid java name */
    public final long m1574getDisabledContentColor0d7_KjU() {
        return this.f7350d;
    }

    public int hashCode() {
        return (((((androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7347a) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7348b)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7349c)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7350d);
    }

    public c0(long j10, long j11, long j12, long j13) {
        this.f7347a = j10;
        this.f7348b = j11;
        this.f7349c = j12;
        this.f7350d = j13;
    }
}
