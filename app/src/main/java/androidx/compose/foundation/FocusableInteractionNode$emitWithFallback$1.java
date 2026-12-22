package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@pb.d(c = "androidx.compose.foundation.FocusableInteractionNode$emitWithFallback$1", f = "Focusable.kt", i = {}, l = {311}, m = "invokeSuspend", n = {}, s = {})
public final class FocusableInteractionNode$emitWithFallback$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
    final /* synthetic */ androidx.compose.foundation.interaction.f $interaction;
    final /* synthetic */ androidx.compose.foundation.interaction.i $this_emitWithFallback;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusableInteractionNode$emitWithFallback$1(androidx.compose.foundation.interaction.i iVar, androidx.compose.foundation.interaction.f fVar, kotlin.coroutines.e<? super FocusableInteractionNode$emitWithFallback$1> eVar) {
        super(2, eVar);
        this.$this_emitWithFallback = iVar;
        this.$interaction = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.e<Unit> create(Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        return new FocusableInteractionNode$emitWithFallback$1(this.$this_emitWithFallback, this.$interaction, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            kotlin.l.throwOnFailure(obj);
            androidx.compose.foundation.interaction.i iVar = this.$this_emitWithFallback;
            androidx.compose.foundation.interaction.f fVar = this.$interaction;
            this.label = 1;
            if (iVar.emit(fVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.l.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(@NotNull CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
        return ((FocusableInteractionNode$emitWithFallback$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
