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
@d(c = "com.reown.android.keyserver.domain.use_case.UnregisterInviteUseCase", f = "UnregisterInviteUseCase.kt", i = {0, 0, 0}, l = {10}, m = "invoke-gIAlu-s", n = {"idAuth", "$this$invoke_gIAlu_s_u24lambda_u240", "$i$a$-runCatching-UnregisterInviteUseCase$invoke$2"}, s = {"L$0", "L$1", "I$0"})
public final class UnregisterInviteUseCase$invoke$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UnregisterInviteUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnregisterInviteUseCase$invoke$1(UnregisterInviteUseCase unregisterInviteUseCase, e<? super UnregisterInviteUseCase$invoke$1> eVar) {
        super(eVar);
        this.this$0 = unregisterInviteUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM4345invokegIAlus = this.this$0.m4345invokegIAlus(null, this);
        return objM4345invokegIAlus == a.getCOROUTINE_SUSPENDED() ? objM4345invokegIAlus : Result.m4918boximpl(objM4345invokegIAlus);
    }
}
