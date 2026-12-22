package com.reown.android.internal.common.modal.domain.usecase;

import android.content.Context;
import android.content.pm.PackageManager;
import com.reown.android.internal.common.modal.data.model.Wallet;
import com.reown.android.utils.PackageManagerExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.c1;
import kotlin.coroutines.e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096B¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/reown/android/internal/common/modal/domain/usecase/GetSampleWalletsUseCase;", "Lcom/reown/android/internal/common/modal/domain/usecase/GetSampleWalletsUseCaseInterface;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "Lcom/reown/android/internal/common/modal/data/model/Wallet;", "invoke", "(Lkotlin/coroutines/e;)Ljava/lang/Object;", "Landroid/content/Context;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetSamplesWalletsUseCaseInterface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetSamplesWalletsUseCaseInterface.kt\ncom/reown/android/internal/common/modal/domain/usecase/GetSampleWalletsUseCase\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n216#2,2:124\n126#2:126\n153#2,3:127\n774#3:130\n865#3,2:131\n*S KotlinDebug\n*F\n+ 1 GetSamplesWalletsUseCaseInterface.kt\ncom/reown/android/internal/common/modal/domain/usecase/GetSampleWalletsUseCase\n*L\n24#1:124,2\n29#1:126\n29#1:127,3\n29#1:130\n29#1:131,2\n*E\n"})
public final class GetSampleWalletsUseCase implements GetSampleWalletsUseCaseInterface {

    @NotNull
    private final Context context;

    public GetSampleWalletsUseCase(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.reown.android.internal.common.modal.domain.usecase.GetSampleWalletsUseCaseInterface
    public Object invoke(@NotNull e<? super List<Wallet>> eVar) {
        Map mapMapOf = c1.mapOf(m.to("com.reown.sample.wallet.debug", GetSamplesWalletsUseCaseInterfaceKt.SampleWalletDebug), m.to("com.reown.sample.wallet.internal", GetSamplesWalletsUseCaseInterfaceKt.SampleWalletInternal), m.to("com.reown.sample.wallet", GetSamplesWalletsUseCaseInterfaceKt.SampleWalletRelease), m.to("com.walletconnect.web3wallet.rnsample.internal", GetSamplesWalletsUseCaseInterfaceKt.RNSampleWalletInternal), m.to("com.walletconnect.web3wallet.rnsample", GetSamplesWalletsUseCaseInterfaceKt.RNSampleWallet), m.to("com.walletconnect.flutterwallet", GetSamplesWalletsUseCaseInterfaceKt.FLSampleWallet), m.to("com.walletconnect.flutterwallet.internal", GetSamplesWalletsUseCaseInterfaceKt.FLSampleWalletInternal));
        for (Map.Entry entry : mapMapOf.entrySet()) {
            String str = (String) entry.getKey();
            Wallet wallet = (Wallet) entry.getValue();
            PackageManager packageManager = this.context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            wallet.setWalletInstalled(PackageManagerExtensionsKt.isWalletInstalled(packageManager, str));
        }
        ArrayList arrayList = new ArrayList(mapMapOf.size());
        Iterator it = mapMapOf.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((Wallet) ((Map.Entry) it.next()).getValue());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Wallet) obj).getIsWalletInstalled()) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
