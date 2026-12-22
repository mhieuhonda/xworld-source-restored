package com.reown.android.internal.common.explorer.domain.usecase;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import pb.d;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@d(c = "com.reown.android.internal.common.explorer.domain.usecase.GetProjectsWithPaginationUseCase", f = "GetProjectsWithPaginationUseCase.kt", i = {0, 0, 0, 0, 0, 0}, l = {10}, m = "invoke-yxL6bBk", n = {"$this$invoke_yxL6bBk_u24lambda_u241", "page", "entries", "isVerified", "isFeatured", "$i$a$-runCatching-GetProjectsWithPaginationUseCase$invoke$2"}, s = {"L$0", "I$0", "I$1", "Z$0", "Z$1", "I$2"})
public final class GetProjectsWithPaginationUseCase$invoke$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetProjectsWithPaginationUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetProjectsWithPaginationUseCase$invoke$1(GetProjectsWithPaginationUseCase getProjectsWithPaginationUseCase, e<? super GetProjectsWithPaginationUseCase$invoke$1> eVar) {
        super(eVar);
        this.this$0 = getProjectsWithPaginationUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM4239invokeyxL6bBk = this.this$0.m4239invokeyxL6bBk(0, 0, false, false, this);
        return objM4239invokeyxL6bBk == a.getCOROUTINE_SUSPENDED() ? objM4239invokeyxL6bBk : Result.m4918boximpl(objM4239invokeyxL6bBk);
    }
}
