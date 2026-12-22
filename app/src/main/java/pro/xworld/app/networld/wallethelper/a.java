package pro.xworld.app.networld.wallethelper;

import com.reown.android.push.notifications.PushMessagingService;
import java.util.List;
import kotlin.Metadata;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.bean.GoogleDriveInfo;
import pro.xworld.app.net.bean.WalletAddress;
import pro.xworld.app.net.normal.BaseResponse;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\n\u0010\b¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lpro/xworld/app/networld/wallethelper/a;", "", "Lokhttp3/RequestBody;", PushMessagingService.KEY_BODY, "Lpro/xworld/app/net/normal/BaseResponse;", "", "Lpro/xworld/app/net/bean/WalletAddress;", "fetchWalletAddress", "(Lokhttp3/RequestBody;Lkotlin/coroutines/e;)Ljava/lang/Object;", "Lpro/xworld/app/net/bean/GoogleDriveInfo;", "fetchWalletDriveInfo", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    @POST("api/wallet/get_all_wallet_addr")
    Object fetchWalletAddress(@Body RequestBody requestBody, @NotNull kotlin.coroutines.e<? super BaseResponse<List<WalletAddress>>> eVar);

    @POST("api/wallet/get_goole_drive_info")
    Object fetchWalletDriveInfo(@Body RequestBody requestBody, @NotNull kotlin.coroutines.e<? super BaseResponse<GoogleDriveInfo>> eVar);
}
