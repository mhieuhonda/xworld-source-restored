package androidx.compose.ui.node;

import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface p1 extends g {
    void applySemantics(@NotNull androidx.compose.ui.semantics.s sVar);

    @Override // androidx.compose.ui.node.g
    @NotNull
    /* synthetic */ m.c getNode();

    boolean getShouldClearDescendantSemantics();

    boolean getShouldMergeDescendantSemantics();
}
