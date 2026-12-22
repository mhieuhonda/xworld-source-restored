package androidx.compose.foundation.interaction;

import kotlin.Unit;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface i extends g {
    Object emit(@NotNull f fVar, @NotNull kotlin.coroutines.e<? super Unit> eVar);

    @Override // androidx.compose.foundation.interaction.g
    @NotNull
    /* synthetic */ Flow getInteractions();

    boolean tryEmit(@NotNull f fVar);
}
