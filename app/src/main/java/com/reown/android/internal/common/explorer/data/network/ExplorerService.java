package com.reown.android.internal.common.explorer.data.network;

import com.reown.android.internal.common.explorer.data.network.model.DappListingsDTO;
import com.reown.android.internal.common.explorer.data.network.model.NotifyConfigDTO;
import com.reown.android.internal.common.explorer.data.network.model.ProjectListingDTO;
import com.reown.android.internal.common.explorer.data.network.model.WalletListingDTO;
import kotlin.Metadata;
import kotlin.coroutines.e;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007JH\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u000bH§@¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0011\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0013\u0010\u0014JX\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0016\u001a\u00020\u00022\b\b\u0001\u0010\u0017\u001a\u00020\u00022\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/reown/android/internal/common/explorer/data/network/ExplorerService;", "", "", "projectId", "Lretrofit2/Response;", "Lcom/reown/android/internal/common/explorer/data/network/model/DappListingsDTO;", "getAllDapps", "(Ljava/lang/String;Lkotlin/coroutines/e;)Ljava/lang/Object;", "", "entries", "page", "", "isVerified", "isFeatured", "Lcom/reown/android/internal/common/explorer/data/network/model/ProjectListingDTO;", "getProjects", "(Ljava/lang/String;IIZZLkotlin/coroutines/e;)Ljava/lang/Object;", "appDomain", "Lcom/reown/android/internal/common/explorer/data/network/model/NotifyConfigDTO;", "getNotifyConfig", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/e;)Ljava/lang/Object;", "chains", "sdkType", "sdkVersion", "excludedIds", "recommendedIds", "Lcom/reown/android/internal/common/explorer/data/network/model/WalletListingDTO;", "getAndroidWallets", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/e;)Ljava/lang/Object;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ExplorerService {
    @GET("v3/dapps")
    Object getAllDapps(@NotNull @Query("projectId") String str, @NotNull e<? super Response<DappListingsDTO>> eVar);

    @GET("w3m/v1/getAndroidListings")
    Object getAndroidWallets(@NotNull @Query("projectId") String str, @Query("chains") String str2, @NotNull @Query("sdkType") String str3, @NotNull @Query("sdkVersion") String str4, @Query("excludedIds") String str5, @Query("recommendedIds") String str6, @NotNull e<? super Response<WalletListingDTO>> eVar);

    @GET("w3i/v1/notify-config")
    Object getNotifyConfig(@NotNull @Query("projectId") String str, @NotNull @Query("appDomain") String str2, @NotNull e<? super Response<NotifyConfigDTO>> eVar);

    @GET("w3i/v1/projects")
    Object getProjects(@NotNull @Query("projectId") String str, @Query("entries") int i10, @Query("page") int i11, @Query("isVerified") boolean z10, @Query("isFeatured") boolean z11, @NotNull e<? super Response<ProjectListingDTO>> eVar);
}
