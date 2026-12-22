package com.reown.android.internal.common.modal.data.network;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.reown.android.internal.common.modal.data.network.model.EnableAnalyticsDTO;
import com.reown.android.internal.common.modal.data.network.model.GetAndroidDataDTO;
import com.reown.android.internal.common.modal.data.network.model.GetWalletsDTO;
import kotlin.Metadata;
import kotlin.coroutines.e;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001Jb\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\t\u001a\u00020\u00042\b\b\u0003\u0010\n\u001a\u00020\u0002H§@¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0013\u0010\u0011¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/reown/android/internal/common/modal/data/network/AppKitService;", "", "", "sdkType", "", "page", FirebaseAnalytics.Event.SEARCH, "exclude", "include", "entries", "platform", "Lretrofit2/Response;", "Lcom/reown/android/internal/common/modal/data/network/model/GetWalletsDTO;", "getWallets", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/e;)Ljava/lang/Object;", "Lcom/reown/android/internal/common/modal/data/network/model/GetAndroidDataDTO;", "getAndroidData", "(Ljava/lang/String;Lkotlin/coroutines/e;)Ljava/lang/Object;", "Lcom/reown/android/internal/common/modal/data/network/model/EnableAnalyticsDTO;", "getAnalyticsConfig", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AppKitService {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @GET("getAnalyticsConfig")
    Object getAnalyticsConfig(@Header("x-sdk-type") @NotNull String str, @NotNull e<? super Response<EnableAnalyticsDTO>> eVar);

    @GET("getAndroidData")
    Object getAndroidData(@Header("x-sdk-type") @NotNull String str, @NotNull e<? super Response<GetAndroidDataDTO>> eVar);

    @GET("getWallets")
    Object getWallets(@Header("x-sdk-type") @NotNull String str, @Query("page") int i10, @Query(FirebaseAnalytics.Event.SEARCH) String str2, @Query("exclude") String str3, @Query("include") String str4, @Query("entries") int i11, @NotNull @Query("platform") String str5, @NotNull e<? super Response<GetWalletsDTO>> eVar);
}
