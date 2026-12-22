package com.reown.android.verify.data;

import com.reown.android.push.notifications.PushMessagingService;
import com.reown.android.verify.model.Origin;
import com.reown.android.verify.model.RegisterAttestationBody;
import com.reown.android.verify.model.VerifyServerPublicKey;
import com.reown.android.verify.model.VerifyServerResponse;
import kotlin.Metadata;
import kotlin.coroutines.e;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004H§@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/reown/android/verify/data/VerifyService;", "", "Lcom/reown/android/verify/model/RegisterAttestationBody;", PushMessagingService.KEY_BODY, "Lretrofit2/Response;", "Lcom/reown/android/verify/model/VerifyServerResponse$RegisterAttestation;", "registerAttestation", "(Lcom/reown/android/verify/model/RegisterAttestationBody;Lkotlin/coroutines/e;)Ljava/lang/Object;", "", "attestationId", "Lcom/reown/android/verify/model/Origin;", "resolveAttestation", "(Ljava/lang/String;Lkotlin/coroutines/e;)Ljava/lang/Object;", "Lcom/reown/android/verify/model/VerifyServerPublicKey;", "getPublicKey", "(Lkotlin/coroutines/e;)Ljava/lang/Object;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VerifyService {
    @GET("v2/public-key")
    Object getPublicKey(@NotNull e<? super Response<VerifyServerPublicKey>> eVar);

    @Headers({"Content-Type: application/json"})
    @POST("attestation")
    Object registerAttestation(@Body @NotNull RegisterAttestationBody registerAttestationBody, @NotNull e<? super Response<VerifyServerResponse.RegisterAttestation>> eVar);

    @Headers({"Content-Type: application/json"})
    @GET("attestation/{attestationId}?v2Supported=true")
    Object resolveAttestation(@Path("attestationId") @NotNull String str, @NotNull e<? super Response<Origin>> eVar);
}
