package androidx.compose.material3;

import androidx.compose.ui.graphics.b2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f4 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7432e;

    public /* synthetic */ f4(long j10, long j11, long j12, long j13, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14);
    }

    /* JADX INFO: renamed from: copy-t635Npw$default, reason: not valid java name */
    public static /* synthetic */ f4 m1611copyt635Npw$default(f4 f4Var, long j10, long j11, long j12, long j13, long j14, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f4Var.f7428a;
        }
        long j15 = j10;
        if ((i10 & 2) != 0) {
            j11 = f4Var.f7429b;
        }
        return f4Var.m1613copyt635Npw(j15, j11, (i10 & 4) != 0 ? f4Var.f7430c : j12, (i10 & 8) != 0 ? f4Var.f7431d : j13, (i10 & 16) != 0 ? f4Var.f7432e : j14);
    }

    /* JADX INFO: renamed from: containerColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1612containerColorvNxB06k$material3_release(float f10) {
        return androidx.compose.ui.graphics.d2.m2422lerpjxsXWHM(this.f7428a, this.f7429b, androidx.compose.animation.core.b0.getFastOutLinearInEasing().transform(f10));
    }

    @NotNull
    /* JADX INFO: renamed from: copy-t635Npw, reason: not valid java name */
    public final f4 m1613copyt635Npw(long j10, long j11, long j12, long j13, long j14) {
        b2.a aVar = androidx.compose.ui.graphics.b2.Companion;
        return new f4(j10 != aVar.m2349getUnspecified0d7_KjU() ? j10 : this.f7428a, j11 != aVar.m2349getUnspecified0d7_KjU() ? j11 : this.f7429b, j12 != aVar.m2349getUnspecified0d7_KjU() ? j12 : this.f7430c, j13 != aVar.m2349getUnspecified0d7_KjU() ? j13 : this.f7431d, j14 != aVar.m2349getUnspecified0d7_KjU() ? j14 : this.f7432e, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof f4)) {
            return false;
        }
        f4 f4Var = (f4) obj;
        return androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7428a, f4Var.f7428a) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7429b, f4Var.f7429b) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7430c, f4Var.f7430c) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7431d, f4Var.f7431d) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7432e, f4Var.f7432e);
    }

    /* JADX INFO: renamed from: getActionIconContentColor-0d7_KjU, reason: not valid java name */
    public final long m1614getActionIconContentColor0d7_KjU() {
        return this.f7432e;
    }

    /* JADX INFO: renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1615getContainerColor0d7_KjU() {
        return this.f7428a;
    }

    /* JADX INFO: renamed from: getNavigationIconContentColor-0d7_KjU, reason: not valid java name */
    public final long m1616getNavigationIconContentColor0d7_KjU() {
        return this.f7430c;
    }

    /* JADX INFO: renamed from: getScrolledContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1617getScrolledContainerColor0d7_KjU() {
        return this.f7429b;
    }

    /* JADX INFO: renamed from: getTitleContentColor-0d7_KjU, reason: not valid java name */
    public final long m1618getTitleContentColor0d7_KjU() {
        return this.f7431d;
    }

    public int hashCode() {
        return (((((((androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7428a) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7429b)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7430c)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7431d)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7432e);
    }

    public f4(long j10, long j11, long j12, long j13, long j14) {
        this.f7428a = j10;
        this.f7429b = j11;
        this.f7430c = j12;
        this.f7431d = j13;
        this.f7432e = j14;
    }
}
