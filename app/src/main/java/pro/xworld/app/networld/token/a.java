package pro.xworld.app.networld.token;

import com.reown.android.push.notifications.PushMessagingService;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.e;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.bean.TotalAsset;
import pro.xworld.app.net.bean.TransferHistory;
import pro.xworld.app.net.normal.BaseResponse;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\"\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00042\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\n\u0010\u0007J\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u000b\u0010\u0007¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lpro/xworld/app/networld/token/a;", "", "Lokhttp3/RequestBody;", PushMessagingService.KEY_BODY, "Lpro/xworld/app/net/normal/BaseResponse;", "Lpro/xworld/app/net/bean/TotalAsset;", "getTokenDetail", "(Lokhttp3/RequestBody;Lkotlin/coroutines/e;)Ljava/lang/Object;", "", "Lpro/xworld/app/net/bean/TransferHistory;", "getTokenHistory", "getTotalAsset", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    @POST("/api/wallet/token_detail")
    Object getTokenDetail(@Body RequestBody requestBody, @NotNull e<? super BaseResponse<TotalAsset>> eVar);

    @POST("/api/wallet/token_transfer_history")
    Object getTokenHistory(@Body RequestBody requestBody, @NotNull e<? super BaseResponse<List<TransferHistory>>> eVar);

    @POST("/api/wallet/total_asset_in_usdt")
    Object getTotalAsset(@Body RequestBody requestBody, @NotNull e<? super BaseResponse<TotalAsset>> eVar);
}
