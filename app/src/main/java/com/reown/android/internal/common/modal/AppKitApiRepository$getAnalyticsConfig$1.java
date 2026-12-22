package com.reown.android.internal.common.modal;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import pb.d;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@d(c = "com.reown.android.internal.common.modal.AppKitApiRepository", f = "AppKitApiRepository.kt", i = {0, 0, 0}, l = {25}, m = "getAnalyticsConfig-gIAlu-s", n = {"sdkType", "$this$getAnalyticsConfig_gIAlu_s_u24lambda_u243", "$i$a$-runCatching-AppKitApiRepository$getAnalyticsConfig$2"}, s = {"L$0", "L$1", "I$0"})
public final class AppKitApiRepository$getAnalyticsConfig$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppKitApiRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppKitApiRepository$getAnalyticsConfig$1(AppKitApiRepository appKitApiRepository, e<? super AppKitApiRepository$getAnalyticsConfig$1> eVar) {
        super(eVar);
        this.this$0 = appKitApiRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM4248getAnalyticsConfiggIAlus = this.this$0.m4248getAnalyticsConfiggIAlus(null, this);
        return objM4248getAnalyticsConfiggIAlus == a.getCOROUTINE_SUSPENDED() ? objM4248getAnalyticsConfiggIAlus : Result.m4918boximpl(objM4248getAnalyticsConfiggIAlus);
    }
}
