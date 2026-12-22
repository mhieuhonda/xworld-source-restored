package androidx.compose.runtime.changelist;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final int $stable = 0;

    public static /* synthetic */ String toDebugString$default(g gVar, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toDebugString");
        }
        if ((i10 & 1) != 0) {
            str = "  ";
        }
        return gVar.toDebugString(str);
    }

    @NotNull
    public abstract String toDebugString(@NotNull String str);
}
