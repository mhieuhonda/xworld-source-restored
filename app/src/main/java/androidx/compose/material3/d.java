package androidx.compose.material3;

import androidx.compose.material3.b2;
import androidx.compose.ui.c;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b2.a {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.b f7393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b f7394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7395c;

    public d(@NotNull c.b bVar, @NotNull c.b bVar2, int i10) {
        this.f7393a = bVar;
        this.f7394b = bVar2;
        this.f7395c = i10;
    }

    public static /* synthetic */ d copy$default(d dVar, c.b bVar, c.b bVar2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bVar = dVar.f7393a;
        }
        if ((i11 & 2) != 0) {
            bVar2 = dVar.f7394b;
        }
        if ((i11 & 4) != 0) {
            i10 = dVar.f7395c;
        }
        return dVar.copy(bVar, bVar2, i10);
    }

    @NotNull
    public final d copy(@NotNull c.b bVar, @NotNull c.b bVar2, int i10) {
        return new d(bVar, bVar2, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f7393a, dVar.f7393a) && Intrinsics.areEqual(this.f7394b, dVar.f7394b) && this.f7395c == dVar.f7395c;
    }

    public int hashCode() {
        return (((this.f7393a.hashCode() * 31) + this.f7394b.hashCode()) * 31) + this.f7395c;
    }

    @Override // androidx.compose.material3.b2.a
    /* JADX INFO: renamed from: position-95KtPRI */
    public int mo1553position95KtPRI(@NotNull o4.s sVar, long j10, int i10, @NotNull LayoutDirection layoutDirection) {
        int iAlign = this.f7394b.align(0, sVar.getWidth(), layoutDirection);
        return sVar.getLeft() + iAlign + (-this.f7393a.align(0, i10, layoutDirection)) + (layoutDirection == LayoutDirection.Ltr ? this.f7395c : -this.f7395c);
    }

    @NotNull
    public String toString() {
        return "Horizontal(menuAlignment=" + this.f7393a + ", anchorAlignment=" + this.f7394b + ", offset=" + this.f7395c + ')';
    }
}
