package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements i0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5262d;

    public /* synthetic */ k0(float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13);
    }

    /* JADX INFO: renamed from: getBottom-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m641getBottomD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: getEnd-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m642getEndD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: getStart-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m643getStartD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: getTop-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m644getTopD9Ej5fM$annotations() {
    }

    @Override // androidx.compose.foundation.layout.i0
    /* JADX INFO: renamed from: calculateBottomPadding-D9Ej5fM */
    public float mo601calculateBottomPaddingD9Ej5fM() {
        return this.f5262d;
    }

    @Override // androidx.compose.foundation.layout.i0
    /* JADX INFO: renamed from: calculateLeftPadding-u2uoSUM */
    public float mo602calculateLeftPaddingu2uoSUM(@NotNull LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? this.f5259a : this.f5261c;
    }

    @Override // androidx.compose.foundation.layout.i0
    /* JADX INFO: renamed from: calculateRightPadding-u2uoSUM */
    public float mo603calculateRightPaddingu2uoSUM(@NotNull LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? this.f5261c : this.f5259a;
    }

    @Override // androidx.compose.foundation.layout.i0
    /* JADX INFO: renamed from: calculateTopPadding-D9Ej5fM */
    public float mo604calculateTopPaddingD9Ej5fM() {
        return this.f5260b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return o4.i.m5607equalsimpl0(this.f5259a, k0Var.f5259a) && o4.i.m5607equalsimpl0(this.f5260b, k0Var.f5260b) && o4.i.m5607equalsimpl0(this.f5261c, k0Var.f5261c) && o4.i.m5607equalsimpl0(this.f5262d, k0Var.f5262d);
    }

    /* JADX INFO: renamed from: getBottom-D9Ej5fM, reason: not valid java name */
    public final float m645getBottomD9Ej5fM() {
        return this.f5262d;
    }

    /* JADX INFO: renamed from: getEnd-D9Ej5fM, reason: not valid java name */
    public final float m646getEndD9Ej5fM() {
        return this.f5261c;
    }

    /* JADX INFO: renamed from: getStart-D9Ej5fM, reason: not valid java name */
    public final float m647getStartD9Ej5fM() {
        return this.f5259a;
    }

    /* JADX INFO: renamed from: getTop-D9Ej5fM, reason: not valid java name */
    public final float m648getTopD9Ej5fM() {
        return this.f5260b;
    }

    public int hashCode() {
        return (((((o4.i.m5608hashCodeimpl(this.f5259a) * 31) + o4.i.m5608hashCodeimpl(this.f5260b)) * 31) + o4.i.m5608hashCodeimpl(this.f5261c)) * 31) + o4.i.m5608hashCodeimpl(this.f5262d);
    }

    @NotNull
    public String toString() {
        return "PaddingValues(start=" + ((Object) o4.i.m5613toStringimpl(this.f5259a)) + ", top=" + ((Object) o4.i.m5613toStringimpl(this.f5260b)) + ", end=" + ((Object) o4.i.m5613toStringimpl(this.f5261c)) + ", bottom=" + ((Object) o4.i.m5613toStringimpl(this.f5262d)) + ')';
    }

    public k0(float f10, float f11, float f12, float f13) {
        this.f5259a = f10;
        this.f5260b = f11;
        this.f5261c = f12;
        this.f5262d = f13;
    }

    public /* synthetic */ k0(float f10, float f11, float f12, float f13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? o4.i.m5602constructorimpl(0) : f10, (i10 & 2) != 0 ? o4.i.m5602constructorimpl(0) : f11, (i10 & 4) != 0 ? o4.i.m5602constructorimpl(0) : f12, (i10 & 8) != 0 ? o4.i.m5602constructorimpl(0) : f13, null);
    }
}
