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
@d(c = "com.reown.android.keyserver.domain.use_case.RegisterIdentityUseCase", f = "RegisterIdentityUseCase.kt", i = {0, 0, 0}, l = {11}, m = "invoke-gIAlu-s", n = {"cacao", "$this$invoke_gIAlu_s_u24lambda_u240", "$i$a$-runCatching-RegisterIdentityUseCase$invoke$2"}, s = {"L$0", "L$1", "I$0"})
public final class RegisterIdentityUseCase$invoke$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RegisterIdentityUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegisterIdentityUseCase$invoke$1(RegisterIdentityUseCase registerIdentityUseCase, e<? super RegisterIdentityUseCase$invoke$1> eVar) {
        super(eVar);
        this.this$0 = registerIdentityUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM4340invokegIAlus = this.this$0.m4340invokegIAlus(null, this);
        return objM4340invokegIAlus == a.getCOROUTINE_SUSPENDED() ? objM4340invokegIAlus : Result.m4918boximpl(objM4340invokegIAlus);
    }
}
