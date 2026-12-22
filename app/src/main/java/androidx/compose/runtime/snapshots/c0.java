package androidx.compose.runtime.snapshots;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface c0 {
    @NotNull
    e0 getFirstStateRecord();

    e0 mergeRecords(@NotNull e0 e0Var, @NotNull e0 e0Var2, @NotNull e0 e0Var3);

    void prependStateRecord(@NotNull e0 e0Var);
}
