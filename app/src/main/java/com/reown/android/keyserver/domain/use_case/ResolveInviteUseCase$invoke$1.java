package com.reown.android.keyserver.domain.use_case;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import pb.d;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@d(c = "com.reown.android.keyserver.domain.use_case.ResolveInviteUseCase", f = "ResolveInviteUseCase.kt", i = {0, 0, 0}, l = {11}, m = "invoke-t8EI80o", n = {"accountId", "$this$invoke_t8EI80o_u24lambda_u240", "$i$a$-runCatching-ResolveInviteUseCase$invoke$2"}, s = {"L$0", "L$1", "I$0"})
public final class ResolveInviteUseCase$invoke$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ResolveInviteUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResolveInviteUseCase$invoke$1(ResolveInviteUseCase resolveInviteUseCase, e<? super ResolveInviteUseCase$invoke$1> eVar) {
        super(eVar);
        this.this$0 = resolveInviteUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM4343invoket8EI80o = this.this$0.m4343invoket8EI80o(null, this);
        return objM4343invoket8EI80o == a.getCOROUTINE_SUSPENDED() ? objM4343invoket8EI80o : Result.m4918boximpl(objM4343invoket8EI80o);
    }
}
