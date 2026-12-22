package com.reown.android.internal.common.explorer.domain.usecase;

import com.reown.android.internal.common.explorer.ExplorerRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086B¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/reown/android/internal/common/explorer/domain/usecase/GetNotifyConfigUseCase;", "", "Lcom/reown/android/internal/common/explorer/ExplorerRepository;", "explorerRepository", "<init>", "(Lcom/reown/android/internal/common/explorer/ExplorerRepository;)V", "", "appDomain", "Lkotlin/Result;", "Lcom/reown/android/internal/common/explorer/data/model/NotifyConfig;", "invoke-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/e;)Ljava/lang/Object;", "invoke", "Lcom/reown/android/internal/common/explorer/ExplorerRepository;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetNotifyConfigUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetNotifyConfigUseCase.kt\ncom/reown/android/internal/common/explorer/domain/usecase/GetNotifyConfigUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,9:1\n1#2:10\n*E\n"})
public final class GetNotifyConfigUseCase {

    @NotNull
    private final ExplorerRepository explorerRepository;

    public GetNotifyConfigUseCase(@NotNull ExplorerRepository explorerRepository) {
        Intrinsics.checkNotNullParameter(explorerRepository, "explorerRepository");
        this.explorerRepository = explorerRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m4238invokegIAlus(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super kotlin.Result<com.reown.android.internal.common.explorer.data.model.NotifyConfig>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.reown.android.internal.common.explorer.domain.usecase.GetNotifyConfigUseCase$invoke$1
            if (r0 == 0) goto L13
            r0 = r6
            com.reown.android.internal.common.explorer.domain.usecase.GetNotifyConfigUseCase$invoke$1 r0 = (com.reown.android.internal.common.explorer.domain.usecase.GetNotifyConfigUseCase$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.reown.android.internal.common.explorer.domain.usecase.GetNotifyConfigUseCase$invoke$1 r0 = new com.reown.android.internal.common.explorer.domain.usecase.GetNotifyConfigUseCase$invoke$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r5 = r0.L$1
            com.reown.android.internal.common.explorer.domain.usecase.GetNotifyConfigUseCase r5 = (com.reown.android.internal.common.explorer.domain.usecase.GetNotifyConfigUseCase) r5
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.l.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L31
            goto L5a
        L31:
            r5 = move-exception
            goto L61
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            kotlin.l.throwOnFailure(r6)
            kotlin.Result$a r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L31
            com.reown.android.internal.common.explorer.ExplorerRepository r6 = r4.explorerRepository     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = pb.h.nullOutSpilledVariable(r5)     // Catch: java.lang.Throwable -> L31
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = pb.h.nullOutSpilledVariable(r4)     // Catch: java.lang.Throwable -> L31
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L31
            r2 = 0
            r0.I$0 = r2     // Catch: java.lang.Throwable -> L31
            r0.label = r3     // Catch: java.lang.Throwable -> L31
            java.lang.Object r6 = r6.getNotifyConfig(r5, r0)     // Catch: java.lang.Throwable -> L31
            if (r6 != r1) goto L5a
            return r1
        L5a:
            com.reown.android.internal.common.explorer.data.model.NotifyConfig r6 = (com.reown.android.internal.common.explorer.data.model.NotifyConfig) r6     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = kotlin.Result.m4919constructorimpl(r6)     // Catch: java.lang.Throwable -> L31
            return r5
        L61:
            kotlin.Result$a r6 = kotlin.Result.INSTANCE
            java.lang.Object r5 = kotlin.l.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m4919constructorimpl(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reown.android.internal.common.explorer.domain.usecase.GetNotifyConfigUseCase.m4238invokegIAlus(java.lang.String, kotlin.coroutines.e):java.lang.Object");
    }
}
