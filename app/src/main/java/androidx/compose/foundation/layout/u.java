package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class u implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d1 f5308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d1 f5309b;

    public u(@NotNull d1 d1Var, @NotNull d1 d1Var2) {
        this.f5308a = d1Var;
        this.f5309b = d1Var2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.areEqual(uVar.f5308a, this.f5308a) && Intrinsics.areEqual(uVar.f5309b, this.f5309b);
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getBottom(@NotNull o4.e eVar) {
        return kotlin.ranges.f.coerceAtLeast(this.f5308a.getBottom(eVar) - this.f5309b.getBottom(eVar), 0);
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getLeft(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection) {
        return kotlin.ranges.f.coerceAtLeast(this.f5308a.getLeft(eVar, layoutDirection) - this.f5309b.getLeft(eVar, layoutDirection), 0);
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getRight(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection) {
        return kotlin.ranges.f.coerceAtLeast(this.f5308a.getRight(eVar, layoutDirection) - this.f5309b.getRight(eVar, layoutDirection), 0);
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getTop(@NotNull o4.e eVar) {
        return kotlin.ranges.f.coerceAtLeast(this.f5308a.getTop(eVar) - this.f5309b.getTop(eVar), 0);
    }

    public int hashCode() {
        return (this.f5308a.hashCode() * 31) + this.f5309b.hashCode();
    }

    @NotNull
    public String toString() {
        return '(' + this.f5308a + " - " + this.f5309b + ')';
    }
}
