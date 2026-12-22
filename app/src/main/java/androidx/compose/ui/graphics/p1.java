package androidx.compose.ui.graphics;

import android.graphics.RenderEffect;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class p1 extends n5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n5 f8826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8829e;

    public /* synthetic */ p1(n5 n5Var, float f10, float f11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(n5Var, f10, f11, i10);
    }

    @Override // androidx.compose.ui.graphics.n5
    @NotNull
    public RenderEffect createRenderEffect() {
        return t5.INSTANCE.m2724createBlurEffect8A3gB4(this.f8826b, this.f8827c, this.f8828d, this.f8829e);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        return this.f8827c == p1Var.f8827c && this.f8828d == p1Var.f8828d && f6.m2476equalsimpl0(this.f8829e, p1Var.f8829e) && Intrinsics.areEqual(this.f8826b, p1Var.f8826b);
    }

    public int hashCode() {
        n5 n5Var = this.f8826b;
        return ((((((n5Var != null ? n5Var.hashCode() : 0) * 31) + Float.floatToIntBits(this.f8827c)) * 31) + Float.floatToIntBits(this.f8828d)) * 31) + f6.m2477hashCodeimpl(this.f8829e);
    }

    @NotNull
    public String toString() {
        return "BlurEffect(renderEffect=" + this.f8826b + ", radiusX=" + this.f8827c + ", radiusY=" + this.f8828d + ", edgeTreatment=" + ((Object) f6.m2478toStringimpl(this.f8829e)) + ')';
    }

    public p1(n5 n5Var, float f10, float f11, int i10) {
        super(null);
        this.f8826b = n5Var;
        this.f8827c = f10;
        this.f8828d = f11;
        this.f8829e = i10;
    }

    public /* synthetic */ p1(n5 n5Var, float f10, float f11, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(n5Var, f10, (i11 & 4) != 0 ? f10 : f11, (i11 & 8) != 0 ? f6.Companion.m2480getClamp3opZhB0() : i10, null);
    }
}
