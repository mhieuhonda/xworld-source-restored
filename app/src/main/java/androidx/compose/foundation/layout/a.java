package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d1 f5215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d1 f5216b;

    public a(@NotNull d1 d1Var, @NotNull d1 d1Var2) {
        this.f5215a = d1Var;
        this.f5216b = d1Var2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(aVar.f5215a, this.f5215a) && Intrinsics.areEqual(aVar.f5216b, this.f5216b);
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getBottom(@NotNull o4.e eVar) {
        return this.f5215a.getBottom(eVar) + this.f5216b.getBottom(eVar);
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getLeft(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection) {
        return this.f5215a.getLeft(eVar, layoutDirection) + this.f5216b.getLeft(eVar, layoutDirection);
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getRight(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection) {
        return this.f5215a.getRight(eVar, layoutDirection) + this.f5216b.getRight(eVar, layoutDirection);
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getTop(@NotNull o4.e eVar) {
        return this.f5215a.getTop(eVar) + this.f5216b.getTop(eVar);
    }

    public int hashCode() {
        return this.f5215a.hashCode() + (this.f5216b.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return '(' + this.f5215a + " + " + this.f5216b + ')';
    }
}
