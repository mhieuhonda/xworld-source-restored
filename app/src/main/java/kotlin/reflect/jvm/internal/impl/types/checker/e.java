package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.d0;
import kotlin.reflect.jvm.internal.impl.types.z0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface e {
    public static final e DEFAULT = j.Companion.getDefault();

    public interface a {
        boolean equals(@NotNull z0 z0Var, @NotNull z0 z0Var2);
    }

    boolean equalTypes(@NotNull d0 d0Var, @NotNull d0 d0Var2);

    boolean isSubtypeOf(@NotNull d0 d0Var, @NotNull d0 d0Var2);
}
