package androidx.compose.ui.semantics;

import androidx.compose.ui.m;
import androidx.compose.ui.node.o1;
import androidx.compose.ui.node.p1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends m.c implements p1 {
    public static final int $stable = 0;

    @Override // androidx.compose.ui.node.p1
    public void applySemantics(@NotNull s sVar) {
    }

    @Override // androidx.compose.ui.node.p1
    public /* bridge */ /* synthetic */ boolean getShouldClearDescendantSemantics() {
        return o1.a(this);
    }

    @Override // androidx.compose.ui.node.p1
    public /* bridge */ /* synthetic */ boolean getShouldMergeDescendantSemantics() {
        return o1.b(this);
    }
}
