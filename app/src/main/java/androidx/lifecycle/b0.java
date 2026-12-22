package androidx.lifecycle;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b0 {
    @NotNull
    public static final LifecycleCoroutineScope getLifecycleScope(@NotNull a0 a0Var) {
        Intrinsics.checkNotNullParameter(a0Var, "<this>");
        return LifecycleKt.getCoroutineScope(a0Var.getLifecycle());
    }
}
