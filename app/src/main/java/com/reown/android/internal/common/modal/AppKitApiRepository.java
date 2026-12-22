package com.reown.android.internal.common.modal;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.reown.android.internal.common.modal.data.model.Wallet;
import com.reown.android.internal.common.modal.data.model.WalletAppData;
import com.reown.android.internal.common.modal.data.network.AppKitService;
import com.reown.android.internal.common.modal.data.network.model.WalletDTO;
import com.reown.android.internal.common.modal.data.network.model.WalletDataDTO;
import com.reown.android.utils.PackageManagerExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.g0;
import kotlin.coroutines.e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\n*\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n*\b\u0012\u0004\u0012\u00020\u000f0\nH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ$\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\n0\u00132\u0006\u0010\u0012\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u00132\b\b\u0002\u0010\u0012\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0018\u0010\u0015JV\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00132\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nH\u0086@¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%¨\u0006&"}, d2 = {"Lcom/reown/android/internal/common/modal/AppKitApiRepository;", "", "Landroid/content/Context;", "context", "", "web3ModalApiUrl", "Lcom/reown/android/internal/common/modal/data/network/AppKitService;", "appKitService", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/reown/android/internal/common/modal/data/network/AppKitService;)V", "", "Lcom/reown/android/internal/common/modal/data/network/model/WalletDTO;", "Lcom/reown/android/internal/common/modal/data/model/Wallet;", "toWallets", "(Ljava/util/List;)Ljava/util/List;", "Lcom/reown/android/internal/common/modal/data/network/model/WalletDataDTO;", "Lcom/reown/android/internal/common/modal/data/model/WalletAppData;", "toWalletsAppData", "sdkType", "Lkotlin/Result;", "getAndroidWalletsData-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/e;)Ljava/lang/Object;", "getAndroidWalletsData", "", "getAnalyticsConfig-gIAlu-s", "getAnalyticsConfig", "", "page", FirebaseAnalytics.Event.SEARCH, "excludeIds", "includeWallets", "Lcom/reown/android/internal/common/modal/data/model/WalletListing;", "getWallets-hUnOzRk", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/e;)Ljava/lang/Object;", "getWallets", "Landroid/content/Context;", "Ljava/lang/String;", "Lcom/reown/android/internal/common/modal/data/network/AppKitService;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppKitApiRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppKitApiRepository.kt\ncom/reown/android/internal/common/modal/AppKitApiRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,77:1\n774#2:78\n865#2,2:79\n1563#2:81\n1634#2,3:82\n1563#2:85\n1634#2,3:86\n*S KotlinDebug\n*F\n+ 1 AppKitApiRepository.kt\ncom/reown/android/internal/common/modal/AppKitApiRepository\n*L\n21#1:78\n21#1:79,2\n53#1:81\n53#1:82,3\n69#1:85\n69#1:86,3\n*E\n"})
public final class AppKitApiRepository {

    @NotNull
    private final AppKitService appKitService;

    @NotNull
    private final Context context;

    @NotNull
    private final String web3ModalApiUrl;

    public AppKitApiRepository(@NotNull Context context, @NotNull String web3ModalApiUrl, @NotNull AppKitService appKitService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(web3ModalApiUrl, "web3ModalApiUrl");
        Intrinsics.checkNotNullParameter(appKitService, "appKitService");
        this.context = context;
        this.web3ModalApiUrl = web3ModalApiUrl;
        this.appKitService = appKitService;
    }

    /* JADX INFO: renamed from: getAnalyticsConfig-gIAlu-s$default, reason: not valid java name */
    public static /* synthetic */ Object m4246getAnalyticsConfiggIAlus$default(AppKitApiRepository appKitApiRepository, String str, e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "w3m";
        }
        return appKitApiRepository.m4248getAnalyticsConfiggIAlus(str, eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getWallets-hUnOzRk$default, reason: not valid java name */
    public static /* synthetic */ Object m4247getWalletshUnOzRk$default(AppKitApiRepository appKitApiRepository, String str, int i10, String str2, List list, List list2, e eVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        if ((i11 & 8) != 0) {
            list = null;
        }
        if ((i11 & 16) != 0) {
            list2 = null;
        }
        return appKitApiRepository.m4250getWalletshUnOzRk(str, i10, str2, list, list2, eVar);
    }

    private final List<Wallet> toWallets(List<WalletDTO> list) {
        List<WalletDTO> list2 = list;
        ArrayList arrayList = new ArrayList(g0.collectionSizeOrDefault(list2, 10));
        for (WalletDTO walletDTO : list2) {
            Wallet wallet = new Wallet(walletDTO.getId(), walletDTO.getName(), walletDTO.getHomePage(), this.web3ModalApiUrl + "getWalletImage/" + walletDTO.getImageId(), walletDTO.getOrder(), walletDTO.getMobileLink(), walletDTO.getPlayStore(), walletDTO.getWebappLink(), walletDTO.getLinkMode(), false, 512, null);
            PackageManager packageManager = this.context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            wallet.setWalletInstalled(PackageManagerExtensionsKt.isWalletInstalled(packageManager, wallet.getAppPackage()));
            arrayList.add(wallet);
        }
        return arrayList;
    }

    private final List<WalletAppData> toWalletsAppData(List<WalletDataDTO> list) {
        List<WalletDataDTO> list2 = list;
        ArrayList arrayList = new ArrayList(g0.collectionSizeOrDefault(list2, 10));
        for (WalletDataDTO walletDataDTO : list2) {
            String id2 = walletDataDTO.getId();
            String appId = walletDataDTO.getAppId();
            PackageManager packageManager = this.context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            arrayList.add(new WalletAppData(id2, appId, PackageManagerExtensionsKt.isWalletInstalled(packageManager, walletDataDTO.getAppId())));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: getAnalyticsConfig-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m4248getAnalyticsConfiggIAlus(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super kotlin.Result<java.lang.Boolean>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.reown.android.internal.common.modal.AppKitApiRepository$getAnalyticsConfig$1
            if (r0 == 0) goto L13
            r0 = r6
            com.reown.android.internal.common.modal.AppKitApiRepository$getAnalyticsConfig$1 r0 = (com.reown.android.internal.common.modal.AppKitApiRepository$getAnalyticsConfig$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.reown.android.internal.common.modal.AppKitApiRepository$getAnalyticsConfig$1 r0 = new com.reown.android.internal.common.modal.AppKitApiRepository$getAnalyticsConfig$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r5 = r0.L$1
            com.reown.android.internal.common.modal.AppKitApiRepository r5 = (com.reown.android.internal.common.modal.AppKitApiRepository) r5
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
            com.reown.android.internal.common.modal.data.network.AppKitService r6 = r4.appKitService     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = pb.h.nullOutSpilledVariable(r5)     // Catch: java.lang.Throwable -> L31
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = pb.h.nullOutSpilledVariable(r4)     // Catch: java.lang.Throwable -> L31
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L31
            r2 = 0
            r0.I$0 = r2     // Catch: java.lang.Throwable -> L31
            r0.label = r3     // Catch: java.lang.Throwable -> L31
            java.lang.Object r6 = r6.getAnalyticsConfig(r5, r0)     // Catch: java.lang.Throwable -> L31
            if (r6 != r1) goto L5a
            return r1
        L5a:
            retrofit2.Response r6 = (retrofit2.Response) r6     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = kotlin.Result.m4919constructorimpl(r6)     // Catch: java.lang.Throwable -> L31
            goto L6b
        L61:
            kotlin.Result$a r6 = kotlin.Result.INSTANCE
            java.lang.Object r5 = kotlin.l.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m4919constructorimpl(r5)
        L6b:
            boolean r6 = kotlin.Result.m4926isSuccessimpl(r5)
            if (r6 == 0) goto L90
            retrofit2.Response r5 = (retrofit2.Response) r5     // Catch: java.lang.Throwable -> L89
            java.lang.Object r5 = r5.body()     // Catch: java.lang.Throwable -> L89
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Throwable -> L89
            com.reown.android.internal.common.modal.data.network.model.EnableAnalyticsDTO r5 = (com.reown.android.internal.common.modal.data.network.model.EnableAnalyticsDTO) r5     // Catch: java.lang.Throwable -> L89
            boolean r5 = r5.isAnalyticsEnabled()     // Catch: java.lang.Throwable -> L89
            java.lang.Boolean r5 = pb.a.boxBoolean(r5)     // Catch: java.lang.Throwable -> L89
            java.lang.Object r5 = kotlin.Result.m4919constructorimpl(r5)     // Catch: java.lang.Throwable -> L89
            goto L94
        L89:
            r5 = move-exception
            kotlin.Result$a r6 = kotlin.Result.INSTANCE
            java.lang.Object r5 = kotlin.l.createFailure(r5)
        L90:
            java.lang.Object r5 = kotlin.Result.m4919constructorimpl(r5)
        L94:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reown.android.internal.common.modal.AppKitApiRepository.m4248getAnalyticsConfiggIAlus(java.lang.String, kotlin.coroutines.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: getAndroidWalletsData-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m4249getAndroidWalletsDatagIAlus(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super kotlin.Result<? extends java.util.List<com.reown.android.internal.common.modal.data.model.WalletAppData>>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.reown.android.internal.common.modal.AppKitApiRepository$getAndroidWalletsData$1
            if (r0 == 0) goto L13
            r0 = r6
            com.reown.android.internal.common.modal.AppKitApiRepository$getAndroidWalletsData$1 r0 = (com.reown.android.internal.common.modal.AppKitApiRepository$getAndroidWalletsData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.reown.android.internal.common.modal.AppKitApiRepository$getAndroidWalletsData$1 r0 = new com.reown.android.internal.common.modal.AppKitApiRepository$getAndroidWalletsData$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r5 = r0.L$1
            com.reown.android.internal.common.modal.AppKitApiRepository r5 = (com.reown.android.internal.common.modal.AppKitApiRepository) r5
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
            com.reown.android.internal.common.modal.data.network.AppKitService r6 = r4.appKitService     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = pb.h.nullOutSpilledVariable(r5)     // Catch: java.lang.Throwable -> L31
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = pb.h.nullOutSpilledVariable(r4)     // Catch: java.lang.Throwable -> L31
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L31
            r2 = 0
            r0.I$0 = r2     // Catch: java.lang.Throwable -> L31
            r0.label = r3     // Catch: java.lang.Throwable -> L31
            java.lang.Object r6 = r6.getAndroidData(r5, r0)     // Catch: java.lang.Throwable -> L31
            if (r6 != r1) goto L5a
            return r1
        L5a:
            retrofit2.Response r6 = (retrofit2.Response) r6     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = kotlin.Result.m4919constructorimpl(r6)     // Catch: java.lang.Throwable -> L31
            goto L6b
        L61:
            kotlin.Result$a r6 = kotlin.Result.INSTANCE
            java.lang.Object r5 = kotlin.l.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m4919constructorimpl(r5)
        L6b:
            boolean r6 = kotlin.Result.m4926isSuccessimpl(r5)
            if (r6 == 0) goto Lb3
            retrofit2.Response r5 = (retrofit2.Response) r5     // Catch: java.lang.Throwable -> La6
            java.lang.Object r5 = r5.body()     // Catch: java.lang.Throwable -> La6
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Throwable -> La6
            com.reown.android.internal.common.modal.data.network.model.GetAndroidDataDTO r5 = (com.reown.android.internal.common.modal.data.network.model.GetAndroidDataDTO) r5     // Catch: java.lang.Throwable -> La6
            java.util.List r5 = r5.getData()     // Catch: java.lang.Throwable -> La6
            java.util.List r5 = r4.toWalletsAppData(r5)     // Catch: java.lang.Throwable -> La6
            java.lang.Iterable r5 = (java.lang.Iterable) r5     // Catch: java.lang.Throwable -> La6
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> La6
            r6.<init>()     // Catch: java.lang.Throwable -> La6
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> La6
        L8f:
            boolean r0 = r5.hasNext()     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto La8
            java.lang.Object r0 = r5.next()     // Catch: java.lang.Throwable -> La6
            r1 = r0
            com.reown.android.internal.common.modal.data.model.WalletAppData r1 = (com.reown.android.internal.common.modal.data.model.WalletAppData) r1     // Catch: java.lang.Throwable -> La6
            boolean r1 = r1.isInstalled()     // Catch: java.lang.Throwable -> La6
            if (r1 == 0) goto L8f
            r6.add(r0)     // Catch: java.lang.Throwable -> La6
            goto L8f
        La6:
            r5 = move-exception
            goto Lad
        La8:
            java.lang.Object r5 = kotlin.Result.m4919constructorimpl(r6)     // Catch: java.lang.Throwable -> La6
            goto Lb7
        Lad:
            kotlin.Result$a r6 = kotlin.Result.INSTANCE
            java.lang.Object r5 = kotlin.l.createFailure(r5)
        Lb3:
            java.lang.Object r5 = kotlin.Result.m4919constructorimpl(r5)
        Lb7:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reown.android.internal.common.modal.AppKitApiRepository.m4249getAndroidWalletsDatagIAlus(java.lang.String, kotlin.coroutines.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX INFO: renamed from: getWallets-hUnOzRk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m4250getWalletshUnOzRk(@org.jetbrains.annotations.NotNull java.lang.String r22, int r23, java.lang.String r24, java.util.List<java.lang.String> r25, java.util.List<java.lang.String> r26, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super kotlin.Result<com.reown.android.internal.common.modal.data.model.WalletListing>> r27) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reown.android.internal.common.modal.AppKitApiRepository.m4250getWalletshUnOzRk(java.lang.String, int, java.lang.String, java.util.List, java.util.List, kotlin.coroutines.e):java.lang.Object");
    }
}
