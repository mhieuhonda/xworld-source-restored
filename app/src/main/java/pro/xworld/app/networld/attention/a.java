package pro.xworld.app.networld.attention;

import com.reown.android.push.notifications.PushMessagingService;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.e;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.bean.AttentionInfo;
import pro.xworld.app.net.normal.BaseResponse;
import pro.xworld.app.net.normal.EmptyResult;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J(\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\t\u0010\bJ\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u000b\u0010\bJ\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\f\u0010\b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lpro/xworld/app/networld/attention/a;", "", "Lokhttp3/RequestBody;", PushMessagingService.KEY_BODY, "Lpro/xworld/app/net/normal/BaseResponse;", "", "Lpro/xworld/app/net/bean/AttentionInfo;", "getFansList", "(Lokhttp3/RequestBody;Lkotlin/coroutines/e;)Ljava/lang/Object;", "getFollowsList", "Lpro/xworld/app/net/normal/EmptyResult;", "followPoster", "cancelFollowPoster", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    @POST("/api/interaction/cancel_follow")
    Object cancelFollowPoster(@Body RequestBody requestBody, @NotNull e<? super BaseResponse<EmptyResult>> eVar);

    @POST("/api/interaction/follow")
    Object followPoster(@Body RequestBody requestBody, @NotNull e<? super BaseResponse<EmptyResult>> eVar);

    @POST("/api/interaction/followed_list")
    Object getFansList(@Body RequestBody requestBody, @NotNull e<? super BaseResponse<List<AttentionInfo>>> eVar);

    @POST("/api/interaction/following_list")
    Object getFollowsList(@Body RequestBody requestBody, @NotNull e<? super BaseResponse<List<AttentionInfo>>> eVar);
}
