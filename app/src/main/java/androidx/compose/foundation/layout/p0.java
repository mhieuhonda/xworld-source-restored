package androidx.compose.foundation.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f5283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s f5285c;

    public p0() {
        this(0.0f, false, null, 7, null);
    }

    public static /* synthetic */ p0 copy$default(p0 p0Var, float f10, boolean z10, s sVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = p0Var.f5283a;
        }
        if ((i10 & 2) != 0) {
            z10 = p0Var.f5284b;
        }
        if ((i10 & 4) != 0) {
            sVar = p0Var.f5285c;
        }
        return p0Var.copy(f10, z10, sVar);
    }

    public final float component1() {
        return this.f5283a;
    }

    public final boolean component2() {
        return this.f5284b;
    }

    public final s component3() {
        return this.f5285c;
    }

    @NotNull
    public final p0 copy(float f10, boolean z10, s sVar) {
        return new p0(f10, z10, sVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return Float.compare(this.f5283a, p0Var.f5283a) == 0 && this.f5284b == p0Var.f5284b && Intrinsics.areEqual(this.f5285c, p0Var.f5285c);
    }

    public final s getCrossAxisAlignment() {
        return this.f5285c;
    }

    public final boolean getFill() {
        return this.f5284b;
    }

    public final float getWeight() {
        return this.f5283a;
    }

    public int hashCode() {
        int iFloatToIntBits = ((Float.floatToIntBits(this.f5283a) * 31) + androidx.compose.animation.f.a(this.f5284b)) * 31;
        s sVar = this.f5285c;
        return iFloatToIntBits + (sVar == null ? 0 : sVar.hashCode());
    }

    public final void setCrossAxisAlignment(s sVar) {
        this.f5285c = sVar;
    }

    public final void setFill(boolean z10) {
        this.f5284b = z10;
    }

    public final void setWeight(float f10) {
        this.f5283a = f10;
    }

    @NotNull
    public String toString() {
        return "RowColumnParentData(weight=" + this.f5283a + ", fill=" + this.f5284b + ", crossAxisAlignment=" + this.f5285c + ')';
    }

    public p0(float f10, boolean z10, s sVar) {
        this.f5283a = f10;
        this.f5284b = z10;
        this.f5285c = sVar;
    }

    public /* synthetic */ p0(float f10, boolean z10, s sVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0.0f : f10, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? null : sVar);
    }
}
