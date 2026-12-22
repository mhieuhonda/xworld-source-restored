package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements w3 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f7942a;

    public c0(@NotNull Function1<? super t, Object> function1) {
        this.f7942a = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ c0 copy$default(c0 c0Var, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = c0Var.f7942a;
        }
        return c0Var.copy(function1);
    }

    @NotNull
    public final Function1<t, Object> component1() {
        return this.f7942a;
    }

    @NotNull
    public final c0 copy(@NotNull Function1<? super t, Object> function1) {
        return new c0(function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c0) && Intrinsics.areEqual(this.f7942a, ((c0) obj).f7942a);
    }

    @NotNull
    public final Function1<t, Object> getCompute() {
        return this.f7942a;
    }

    public int hashCode() {
        return this.f7942a.hashCode();
    }

    @Override // androidx.compose.runtime.w3
    public Object readValue(@NotNull x1 x1Var) {
        return this.f7942a.invoke(x1Var);
    }

    @Override // androidx.compose.runtime.w3
    @NotNull
    public f2 toProvided(@NotNull s sVar) {
        return new f2(sVar, null, false, null, null, this.f7942a, false);
    }

    @NotNull
    public String toString() {
        return "ComputedValueHolder(compute=" + this.f7942a + ')';
    }
}
