package androidx.compose.material3;

import androidx.compose.ui.graphics.b2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j1 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7515d;

    public /* synthetic */ j1(long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13);
    }

    /* JADX INFO: renamed from: copy-jRlVdoo$default, reason: not valid java name */
    public static /* synthetic */ j1 m1666copyjRlVdoo$default(j1 j1Var, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = j1Var.f7512a;
        }
        long j14 = j10;
        if ((i10 & 2) != 0) {
            j11 = j1Var.f7513b;
        }
        long j15 = j11;
        if ((i10 & 4) != 0) {
            j12 = j1Var.f7514c;
        }
        return j1Var.m1669copyjRlVdoo(j14, j15, j12, (i10 & 8) != 0 ? j1Var.f7515d : j13);
    }

    /* JADX INFO: renamed from: containerColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1667containerColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.f7512a : this.f7514c;
    }

    /* JADX INFO: renamed from: contentColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1668contentColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.f7513b : this.f7515d;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-jRlVdoo, reason: not valid java name */
    public final j1 m1669copyjRlVdoo(long j10, long j11, long j12, long j13) {
        b2.a aVar = androidx.compose.ui.graphics.b2.Companion;
        if (j10 == aVar.m2349getUnspecified0d7_KjU()) {
            j10 = this.f7512a;
        }
        return new j1(j10, j11 != aVar.m2349getUnspecified0d7_KjU() ? j11 : this.f7513b, j12 != aVar.m2349getUnspecified0d7_KjU() ? j12 : this.f7514c, j13 != aVar.m2349getUnspecified0d7_KjU() ? j13 : this.f7515d, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7512a, j1Var.f7512a) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7513b, j1Var.f7513b) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7514c, j1Var.f7514c) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7515d, j1Var.f7515d);
    }

    /* JADX INFO: renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1670getContainerColor0d7_KjU() {
        return this.f7512a;
    }

    /* JADX INFO: renamed from: getContentColor-0d7_KjU, reason: not valid java name */
    public final long m1671getContentColor0d7_KjU() {
        return this.f7513b;
    }

    /* JADX INFO: renamed from: getDisabledContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1672getDisabledContainerColor0d7_KjU() {
        return this.f7514c;
    }

    /* JADX INFO: renamed from: getDisabledContentColor-0d7_KjU, reason: not valid java name */
    public final long m1673getDisabledContentColor0d7_KjU() {
        return this.f7515d;
    }

    public int hashCode() {
        return (((((androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7512a) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7513b)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7514c)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7515d);
    }

    public j1(long j10, long j11, long j12, long j13) {
        this.f7512a = j10;
        this.f7513b = j11;
        this.f7514c = j12;
        this.f7515d = j13;
    }
}
