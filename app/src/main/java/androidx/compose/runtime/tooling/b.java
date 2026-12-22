package androidx.compose.runtime.tooling;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    d find(@NotNull Object obj);

    @NotNull
    Iterable<d> getCompositionGroups();

    boolean isEmpty();
}
