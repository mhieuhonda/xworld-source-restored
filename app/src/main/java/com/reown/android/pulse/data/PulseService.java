package com.reown.android.pulse.data;

import com.reown.android.pulse.model.Event;
import com.reown.android.push.notifications.PushMessagingService;
import com.sensorsdata.analytics.android.sdk.core.mediator.Modules;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.e;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\tJ0\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\nH§@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/reown/android/pulse/data/PulseService;", "", "", "sdkType", "Lcom/reown/android/pulse/model/Event;", PushMessagingService.KEY_BODY, "Lretrofit2/Response;", "", Modules.Advert.METHOD_SEND_EVENT_SAT, "(Ljava/lang/String;Lcom/reown/android/pulse/model/Event;Lkotlin/coroutines/e;)Ljava/lang/Object;", "", "sendEventBatch", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/e;)Ljava/lang/Object;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PulseService {
    @Headers({"Content-Type: application/json"})
    @POST("/e")
    Object sendEvent(@Header("x-sdk-type") @NotNull String str, @Body @NotNull Event event, @NotNull e<? super Response<Unit>> eVar);

    @Headers({"Content-Type: application/json"})
    @POST("/batch")
    Object sendEventBatch(@Header("x-sdk-type") @NotNull String str, @Body @NotNull List<Event> list, @NotNull e<? super Response<Unit>> eVar);
}
