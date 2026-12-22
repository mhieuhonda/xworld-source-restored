package androidx.compose.ui.draw;

import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface d extends androidx.compose.ui.node.n {
    @Override // androidx.compose.ui.node.n
    /* synthetic */ void draw(@NotNull a4.d dVar);

    @Override // androidx.compose.ui.node.n, androidx.compose.ui.node.g
    @NotNull
    /* synthetic */ m.c getNode();

    void invalidateDrawCache();

    @Override // androidx.compose.ui.node.n
    /* bridge */ /* synthetic */ void onMeasureResultChanged();
}
