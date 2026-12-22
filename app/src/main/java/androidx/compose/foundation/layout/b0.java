package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d1 f5225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o4.e f5226b;

    public b0(@NotNull d1 d1Var, @NotNull o4.e eVar) {
        this.f5225a = d1Var;
        this.f5226b = eVar;
    }

    @Override // androidx.compose.foundation.layout.i0
    /* JADX INFO: renamed from: calculateBottomPadding-D9Ej5fM, reason: not valid java name */
    public float mo601calculateBottomPaddingD9Ej5fM() {
        o4.e eVar = this.f5226b;
        return eVar.mo26toDpu2uoSUM(this.f5225a.getBottom(eVar));
    }

    @Override // androidx.compose.foundation.layout.i0
    /* JADX INFO: renamed from: calculateLeftPadding-u2uoSUM, reason: not valid java name */
    public float mo602calculateLeftPaddingu2uoSUM(@NotNull LayoutDirection layoutDirection) {
        o4.e eVar = this.f5226b;
        return eVar.mo26toDpu2uoSUM(this.f5225a.getLeft(eVar, layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.i0
    /* JADX INFO: renamed from: calculateRightPadding-u2uoSUM, reason: not valid java name */
    public float mo603calculateRightPaddingu2uoSUM(@NotNull LayoutDirection layoutDirection) {
        o4.e eVar = this.f5226b;
        return eVar.mo26toDpu2uoSUM(this.f5225a.getRight(eVar, layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.i0
    /* JADX INFO: renamed from: calculateTopPadding-D9Ej5fM, reason: not valid java name */
    public float mo604calculateTopPaddingD9Ej5fM() {
        o4.e eVar = this.f5226b;
        return eVar.mo26toDpu2uoSUM(this.f5225a.getTop(eVar));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.areEqual(this.f5225a, b0Var.f5225a) && Intrinsics.areEqual(this.f5226b, b0Var.f5226b);
    }

    @NotNull
    public final d1 getInsets() {
        return this.f5225a;
    }

    public int hashCode() {
        return (this.f5225a.hashCode() * 31) + this.f5226b.hashCode();
    }

    @NotNull
    public String toString() {
        return "InsetsPaddingValues(insets=" + this.f5225a + ", density=" + this.f5226b + ')';
    }
}
