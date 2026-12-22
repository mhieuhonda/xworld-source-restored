package pro.xworld.app.net.report;

import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.normal.BaseResponse;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\"\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\b\u0010\u0007¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lpro/xworld/app/net/report/a;", "", "Lokhttp3/RequestBody;", PushMessagingService.KEY_BODY, "Lpro/xworld/app/net/normal/BaseResponse;", "Lpro/xworld/app/net/report/ReportResult;", "reportInit", "(Lokhttp3/RequestBody;Lkotlin/coroutines/e;)Ljava/lang/Object;", "reportUpdate", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    @POST("/v1/shield/init")
    Object reportInit(@Body RequestBody requestBody, @NotNull kotlin.coroutines.e<? super BaseResponse<ReportResult>> eVar);

    @POST("/v1/shield/update")
    Object reportUpdate(@Body RequestBody requestBody, @NotNull kotlin.coroutines.e<? super BaseResponse<ReportResult>> eVar);
}
