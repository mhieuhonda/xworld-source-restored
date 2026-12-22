package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b0 {
    @NotNull
    public static final y asFlexibleType(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        l1 l1VarUnwrap = d0Var.unwrap();
        Intrinsics.checkNotNull(l1VarUnwrap, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return (y) l1VarUnwrap;
    }

    public static final boolean isFlexible(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        return d0Var.unwrap() instanceof y;
    }

    @NotNull
    public static final j0 lowerIfFlexible(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        l1 l1VarUnwrap = d0Var.unwrap();
        if (l1VarUnwrap instanceof y) {
            return ((y) l1VarUnwrap).getLowerBound();
        }
        if (l1VarUnwrap instanceof j0) {
            return (j0) l1VarUnwrap;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final j0 upperIfFlexible(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        l1 l1VarUnwrap = d0Var.unwrap();
        if (l1VarUnwrap instanceof y) {
            return ((y) l1VarUnwrap).getUpperBound();
        }
        if (l1VarUnwrap instanceof j0) {
            return (j0) l1VarUnwrap;
        }
        throw new NoWhenBranchMatchedException();
    }
}
