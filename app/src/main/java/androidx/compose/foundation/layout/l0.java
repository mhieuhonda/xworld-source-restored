package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f5263a;

    public l0(@NotNull i0 i0Var) {
        this.f5263a = i0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l0) {
            return Intrinsics.areEqual(((l0) obj).f5263a, this.f5263a);
        }
        return false;
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getBottom(@NotNull o4.e eVar) {
        return eVar.mo23roundToPx0680j_4(this.f5263a.mo601calculateBottomPaddingD9Ej5fM());
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getLeft(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection) {
        return eVar.mo23roundToPx0680j_4(this.f5263a.mo602calculateLeftPaddingu2uoSUM(layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getRight(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection) {
        return eVar.mo23roundToPx0680j_4(this.f5263a.mo603calculateRightPaddingu2uoSUM(layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getTop(@NotNull o4.e eVar) {
        return eVar.mo23roundToPx0680j_4(this.f5263a.mo604calculateTopPaddingD9Ej5fM());
    }

    public int hashCode() {
        return this.f5263a.hashCode();
    }

    @NotNull
    public String toString() {
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        return "PaddingValues(" + ((Object) o4.i.m5613toStringimpl(this.f5263a.mo602calculateLeftPaddingu2uoSUM(layoutDirection))) + ", " + ((Object) o4.i.m5613toStringimpl(this.f5263a.mo604calculateTopPaddingD9Ej5fM())) + ", " + ((Object) o4.i.m5613toStringimpl(this.f5263a.mo603calculateRightPaddingu2uoSUM(layoutDirection))) + ", " + ((Object) o4.i.m5613toStringimpl(this.f5263a.mo601calculateBottomPaddingD9Ej5fM())) + ')';
    }
}
