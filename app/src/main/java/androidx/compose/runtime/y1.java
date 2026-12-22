package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class y1 {
    public static final void checkPrecondition(boolean z10, @NotNull Function0<String> function0) {
        if (z10) {
            return;
        }
        throwIllegalStateException(function0.invoke());
    }

    public static final void requirePrecondition(boolean z10, @NotNull Function0<String> function0) {
        if (z10) {
            return;
        }
        throwIllegalArgumentException(function0.invoke());
    }

    public static final void throwIllegalArgumentException(@NotNull String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void throwIllegalStateException(@NotNull String str) {
        throw new IllegalStateException(str);
    }

    public static final void checkPrecondition(boolean z10) {
        if (z10) {
            return;
        }
        throwIllegalStateException("Check failed.");
    }
}
