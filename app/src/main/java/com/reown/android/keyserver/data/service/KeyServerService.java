package com.reown.android.keyserver.data.service;

import com.reown.android.keyserver.model.KeyServerBody;
import com.reown.android.keyserver.model.KeyServerHttpResponse;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import org.apache.http.protocol.e;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.HTTP;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\bH§@¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\b\b\u0001\u0010\u0011\u001a\u00020\fH§@¢\u0006\u0004\b\u0013\u0010\u0010J \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0014H§@¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0018H§@¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/reown/android/keyserver/data/service/KeyServerService;", "", "Lcom/reown/android/keyserver/model/KeyServerBody$RegisterInvite;", PushMessagingService.KEY_BODY, "Lretrofit2/Response;", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$RegisterInvite;", "registerInvite", "(Lcom/reown/android/keyserver/model/KeyServerBody$RegisterInvite;Lkotlin/coroutines/e;)Ljava/lang/Object;", "Lcom/reown/android/keyserver/model/KeyServerBody$UnregisterInvite;", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$UnregisterInvite;", "unregisterInvite", "(Lcom/reown/android/keyserver/model/KeyServerBody$UnregisterInvite;Lkotlin/coroutines/e;)Ljava/lang/Object;", "", "account", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$ResolveInvite;", "resolveInvite", "(Ljava/lang/String;Lkotlin/coroutines/e;)Ljava/lang/Object;", "publicKey", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$ResolveIdentity;", "resolveIdentity", "Lcom/reown/android/keyserver/model/KeyServerBody$RegisterIdentity;", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$RegisterIdentity;", "registerIdentity", "(Lcom/reown/android/keyserver/model/KeyServerBody$RegisterIdentity;Lkotlin/coroutines/e;)Ljava/lang/Object;", "Lcom/reown/android/keyserver/model/KeyServerBody$UnregisterIdentity;", "Lcom/reown/android/keyserver/model/KeyServerHttpResponse$UnregisterIdentity;", "unregisterIdentity", "(Lcom/reown/android/keyserver/model/KeyServerBody$UnregisterIdentity;Lkotlin/coroutines/e;)Ljava/lang/Object;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface KeyServerService {
    @Headers({"Content-Type: application/json"})
    @POST(e.IDENTITY_CODING)
    Object registerIdentity(@Body @NotNull KeyServerBody.RegisterIdentity registerIdentity, @NotNull kotlin.coroutines.e<? super Response<KeyServerHttpResponse.RegisterIdentity>> eVar);

    @Headers({"Content-Type: application/json"})
    @POST("invite")
    Object registerInvite(@Body @NotNull KeyServerBody.RegisterInvite registerInvite, @NotNull kotlin.coroutines.e<? super Response<KeyServerHttpResponse.RegisterInvite>> eVar);

    @GET(e.IDENTITY_CODING)
    Object resolveIdentity(@NotNull @Query("publicKey") String str, @NotNull kotlin.coroutines.e<? super Response<KeyServerHttpResponse.ResolveIdentity>> eVar);

    @GET("invite")
    Object resolveInvite(@NotNull @Query("account") String str, @NotNull kotlin.coroutines.e<? super Response<KeyServerHttpResponse.ResolveInvite>> eVar);

    @Headers({"Content-Type: application/json"})
    @HTTP(hasBody = true, method = "DELETE", path = e.IDENTITY_CODING)
    Object unregisterIdentity(@Body @NotNull KeyServerBody.UnregisterIdentity unregisterIdentity, @NotNull kotlin.coroutines.e<? super Response<KeyServerHttpResponse.UnregisterIdentity>> eVar);

    @DELETE("invite")
    @Headers({"Content-Type: application/json"})
    Object unregisterInvite(@Body @NotNull KeyServerBody.UnregisterInvite unregisterInvite, @NotNull kotlin.coroutines.e<? super Response<KeyServerHttpResponse.UnregisterInvite>> eVar);
}
