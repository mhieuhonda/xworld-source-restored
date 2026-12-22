package androidx.compose.material3;

import androidx.compose.material3.b2;
import androidx.compose.ui.c;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j4 implements b2.a {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.b f7525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7526b;

    public j4(@NotNull c.b bVar, int i10) {
        this.f7525a = bVar;
        this.f7526b = i10;
    }

    public static /* synthetic */ j4 copy$default(j4 j4Var, c.b bVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bVar = j4Var.f7525a;
        }
        if ((i11 & 2) != 0) {
            i10 = j4Var.f7526b;
        }
        return j4Var.copy(bVar, i10);
    }

    @NotNull
    public final j4 copy(@NotNull c.b bVar, int i10) {
        return new j4(bVar, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j4)) {
            return false;
        }
        j4 j4Var = (j4) obj;
        return Intrinsics.areEqual(this.f7525a, j4Var.f7525a) && this.f7526b == j4Var.f7526b;
    }

    public int hashCode() {
        return (this.f7525a.hashCode() * 31) + this.f7526b;
    }

    @Override // androidx.compose.material3.b2.a
    /* JADX INFO: renamed from: position-95KtPRI */
    public int mo1553position95KtPRI(@NotNull o4.s sVar, long j10, int i10, @NotNull LayoutDirection layoutDirection) {
        return i10 >= o4.u.m5762getWidthimpl(j10) - (this.f7526b * 2) ? androidx.compose.ui.c.Companion.getCenterHorizontally().align(i10, o4.u.m5762getWidthimpl(j10), layoutDirection) : kotlin.ranges.f.coerceIn(this.f7525a.align(i10, o4.u.m5762getWidthimpl(j10), layoutDirection), this.f7526b, (o4.u.m5762getWidthimpl(j10) - this.f7526b) - i10);
    }

    @NotNull
    public String toString() {
        return "Horizontal(alignment=" + this.f7525a + ", margin=" + this.f7526b + ')';
    }
}
