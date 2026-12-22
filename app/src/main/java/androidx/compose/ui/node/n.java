package androidx.compose.ui.node;

import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface n extends g {
    void draw(@NotNull a4.d dVar);

    @Override // androidx.compose.ui.node.g
    @NotNull
    /* synthetic */ m.c getNode();

    void onMeasureResultChanged();
}
