package androidx.compose.runtime;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class i3 {
    @NotNull
    public static final <T> f3 neverEqualPolicy() {
        t1 t1Var = t1.INSTANCE;
        Intrinsics.checkNotNull(t1Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.neverEqualPolicy>");
        return t1Var;
    }

    @NotNull
    public static final <T> f3 referentialEqualityPolicy() {
        l2 l2Var = l2.INSTANCE;
        Intrinsics.checkNotNull(l2Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.referentialEqualityPolicy>");
        return l2Var;
    }

    @NotNull
    public static final <T> f3 structuralEqualityPolicy() {
        u3 u3Var = u3.INSTANCE;
        Intrinsics.checkNotNull(u3Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
        return u3Var;
    }
}
