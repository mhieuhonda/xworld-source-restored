package com.reown.android.internal.common.explorer;

import com.reown.android.internal.common.KoinApplicationKt;
import com.reown.android.internal.common.di.AndroidCommonDITags;
import com.reown.android.internal.common.explorer.domain.usecase.GetProjectsWithPaginationUseCase;
import com.reown.foundation.util.Logger;
import kotlin.Metadata;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J<\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/reown/android/internal/common/explorer/ExplorerProtocol;", "Lcom/reown/android/internal/common/explorer/ExplorerInterface;", "Lmj/b;", "koinApp", "<init>", "(Lmj/b;)V", "", "page", "entries", "", "isVerified", "isFeatured", "Lkotlin/Result;", "", "Lcom/reown/android/internal/common/explorer/data/model/Project;", "getProjects-yxL6bBk", "(IIZZLkotlin/coroutines/e;)Ljava/lang/Object;", "getProjects", "Lmj/b;", "Lcom/reown/android/internal/common/explorer/domain/usecase/GetProjectsWithPaginationUseCase;", "getProjectsWithPaginationUseCase$delegate", "Lkotlin/i;", "getGetProjectsWithPaginationUseCase", "()Lcom/reown/android/internal/common/explorer/domain/usecase/GetProjectsWithPaginationUseCase;", "getProjectsWithPaginationUseCase", "Lcom/reown/foundation/util/Logger;", "logger$delegate", "getLogger", "()Lcom/reown/foundation/util/Logger;", "logger", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExplorerProtocol.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExplorerProtocol.kt\ncom/reown/android/internal/common/explorer/ExplorerProtocol\n+ 2 Koin.kt\norg/koin/core/Koin\n+ 3 Scope.kt\norg/koin/core/scope/Scope\n*L\n1#1,23:1\n124#2,4:24\n124#2,4:29\n142#3:28\n142#3:33\n*S KotlinDebug\n*F\n+ 1 ExplorerProtocol.kt\ncom/reown/android/internal/common/explorer/ExplorerProtocol\n*L\n16#1:24,4\n17#1:29,4\n16#1:28\n17#1:33\n*E\n"})
public final class ExplorerProtocol implements ExplorerInterface {

    /* JADX INFO: renamed from: getProjectsWithPaginationUseCase$delegate, reason: from kotlin metadata */
    @NotNull
    private final i getProjectsWithPaginationUseCase;

    @NotNull
    private final mj.b koinApp;

    /* JADX INFO: renamed from: logger$delegate, reason: from kotlin metadata */
    @NotNull
    private final i logger;

    /* JADX WARN: Multi-variable type inference failed */
    public ExplorerProtocol() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final GetProjectsWithPaginationUseCase getGetProjectsWithPaginationUseCase() {
        return (GetProjectsWithPaginationUseCase) this.getProjectsWithPaginationUseCase.getValue();
    }

    private final Logger getLogger() {
        return (Logger) this.logger.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetProjectsWithPaginationUseCase getProjectsWithPaginationUseCase_delegate$lambda$0(ExplorerProtocol explorerProtocol) {
        return (GetProjectsWithPaginationUseCase) explorerProtocol.koinApp.getKoin().getScopeRegistry().getRootScope().get(Reflection.getOrCreateKotlinClass(GetProjectsWithPaginationUseCase.class), null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Logger logger_delegate$lambda$1(ExplorerProtocol explorerProtocol) {
        mj.a koin = explorerProtocol.koinApp.getKoin();
        return (Logger) koin.getScopeRegistry().getRootScope().get(Reflection.getOrCreateKotlinClass(Logger.class), vj.b.named(AndroidCommonDITags.LOGGER), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.reown.android.internal.common.explorer.ExplorerInterface
    /* JADX INFO: renamed from: getProjects-yxL6bBk */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo4237getProjectsyxL6bBk(int r8, int r9, boolean r10, boolean r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super kotlin.Result<? extends java.util.List<com.reown.android.internal.common.explorer.data.model.Project>>> r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof com.reown.android.internal.common.explorer.ExplorerProtocol$getProjects$1
            if (r0 == 0) goto L14
            r0 = r12
            com.reown.android.internal.common.explorer.ExplorerProtocol$getProjects$1 r0 = (com.reown.android.internal.common.explorer.ExplorerProtocol$getProjects$1) r0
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
            com.reown.android.internal.common.explorer.ExplorerProtocol$getProjects$1 r0 = new com.reown.android.internal.common.explorer.ExplorerProtocol$getProjects$1
            r0.<init>(r7, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L31
            kotlin.l.throwOnFailure(r12)
            kotlin.Result r12 = (kotlin.Result) r12
            java.lang.Object r8 = r12.getValue()
            return r8
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            kotlin.l.throwOnFailure(r12)
            com.reown.android.internal.common.explorer.domain.usecase.GetProjectsWithPaginationUseCase r1 = r7.getGetProjectsWithPaginationUseCase()
            r6.I$0 = r8
            r6.I$1 = r9
            r6.Z$0 = r10
            r6.Z$1 = r11
            r6.label = r2
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            java.lang.Object r8 = r1.m4239invokeyxL6bBk(r2, r3, r4, r5, r6)
            if (r8 != r0) goto L55
            return r0
        L55:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reown.android.internal.common.explorer.ExplorerProtocol.mo4237getProjectsyxL6bBk(int, int, boolean, boolean, kotlin.coroutines.e):java.lang.Object");
    }

    public ExplorerProtocol(@NotNull mj.b koinApp) {
        Intrinsics.checkNotNullParameter(koinApp, "koinApp");
        this.koinApp = koinApp;
        this.getProjectsWithPaginationUseCase = j.lazy(new Function0() { // from class: com.reown.android.internal.common.explorer.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExplorerProtocol.getProjectsWithPaginationUseCase_delegate$lambda$0(this.f19761a);
            }
        });
        this.logger = j.lazy(new Function0() { // from class: com.reown.android.internal.common.explorer.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExplorerProtocol.logger_delegate$lambda$1(this.f19762a);
            }
        });
    }

    public /* synthetic */ ExplorerProtocol(mj.b bVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? KoinApplicationKt.getWcKoinApp() : bVar);
    }
}
