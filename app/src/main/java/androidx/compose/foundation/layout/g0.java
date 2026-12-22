package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d1 f5253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5254b;

    public /* synthetic */ g0(d1 d1Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(d1Var, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.areEqual(this.f5253a, g0Var.f5253a) && p1.m661equalsimpl0(this.f5254b, g0Var.f5254b);
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getBottom(@NotNull o4.e eVar) {
        if (p1.m662hasAnybkgdKaI$foundation_layout_release(this.f5254b, p1.Companion.m671getBottomJoeWqyM())) {
            return this.f5253a.getBottom(eVar);
        }
        return 0;
    }

    @NotNull
    public final d1 getInsets() {
        return this.f5253a;
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getLeft(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection) {
        if (p1.m662hasAnybkgdKaI$foundation_layout_release(this.f5254b, layoutDirection == LayoutDirection.Ltr ? p1.Companion.m667getAllowLeftInLtrJoeWqyM$foundation_layout_release() : p1.Companion.m668getAllowLeftInRtlJoeWqyM$foundation_layout_release())) {
            return this.f5253a.getLeft(eVar, layoutDirection);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getRight(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection) {
        if (p1.m662hasAnybkgdKaI$foundation_layout_release(this.f5254b, layoutDirection == LayoutDirection.Ltr ? p1.Companion.m669getAllowRightInLtrJoeWqyM$foundation_layout_release() : p1.Companion.m670getAllowRightInRtlJoeWqyM$foundation_layout_release())) {
            return this.f5253a.getRight(eVar, layoutDirection);
        }
        return 0;
    }

    /* JADX INFO: renamed from: getSides-JoeWqyM, reason: not valid java name */
    public final int m622getSidesJoeWqyM() {
        return this.f5254b;
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getTop(@NotNull o4.e eVar) {
        if (p1.m662hasAnybkgdKaI$foundation_layout_release(this.f5254b, p1.Companion.m677getTopJoeWqyM())) {
            return this.f5253a.getTop(eVar);
        }
        return 0;
    }

    public int hashCode() {
        return (this.f5253a.hashCode() * 31) + p1.m663hashCodeimpl(this.f5254b);
    }

    @NotNull
    public String toString() {
        return '(' + this.f5253a + " only " + ((Object) p1.m665toStringimpl(this.f5254b)) + ')';
    }

    public g0(d1 d1Var, int i10) {
        this.f5253a = d1Var;
        this.f5254b = i10;
    }
}
