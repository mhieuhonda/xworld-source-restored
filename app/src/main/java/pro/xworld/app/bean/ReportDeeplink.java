package pro.xworld.app.bean;

import androidx.core.app.v;
import com.appsflyer.deeplink.DeepLink;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes7.dex */
public class ReportDeeplink {

    @SerializedName("appsflyer_type")
    public String appsflyerType = "";

    @SerializedName("data")
    public JsonElement data;

    @SerializedName("deep_link")
    public String deepLink;

    @SerializedName(v.CATEGORY_MESSAGE)
    public String msg;

    @SerializedName(TokenDetailActivity.TOKEN_NETWORK)
    public int network;

    @SerializedName("source")
    public final Source source;

    @SerializedName("success")
    public boolean success;

    @SerializedName("udl_data")
    public DeepLink udlData;

    @SerializedName("used_ms")
    public long usedMs;

    public enum Source {
        APPS_FLYER(4);

        public final int paramValue;

        Source(int i10) {
            this.paramValue = i10;
        }
    }

    public ReportDeeplink(Source source) {
        this.source = source;
    }
}
