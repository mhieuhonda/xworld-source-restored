package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface e4 extends q {
    @Override // androidx.compose.material3.q
    /* synthetic */ void dismiss();

    @NotNull
    androidx.compose.animation.core.q0 getTransition();

    @Override // androidx.compose.material3.q
    /* synthetic */ boolean isPersistent();

    @Override // androidx.compose.material3.q
    /* synthetic */ boolean isVisible();

    @Override // androidx.compose.material3.q
    /* synthetic */ void onDispose();

    @Override // androidx.compose.material3.q
    /* synthetic */ Object show(@NotNull MutatePriority mutatePriority, @NotNull kotlin.coroutines.e eVar);
}
