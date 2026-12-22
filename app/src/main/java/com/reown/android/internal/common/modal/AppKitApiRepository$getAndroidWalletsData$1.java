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
@d(c = "com.reown.android.internal.common.modal.AppKitApiRepository", f = "AppKitApiRepository.kt", i = {0, 0, 0}, l = {19}, m = "getAndroidWalletsData-gIAlu-s", n = {"sdkType", "$this$getAndroidWalletsData_gIAlu_s_u24lambda_u240", "$i$a$-runCatching-AppKitApiRepository$getAndroidWalletsData$2"}, s = {"L$0", "L$1", "I$0"})
public final class AppKitApiRepository$getAndroidWalletsData$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppKitApiRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppKitApiRepository$getAndroidWalletsData$1(AppKitApiRepository appKitApiRepository, e<? super AppKitApiRepository$getAndroidWalletsData$1> eVar) {
        super(eVar);
        this.this$0 = appKitApiRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM4249getAndroidWalletsDatagIAlus = this.this$0.m4249getAndroidWalletsDatagIAlus(null, this);
        return objM4249getAndroidWalletsDatagIAlus == a.getCOROUTINE_SUSPENDED() ? objM4249getAndroidWalletsDatagIAlus : Result.m4918boximpl(objM4249getAndroidWalletsDatagIAlus);
    }
}
