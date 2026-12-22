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
@d(c = "com.reown.android.keyserver.domain.use_case.UnregisterIdentityUseCase", f = "UnregisterIdentityUseCase.kt", i = {0, 0, 0}, l = {10}, m = "invoke-gIAlu-s", n = {"idAuth", "$this$invoke_gIAlu_s_u24lambda_u240", "$i$a$-runCatching-UnregisterIdentityUseCase$invoke$2"}, s = {"L$0", "L$1", "I$0"})
public final class UnregisterIdentityUseCase$invoke$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UnregisterIdentityUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnregisterIdentityUseCase$invoke$1(UnregisterIdentityUseCase unregisterIdentityUseCase, e<? super UnregisterIdentityUseCase$invoke$1> eVar) {
        super(eVar);
        this.this$0 = unregisterIdentityUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM4344invokegIAlus = this.this$0.m4344invokegIAlus(null, this);
        return objM4344invokegIAlus == a.getCOROUTINE_SUSPENDED() ? objM4344invokegIAlus : Result.m4918boximpl(objM4344invokegIAlus);
    }
}
