package androidx.compose.animation;

import androidx.compose.ui.graphics.h6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class w {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.animation.core.c0 f4593c;

    public /* synthetic */ w(float f10, long j10, androidx.compose.animation.core.c0 c0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, j10, c0Var);
    }

    /* JADX INFO: renamed from: copy-bnNdC4k$default, reason: not valid java name */
    public static /* synthetic */ w m299copybnNdC4k$default(w wVar, float f10, long j10, androidx.compose.animation.core.c0 c0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = wVar.f4591a;
        }
        if ((i10 & 2) != 0) {
            j10 = wVar.f4592b;
        }
        if ((i10 & 4) != 0) {
            c0Var = wVar.f4593c;
        }
        return wVar.m301copybnNdC4k(f10, j10, c0Var);
    }

    public final float component1() {
        return this.f4591a;
    }

    /* JADX INFO: renamed from: component2-SzJe1aQ, reason: not valid java name */
    public final long m300component2SzJe1aQ() {
        return this.f4592b;
    }

    @NotNull
    public final androidx.compose.animation.core.c0 component3() {
        return this.f4593c;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-bnNdC4k, reason: not valid java name */
    public final w m301copybnNdC4k(float f10, long j10, @NotNull androidx.compose.animation.core.c0 c0Var) {
        return new w(f10, j10, c0Var, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Float.compare(this.f4591a, wVar.f4591a) == 0 && h6.m2519equalsimpl0(this.f4592b, wVar.f4592b) && Intrinsics.areEqual(this.f4593c, wVar.f4593c);
    }

    @NotNull
    public final androidx.compose.animation.core.c0 getAnimationSpec() {
        return this.f4593c;
    }

    public final float getScale() {
        return this.f4591a;
    }

    /* JADX INFO: renamed from: getTransformOrigin-SzJe1aQ, reason: not valid java name */
    public final long m302getTransformOriginSzJe1aQ() {
        return this.f4592b;
    }

    public int hashCode() {
        return (((Float.floatToIntBits(this.f4591a) * 31) + h6.m2522hashCodeimpl(this.f4592b)) * 31) + this.f4593c.hashCode();
    }

    @NotNull
    public String toString() {
        return "Scale(scale=" + this.f4591a + ", transformOrigin=" + ((Object) h6.m2523toStringimpl(this.f4592b)) + ", animationSpec=" + this.f4593c + ')';
    }

    public w(float f10, long j10, androidx.compose.animation.core.c0 c0Var) {
        this.f4591a = f10;
        this.f4592b = j10;
        this.f4593c = c0Var;
    }
}
