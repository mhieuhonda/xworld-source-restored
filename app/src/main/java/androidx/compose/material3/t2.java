package androidx.compose.material3;

import androidx.compose.ui.graphics.b2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class t2 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7714d;

    public /* synthetic */ t2(long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13);
    }

    /* JADX INFO: renamed from: copy-jRlVdoo$default, reason: not valid java name */
    public static /* synthetic */ t2 m1956copyjRlVdoo$default(t2 t2Var, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = t2Var.f7711a;
        }
        long j14 = j10;
        if ((i10 & 2) != 0) {
            j11 = t2Var.f7712b;
        }
        long j15 = j11;
        if ((i10 & 4) != 0) {
            j12 = t2Var.f7713c;
        }
        return t2Var.m1957copyjRlVdoo(j14, j15, j12, (i10 & 8) != 0 ? t2Var.f7714d : j13);
    }

    @NotNull
    /* JADX INFO: renamed from: copy-jRlVdoo, reason: not valid java name */
    public final t2 m1957copyjRlVdoo(long j10, long j11, long j12, long j13) {
        b2.a aVar = androidx.compose.ui.graphics.b2.Companion;
        if (j10 == aVar.m2349getUnspecified0d7_KjU()) {
            j10 = this.f7711a;
        }
        return new t2(j10, j11 != aVar.m2349getUnspecified0d7_KjU() ? j11 : this.f7712b, j12 != aVar.m2349getUnspecified0d7_KjU() ? j12 : this.f7713c, j13 != aVar.m2349getUnspecified0d7_KjU() ? j13 : this.f7714d, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t2)) {
            return false;
        }
        t2 t2Var = (t2) obj;
        return androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7711a, t2Var.f7711a) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7712b, t2Var.f7712b) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7713c, t2Var.f7713c) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7714d, t2Var.f7714d);
    }

    /* JADX INFO: renamed from: getActionContentColor-0d7_KjU, reason: not valid java name */
    public final long m1958getActionContentColor0d7_KjU() {
        return this.f7714d;
    }

    /* JADX INFO: renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1959getContainerColor0d7_KjU() {
        return this.f7711a;
    }

    /* JADX INFO: renamed from: getContentColor-0d7_KjU, reason: not valid java name */
    public final long m1960getContentColor0d7_KjU() {
        return this.f7712b;
    }

    /* JADX INFO: renamed from: getTitleContentColor-0d7_KjU, reason: not valid java name */
    public final long m1961getTitleContentColor0d7_KjU() {
        return this.f7713c;
    }

    public int hashCode() {
        return (((((androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7711a) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7712b)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7713c)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7714d);
    }

    public t2(long j10, long j11, long j12, long j13) {
        this.f7711a = j10;
        this.f7712b = j11;
        this.f7713c = j12;
        this.f7714d = j13;
    }
}
