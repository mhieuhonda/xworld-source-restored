package com.reown.android.push.network;

import com.reown.android.internal.common.di.CoreNetworkModuleKt;
import com.reown.android.push.network.model.PushBody;
import com.reown.android.push.network.model.PushResponse;
import kotlin.Metadata;
import kotlin.coroutines.e;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J4\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\t\u0010\nJ*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/reown/android/push/network/PushService;", "", "", "projectId", "clientID", "Lcom/reown/android/push/network/model/PushBody;", "echoClientsBody", "Lretrofit2/Response;", "Lcom/reown/android/push/network/model/PushResponse;", "register", "(Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/push/network/model/PushBody;Lkotlin/coroutines/e;)Ljava/lang/Object;", "unregister", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/e;)Ljava/lang/Object;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PushService {
    @POST("{projectId}/clients")
    Object register(@Path("projectId") @NotNull String str, @NotNull @Query("auth") String str2, @Body @NotNull PushBody pushBody, @NotNull e<? super Response<PushResponse>> eVar);

    @DELETE("{projectId}/clients/{clientId}")
    Object unregister(@Path("projectId") @NotNull String str, @Path(CoreNetworkModuleKt.KEY_CLIENT_ID) @NotNull String str2, @NotNull e<? super Response<PushResponse>> eVar);
}
