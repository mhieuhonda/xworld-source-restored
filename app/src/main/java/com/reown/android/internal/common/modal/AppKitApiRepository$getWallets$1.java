package com.reown.android.internal.common.modal;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import pb.d;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@d(c = "com.reown.android.internal.common.modal.AppKitApiRepository", f = "AppKitApiRepository.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {37}, m = "getWallets-hUnOzRk", n = {"sdkType", FirebaseAnalytics.Event.SEARCH, "excludeIds", "includeWallets", "$this$getWallets_hUnOzRk_u24lambda_u245", "page", "$i$a$-runCatching-AppKitApiRepository$getWallets$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"})
public final class AppKitApiRepository$getWallets$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppKitApiRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppKitApiRepository$getWallets$1(AppKitApiRepository appKitApiRepository, e<? super AppKitApiRepository$getWallets$1> eVar) {
        super(eVar);
        this.this$0 = appKitApiRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM4250getWalletshUnOzRk = this.this$0.m4250getWalletshUnOzRk(null, 0, null, null, null, this);
        return objM4250getWalletshUnOzRk == a.getCOROUTINE_SUSPENDED() ? objM4250getWalletshUnOzRk : Result.m4918boximpl(objM4250getWalletshUnOzRk);
    }
}
