package com.reown.sign.engine.use_case.calls;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@pb.d(c = "com.reown.sign.engine.use_case.calls.SessionAuthenticateUseCase$authenticate$4$1$sessionAuthenticateResult$1", f = "SessionAuthenticateUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SessionAuthenticateUseCase$authenticate$4$1$sessionAuthenticateResult$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Result<? extends Unit>>, Object> {
    final /* synthetic */ Object $sessionAuthenticateDeferred;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionAuthenticateUseCase$authenticate$4$1$sessionAuthenticateResult$1(Object obj, kotlin.coroutines.e<? super SessionAuthenticateUseCase$authenticate$4$1$sessionAuthenticateResult$1> eVar) {
        super(2, eVar);
        this.$sessionAuthenticateDeferred = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.e<Unit> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new SessionAuthenticateUseCase$authenticate$4$1$sessionAuthenticateResult$1(this.$sessionAuthenticateDeferred, eVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Result<? extends Unit>> eVar) {
        return invoke2(coroutineScope, (kotlin.coroutines.e<? super Result<Unit>>) eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.l.throwOnFailure(obj);
        return Result.m4918boximpl(this.$sessionAuthenticateDeferred);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, kotlin.coroutines.e<? super Result<Unit>> eVar) {
        return ((SessionAuthenticateUseCase$authenticate$4$1$sessionAuthenticateResult$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
