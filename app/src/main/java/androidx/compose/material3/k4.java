package androidx.compose.material3;

import androidx.compose.material3.b2;
import androidx.compose.ui.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class k4 implements b2.b {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.InterfaceC0137c f7537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7538b;

    public k4(@NotNull c.InterfaceC0137c interfaceC0137c, int i10) {
        this.f7537a = interfaceC0137c;
        this.f7538b = i10;
    }

    public static /* synthetic */ k4 copy$default(k4 k4Var, c.InterfaceC0137c interfaceC0137c, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC0137c = k4Var.f7537a;
        }
        if ((i11 & 2) != 0) {
            i10 = k4Var.f7538b;
        }
        return k4Var.copy(interfaceC0137c, i10);
    }

    @NotNull
    public final k4 copy(@NotNull c.InterfaceC0137c interfaceC0137c, int i10) {
        return new k4(interfaceC0137c, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k4)) {
            return false;
        }
        k4 k4Var = (k4) obj;
        return Intrinsics.areEqual(this.f7537a, k4Var.f7537a) && this.f7538b == k4Var.f7538b;
    }

    public int hashCode() {
        return (this.f7537a.hashCode() * 31) + this.f7538b;
    }

    @Override // androidx.compose.material3.b2.b
    /* JADX INFO: renamed from: position-JVtK1S4 */
    public int mo1554positionJVtK1S4(@NotNull o4.s sVar, long j10, int i10) {
        return i10 >= o4.u.m5761getHeightimpl(j10) - (this.f7538b * 2) ? androidx.compose.ui.c.Companion.getCenterVertically().align(i10, o4.u.m5761getHeightimpl(j10)) : kotlin.ranges.f.coerceIn(this.f7537a.align(i10, o4.u.m5761getHeightimpl(j10)), this.f7538b, (o4.u.m5761getHeightimpl(j10) - this.f7538b) - i10);
    }

    @NotNull
    public String toString() {
        return "Vertical(alignment=" + this.f7537a + ", margin=" + this.f7538b + ')';
    }
}
