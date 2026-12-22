package androidx.compose.animation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f4280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.animation.core.c0 f4281b;

    public a0(@NotNull Function1<? super o4.u, o4.q> function1, @NotNull androidx.compose.animation.core.c0 c0Var) {
        this.f4280a = function1;
        this.f4281b = c0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a0 copy$default(a0 a0Var, Function1 function1, androidx.compose.animation.core.c0 c0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = a0Var.f4280a;
        }
        if ((i10 & 2) != 0) {
            c0Var = a0Var.f4281b;
        }
        return a0Var.copy(function1, c0Var);
    }

    @NotNull
    public final Function1<o4.u, o4.q> component1() {
        return this.f4280a;
    }

    @NotNull
    public final androidx.compose.animation.core.c0 component2() {
        return this.f4281b;
    }

    @NotNull
    public final a0 copy(@NotNull Function1<? super o4.u, o4.q> function1, @NotNull androidx.compose.animation.core.c0 c0Var) {
        return new a0(function1, c0Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.areEqual(this.f4280a, a0Var.f4280a) && Intrinsics.areEqual(this.f4281b, a0Var.f4281b);
    }

    @NotNull
    public final androidx.compose.animation.core.c0 getAnimationSpec() {
        return this.f4281b;
    }

    @NotNull
    public final Function1<o4.u, o4.q> getSlideOffset() {
        return this.f4280a;
    }

    public int hashCode() {
        return (this.f4280a.hashCode() * 31) + this.f4281b.hashCode();
    }

    @NotNull
    public String toString() {
        return "Slide(slideOffset=" + this.f4280a + ", animationSpec=" + this.f4281b + ')';
    }
}
