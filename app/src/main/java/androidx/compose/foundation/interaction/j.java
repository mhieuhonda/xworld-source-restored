package androidx.compose.foundation.interaction;

import kotlin.Unit;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableSharedFlow f5032a = SharedFlowKt.MutableSharedFlow$default(0, 16, BufferOverflow.DROP_OLDEST, 1, null);

    @Override // androidx.compose.foundation.interaction.i
    public Object emit(@NotNull f fVar, @NotNull kotlin.coroutines.e<? super Unit> eVar) {
        Object objEmit = getInteractions().emit(fVar, eVar);
        return objEmit == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.interaction.i
    public boolean tryEmit(@NotNull f fVar) {
        return getInteractions().tryEmit(fVar);
    }

    @Override // androidx.compose.foundation.interaction.i, androidx.compose.foundation.interaction.g
    @NotNull
    public MutableSharedFlow<f> getInteractions() {
        return this.f5032a;
    }
}
