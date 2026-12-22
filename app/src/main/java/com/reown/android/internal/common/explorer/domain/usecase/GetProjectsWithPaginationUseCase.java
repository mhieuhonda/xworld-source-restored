package com.reown.android.internal.common.explorer.domain.usecase;

import com.reown.android.internal.common.explorer.ExplorerRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J<\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0086B¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/reown/android/internal/common/explorer/domain/usecase/GetProjectsWithPaginationUseCase;", "", "Lcom/reown/android/internal/common/explorer/ExplorerRepository;", "explorerRepository", "<init>", "(Lcom/reown/android/internal/common/explorer/ExplorerRepository;)V", "", "page", "entries", "", "isVerified", "isFeatured", "Lkotlin/Result;", "", "Lcom/reown/android/internal/common/explorer/data/model/Project;", "invoke-yxL6bBk", "(IIZZLkotlin/coroutines/e;)Ljava/lang/Object;", "invoke", "Lcom/reown/android/internal/common/explorer/ExplorerRepository;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetProjectsWithPaginationUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetProjectsWithPaginationUseCase.kt\ncom/reown/android/internal/common/explorer/domain/usecase/GetProjectsWithPaginationUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,12:1\n1#2:13\n1056#3:14\n*S KotlinDebug\n*F\n+ 1 GetProjectsWithPaginationUseCase.kt\ncom/reown/android/internal/common/explorer/domain/usecase/GetProjectsWithPaginationUseCase\n*L\n10#1:14\n*E\n"})
public final class GetProjectsWithPaginationUseCase {

    @NotNull
    private final ExplorerRepository explorerRepository;

    public GetProjectsWithPaginationUseCase(@NotNull ExplorerRepository explorerRepository) {
        Intrinsics.checkNotNullParameter(explorerRepository, "explorerRepository");
        this.explorerRepository = explorerRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX INFO: renamed from: invoke-yxL6bBk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m4239invokeyxL6bBk(int r8, int r9, boolean r10, boolean r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super kotlin.Result<? extends java.util.List<com.reown.android.internal.common.explorer.data.model.Project>>> r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof com.reown.android.internal.common.explorer.domain.usecase.GetProjectsWithPaginationUseCase$invoke$1
            if (r0 == 0) goto L14
            r0 = r12
            com.reown.android.internal.common.explorer.domain.usecase.GetProjectsWithPaginationUseCase$invoke$1 r0 = (com.reown.android.internal.common.explorer.domain.usecase.GetProjectsWithPaginationUseCase$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.reown.android.internal.common.explorer.domain.usecase.GetProjectsWithPaginationUseCase$invoke$1 r0 = new com.reown.android.internal.common.explorer.domain.usecase.GetProjectsWithPaginationUseCase$invoke$1
            r0.<init>(r7, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L3a
            if (r1 != r2) goto L32
            java.lang.Object r8 = r6.L$0
            com.reown.android.internal.common.explorer.domain.usecase.GetProjectsWithPaginationUseCase r8 = (com.reown.android.internal.common.explorer.domain.usecase.GetProjectsWithPaginationUseCase) r8
            kotlin.l.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L2f
            goto L5f
        L2f:
            r0 = move-exception
            r8 = r0
            goto L75
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            kotlin.l.throwOnFailure(r12)
            kotlin.Result$a r12 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L2f
            com.reown.android.internal.common.explorer.ExplorerRepository r1 = r7.explorerRepository     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r12 = pb.h.nullOutSpilledVariable(r7)     // Catch: java.lang.Throwable -> L2f
            r6.L$0 = r12     // Catch: java.lang.Throwable -> L2f
            r6.I$0 = r8     // Catch: java.lang.Throwable -> L2f
            r6.I$1 = r9     // Catch: java.lang.Throwable -> L2f
            r6.Z$0 = r10     // Catch: java.lang.Throwable -> L2f
            r6.Z$1 = r11     // Catch: java.lang.Throwable -> L2f
            r12 = 0
            r6.I$2 = r12     // Catch: java.lang.Throwable -> L2f
            r6.label = r2     // Catch: java.lang.Throwable -> L2f
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            java.lang.Object r12 = r1.getProjects(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L2f
            if (r12 != r0) goto L5f
            return r0
        L5f:
            com.reown.android.internal.common.explorer.data.model.ProjectListing r12 = (com.reown.android.internal.common.explorer.data.model.ProjectListing) r12     // Catch: java.lang.Throwable -> L2f
            java.util.List r8 = r12.getProjects()     // Catch: java.lang.Throwable -> L2f
            java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch: java.lang.Throwable -> L2f
            com.reown.android.internal.common.explorer.domain.usecase.GetProjectsWithPaginationUseCase$invoke_yxL6bBk$lambda$1$$inlined$sortedBy$1 r9 = new com.reown.android.internal.common.explorer.domain.usecase.GetProjectsWithPaginationUseCase$invoke_yxL6bBk$lambda$1$$inlined$sortedBy$1     // Catch: java.lang.Throwable -> L2f
            r9.<init>()     // Catch: java.lang.Throwable -> L2f
            java.util.List r8 = kotlin.collections.p0.sortedWith(r8, r9)     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = kotlin.Result.m4919constructorimpl(r8)     // Catch: java.lang.Throwable -> L2f
            return r8
        L75:
            kotlin.Result$a r9 = kotlin.Result.INSTANCE
            java.lang.Object r8 = kotlin.l.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m4919constructorimpl(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reown.android.internal.common.explorer.domain.usecase.GetProjectsWithPaginationUseCase.m4239invokeyxL6bBk(int, int, boolean, boolean, kotlin.coroutines.e):java.lang.Object");
    }
}
