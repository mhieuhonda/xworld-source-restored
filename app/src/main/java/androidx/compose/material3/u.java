package androidx.compose.material3;

import androidx.compose.ui.graphics.b2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class u {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7718d;

    public /* synthetic */ u(long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13);
    }

    /* JADX INFO: renamed from: copy-jRlVdoo$default, reason: not valid java name */
    public static /* synthetic */ u m1962copyjRlVdoo$default(u uVar, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = uVar.f7715a;
        }
        long j14 = j10;
        if ((i10 & 2) != 0) {
            j11 = uVar.f7716b;
        }
        long j15 = j11;
        if ((i10 & 4) != 0) {
            j12 = uVar.f7717c;
        }
        return uVar.m1965copyjRlVdoo(j14, j15, j12, (i10 & 8) != 0 ? uVar.f7718d : j13);
    }

    /* JADX INFO: renamed from: containerColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1963containerColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.f7715a : this.f7717c;
    }

    /* JADX INFO: renamed from: contentColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1964contentColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.f7716b : this.f7718d;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-jRlVdoo, reason: not valid java name */
    public final u m1965copyjRlVdoo(long j10, long j11, long j12, long j13) {
        b2.a aVar = androidx.compose.ui.graphics.b2.Companion;
        if (j10 == aVar.m2349getUnspecified0d7_KjU()) {
            j10 = this.f7715a;
        }
        return new u(j10, j11 != aVar.m2349getUnspecified0d7_KjU() ? j11 : this.f7716b, j12 != aVar.m2349getUnspecified0d7_KjU() ? j12 : this.f7717c, j13 != aVar.m2349getUnspecified0d7_KjU() ? j13 : this.f7718d, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7715a, uVar.f7715a) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7716b, uVar.f7716b) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7717c, uVar.f7717c) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7718d, uVar.f7718d);
    }

    /* JADX INFO: renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1966getContainerColor0d7_KjU() {
        return this.f7715a;
    }

    /* JADX INFO: renamed from: getContentColor-0d7_KjU, reason: not valid java name */
    public final long m1967getContentColor0d7_KjU() {
        return this.f7716b;
    }

    /* JADX INFO: renamed from: getDisabledContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1968getDisabledContainerColor0d7_KjU() {
        return this.f7717c;
    }

    /* JADX INFO: renamed from: getDisabledContentColor-0d7_KjU, reason: not valid java name */
    public final long m1969getDisabledContentColor0d7_KjU() {
        return this.f7718d;
    }

    public int hashCode() {
        return (((((androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7715a) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7716b)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7717c)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7718d);
    }

    public u(long j10, long j11, long j12, long j13) {
        this.f7715a = j10;
        this.f7716b = j11;
        this.f7717c = j12;
        this.f7718d = j13;
    }
}
