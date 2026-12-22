package yb;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface d extends e {
    @Override // yb.e
    boolean contains(@NotNull Comparable<Object> comparable);

    @Override // yb.e
    @NotNull
    /* synthetic */ Comparable getEndInclusive();

    @Override // yb.e
    @NotNull
    /* synthetic */ Comparable getStart();

    @Override // yb.e
    boolean isEmpty();

    boolean lessThanOrEquals(@NotNull Comparable<Object> comparable, @NotNull Comparable<Object> comparable2);
}
