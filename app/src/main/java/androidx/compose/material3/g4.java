package androidx.compose.material3;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface g4 {
    androidx.compose.animation.core.v getFlingAnimationSpec();

    @NotNull
    androidx.compose.ui.input.nestedscroll.b getNestedScrollConnection();

    androidx.compose.animation.core.f getSnapAnimationSpec();

    @NotNull
    TopAppBarState getState();

    boolean isPinned();
}
