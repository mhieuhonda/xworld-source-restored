package androidx.compose.runtime.tooling;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface d extends b {
    @Override // androidx.compose.runtime.tooling.b
    /* bridge */ /* synthetic */ d find(@NotNull Object obj);

    @Override // androidx.compose.runtime.tooling.b
    @NotNull
    /* synthetic */ Iterable getCompositionGroups();

    @NotNull
    Iterable<Object> getData();

    int getGroupSize();

    Object getIdentity();

    @NotNull
    Object getKey();

    Object getNode();

    int getSlotsSize();

    String getSourceInfo();

    @Override // androidx.compose.runtime.tooling.b
    /* synthetic */ boolean isEmpty();
}
