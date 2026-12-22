package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class z0 implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d1 f5331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d1 f5332b;

    public z0(@NotNull d1 d1Var, @NotNull d1 d1Var2) {
        this.f5331a = d1Var;
        this.f5332b = d1Var2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return Intrinsics.areEqual(z0Var.f5331a, this.f5331a) && Intrinsics.areEqual(z0Var.f5332b, this.f5332b);
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getBottom(@NotNull o4.e eVar) {
        return Math.max(this.f5331a.getBottom(eVar), this.f5332b.getBottom(eVar));
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getLeft(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection) {
        return Math.max(this.f5331a.getLeft(eVar, layoutDirection), this.f5332b.getLeft(eVar, layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getRight(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection) {
        return Math.max(this.f5331a.getRight(eVar, layoutDirection), this.f5332b.getRight(eVar, layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getTop(@NotNull o4.e eVar) {
        return Math.max(this.f5331a.getTop(eVar), this.f5332b.getTop(eVar));
    }

    public int hashCode() {
        return this.f5331a.hashCode() + (this.f5332b.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return '(' + this.f5331a + " ∪ " + this.f5332b + ')';
    }
}
