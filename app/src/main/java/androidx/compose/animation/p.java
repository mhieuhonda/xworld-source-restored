package androidx.compose.animation;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class p {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.animation.core.c0 f4583b;

    public p(float f10, @NotNull androidx.compose.animation.core.c0 c0Var) {
        this.f4582a = f10;
        this.f4583b = c0Var;
    }

    public static /* synthetic */ p copy$default(p pVar, float f10, androidx.compose.animation.core.c0 c0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = pVar.f4582a;
        }
        if ((i10 & 2) != 0) {
            c0Var = pVar.f4583b;
        }
        return pVar.copy(f10, c0Var);
    }

    public final float component1() {
        return this.f4582a;
    }

    @NotNull
    public final androidx.compose.animation.core.c0 component2() {
        return this.f4583b;
    }

    @NotNull
    public final p copy(float f10, @NotNull androidx.compose.animation.core.c0 c0Var) {
        return new p(f10, c0Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Float.compare(this.f4582a, pVar.f4582a) == 0 && Intrinsics.areEqual(this.f4583b, pVar.f4583b);
    }

    public final float getAlpha() {
        return this.f4582a;
    }

    @NotNull
    public final androidx.compose.animation.core.c0 getAnimationSpec() {
        return this.f4583b;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.f4582a) * 31) + this.f4583b.hashCode();
    }

    @NotNull
    public String toString() {
        return "Fade(alpha=" + this.f4582a + ", animationSpec=" + this.f4583b + ')';
    }
}
