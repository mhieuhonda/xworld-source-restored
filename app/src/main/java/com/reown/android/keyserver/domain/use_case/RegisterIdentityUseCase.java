package com.reown.android.keyserver.domain.use_case;

import androidx.core.app.v;
import com.reown.android.keyserver.data.service.KeyServerService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086B¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/reown/android/keyserver/domain/use_case/RegisterIdentityUseCase;", "", "Lcom/reown/android/keyserver/data/service/KeyServerService;", v.CATEGORY_SERVICE, "<init>", "(Lcom/reown/android/keyserver/data/service/KeyServerService;)V", "Lcom/reown/android/internal/common/signing/cacao/Cacao;", "cacao", "Lkotlin/Result;", "", "invoke-gIAlu-s", "(Lcom/reown/android/internal/common/signing/cacao/Cacao;Lkotlin/coroutines/e;)Ljava/lang/Object;", "invoke", "Lcom/reown/android/keyserver/data/service/KeyServerService;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RegisterIdentityUseCase {

    @NotNull
    private final KeyServerService service;

    public RegisterIdentityUseCase(@NotNull KeyServerService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m4340invokegIAlus(@org.jetbrains.annotations.NotNull com.reown.android.internal.common.signing.cacao.Cacao r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.reown.android.keyserver.domain.use_case.RegisterIdentityUseCase$invoke$1
            if (r0 == 0) goto L13
            r0 = r6
            com.reown.android.keyserver.domain.use_case.RegisterIdentityUseCase$invoke$1 r0 = (com.reown.android.keyserver.domain.use_case.RegisterIdentityUseCase$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.reown.android.keyserver.domain.use_case.RegisterIdentityUseCase$invoke$1 r0 = new com.reown.android.keyserver.domain.use_case.RegisterIdentityUseCase$invoke$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r5 = r0.L$1
            com.reown.android.keyserver.domain.use_case.RegisterIdentityUseCase r5 = (com.reown.android.keyserver.domain.use_case.RegisterIdentityUseCase) r5
            java.lang.Object r5 = r0.L$0
            com.reown.android.internal.common.signing.cacao.Cacao r5 = (com.reown.android.internal.common.signing.cacao.Cacao) r5
            kotlin.l.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L31
            goto L5f
        L31:
            r5 = move-exception
            goto L6b
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            kotlin.l.throwOnFailure(r6)
            kotlin.Result$a r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L31
            com.reown.android.keyserver.data.service.KeyServerService r6 = r4.service     // Catch: java.lang.Throwable -> L31
            com.reown.android.keyserver.model.KeyServerBody$RegisterIdentity r2 = new com.reown.android.keyserver.model.KeyServerBody$RegisterIdentity     // Catch: java.lang.Throwable -> L31
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = pb.h.nullOutSpilledVariable(r5)     // Catch: java.lang.Throwable -> L31
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = pb.h.nullOutSpilledVariable(r4)     // Catch: java.lang.Throwable -> L31
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L31
            r5 = 0
            r0.I$0 = r5     // Catch: java.lang.Throwable -> L31
            r0.label = r3     // Catch: java.lang.Throwable -> L31
            java.lang.Object r6 = r6.registerIdentity(r2, r0)     // Catch: java.lang.Throwable -> L31
            if (r6 != r1) goto L5f
            return r1
        L5f:
            retrofit2.Response r6 = (retrofit2.Response) r6     // Catch: java.lang.Throwable -> L31
            com.reown.android.keyserver.domain.use_case.UtilsKt.unwrapUnit(r6)     // Catch: java.lang.Throwable -> L31
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = kotlin.Result.m4919constructorimpl(r5)     // Catch: java.lang.Throwable -> L31
            return r5
        L6b:
            kotlin.Result$a r6 = kotlin.Result.INSTANCE
            java.lang.Object r5 = kotlin.l.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m4919constructorimpl(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reown.android.keyserver.domain.use_case.RegisterIdentityUseCase.m4340invokegIAlus(com.reown.android.internal.common.signing.cacao.Cacao, kotlin.coroutines.e):java.lang.Object");
    }
}
