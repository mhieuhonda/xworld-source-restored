package f4;

import androidx.compose.ui.m;
import androidx.compose.ui.node.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface a extends g {
    @Override // androidx.compose.ui.node.g
    @NotNull
    /* synthetic */ m.c getNode();

    boolean onPreRotaryScrollEvent(@NotNull c cVar);

    boolean onRotaryScrollEvent(@NotNull c cVar);
}
