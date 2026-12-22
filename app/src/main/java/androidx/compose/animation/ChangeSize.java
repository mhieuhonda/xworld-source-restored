package androidx.compose.animation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ChangeSize {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.c f4237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f4238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.animation.core.c0 f4239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4240d;

    public ChangeSize(@NotNull androidx.compose.ui.c cVar, @NotNull Function1<? super o4.u, o4.u> function1, @NotNull androidx.compose.animation.core.c0 c0Var, boolean z10) {
        this.f4237a = cVar;
        this.f4238b = function1;
        this.f4239c = c0Var;
        this.f4240d = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChangeSize copy$default(ChangeSize changeSize, androidx.compose.ui.c cVar, Function1 function1, androidx.compose.animation.core.c0 c0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cVar = changeSize.f4237a;
        }
        if ((i10 & 2) != 0) {
            function1 = changeSize.f4238b;
        }
        if ((i10 & 4) != 0) {
            c0Var = changeSize.f4239c;
        }
        if ((i10 & 8) != 0) {
            z10 = changeSize.f4240d;
        }
        return changeSize.copy(cVar, function1, c0Var, z10);
    }

    @NotNull
    public final androidx.compose.ui.c component1() {
        return this.f4237a;
    }

    @NotNull
    public final Function1<o4.u, o4.u> component2() {
        return this.f4238b;
    }

    @NotNull
    public final androidx.compose.animation.core.c0 component3() {
        return this.f4239c;
    }

    public final boolean component4() {
        return this.f4240d;
    }

    @NotNull
    public final ChangeSize copy(@NotNull androidx.compose.ui.c cVar, @NotNull Function1<? super o4.u, o4.u> function1, @NotNull androidx.compose.animation.core.c0 c0Var, boolean z10) {
        return new ChangeSize(cVar, function1, c0Var, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChangeSize)) {
            return false;
        }
        ChangeSize changeSize = (ChangeSize) obj;
        return Intrinsics.areEqual(this.f4237a, changeSize.f4237a) && Intrinsics.areEqual(this.f4238b, changeSize.f4238b) && Intrinsics.areEqual(this.f4239c, changeSize.f4239c) && this.f4240d == changeSize.f4240d;
    }

    @NotNull
    public final androidx.compose.ui.c getAlignment() {
        return this.f4237a;
    }

    @NotNull
    public final androidx.compose.animation.core.c0 getAnimationSpec() {
        return this.f4239c;
    }

    public final boolean getClip() {
        return this.f4240d;
    }

    @NotNull
    public final Function1<o4.u, o4.u> getSize() {
        return this.f4238b;
    }

    public int hashCode() {
        return (((((this.f4237a.hashCode() * 31) + this.f4238b.hashCode()) * 31) + this.f4239c.hashCode()) * 31) + f.a(this.f4240d);
    }

    @NotNull
    public String toString() {
        return "ChangeSize(alignment=" + this.f4237a + ", size=" + this.f4238b + ", animationSpec=" + this.f4239c + ", clip=" + this.f4240d + ')';
    }

    public /* synthetic */ ChangeSize(androidx.compose.ui.c cVar, Function1 function1, androidx.compose.animation.core.c0 c0Var, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, (i10 & 2) != 0 ? new Function1<o4.u, o4.u>() { // from class: androidx.compose.animation.ChangeSize.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ o4.u invoke(o4.u uVar) {
                return o4.u.m5754boximpl(m194invokemzRDjE0(uVar.m5766unboximpl()));
            }

            /* JADX INFO: renamed from: invoke-mzRDjE0, reason: not valid java name */
            public final long m194invokemzRDjE0(long j10) {
                return o4.v.IntSize(0, 0);
            }
        } : function1, c0Var, (i10 & 8) != 0 ? true : z10);
    }
}
