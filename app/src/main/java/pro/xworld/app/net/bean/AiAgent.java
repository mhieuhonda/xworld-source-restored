package pro.xworld.app.net.bean;

import androidx.camera.video.b;
import androidx.compose.animation.f;
import com.facebook.internal.ServerProtocol;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;
import pro.xworld.app.utils.m2;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bL\b\u0086\b\u0018\u00002\u00020\u0001Bý\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u0014\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b!\u0010\"J\u0006\u0010H\u001a\u00020\u0005J\u0006\u0010I\u001a\u00020\u0005J\b\u0010J\u001a\u00020\u0005H\u0002J\u0010\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\u0010\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010T\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000eHÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u00102J\u000b\u0010V\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0013\u0010W\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0014HÆ\u0003J\u0010\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\u0010\u0010Y\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u00108J\u0010\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\u0013\u0010[\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u0014HÆ\u0003J\u0010\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\t\u0010]\u001a\u00020\u0018HÆ\u0003J\t\u0010^\u001a\u00020\u0018HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0005HÆ\u0003J¨\u0002\u0010a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0012\b\u0002\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u00182\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010bJ\u0013\u0010c\u001a\u00020\u00182\b\u0010d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010e\u001a\u00020\u0003HÖ\u0001J\t\u0010f\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010%\u001a\u0004\b*\u0010$R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010%\u001a\u0004\b+\u0010$R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010'R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010'R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010'R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00103\u001a\u0004\b1\u00102R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R \u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00100R\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010%\u001a\u0004\b7\u0010$R\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00109\u001a\u0004\b\u0017\u00108R\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010%\u001a\u0004\b:\u0010$R \u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u00100R\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010%\u001a\u0004\b<\u0010$R\u001a\u0010\u001d\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010\u001e\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010>\"\u0004\bB\u0010@R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010'\"\u0004\bD\u0010ER\u001c\u0010 \u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010'\"\u0004\bG\u0010E¨\u0006g"}, d2 = {"Lpro/xworld/app/net/bean/AiAgent;", "", "aiAgentId", "", "name", "", TokenDetailActivity.TOKEN_SYMBOL, TokenDetailActivity.TOKEN_LOGO, "status", ServerProtocol.DIALOG_PARAM_STATE, "description", "backgroundImg", "font", "tags", "", "lastPrice", "", "priceInfo", "Lpro/xworld/app/net/bean/PriceInfo;", "latestPowers", "", "Lpro/xworld/app/net/bean/LatestPower;", "holders", "isInternal", "", "bondingCurveType", "latestTrades", "Lpro/xworld/app/net/bean/LatestTrade;", "miningToTrade", "up", "up5", "sPrice", "sPercent", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Double;Lpro/xworld/app/net/bean/PriceInfo;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;ZZLjava/lang/String;Ljava/lang/String;)V", "getAiAgentId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getName", "()Ljava/lang/String;", "getSymbol", "getLogo", "getStatus", "getState", "getDescription", "getBackgroundImg", "getFont", "getTags", "()Ljava/util/List;", "getLastPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPriceInfo", "()Lpro/xworld/app/net/bean/PriceInfo;", "getLatestPowers", "getHolders", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBondingCurveType", "getLatestTrades", "getMiningToTrade", "getUp", "()Z", "setUp", "(Z)V", "getUp5", "setUp5", "getSPrice", "setSPrice", "(Ljava/lang/String;)V", "getSPercent", "setSPercent", "getCurrentPrice", "getCurrentPercent", "getCurrentPercentInternal", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Double;Lpro/xworld/app/net/bean/PriceInfo;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;ZZLjava/lang/String;Ljava/lang/String;)Lpro/xworld/app/net/bean/AiAgent;", "equals", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AiAgent {

    @SerializedName("aiagent_id")
    private final Integer aiAgentId;

    @SerializedName("background_img")
    private final String backgroundImg;

    @SerializedName("bonding_curve_type")
    private final Integer bondingCurveType;

    @SerializedName("description")
    private final String description;

    @SerializedName("font")
    private final String font;

    @SerializedName("holders")
    private final Integer holders;

    @SerializedName("is_internal")
    private final Boolean isInternal;

    @SerializedName("last_price")
    private final Double lastPrice;

    @SerializedName("latest_power_list")
    private final List<LatestPower> latestPowers;

    @SerializedName("latest_trade_list")
    private final List<LatestTrade> latestTrades;

    @SerializedName(TokenDetailActivity.TOKEN_LOGO)
    private final String logo;

    @SerializedName("mining_to_trade")
    private final Integer miningToTrade;

    @SerializedName("name")
    private final String name;

    @SerializedName("current_price_info")
    private final PriceInfo priceInfo;
    private transient String sPercent;
    private transient String sPrice;

    @SerializedName(ServerProtocol.DIALOG_PARAM_STATE)
    private final Integer state;

    @SerializedName("status")
    private final Integer status;

    @SerializedName(TokenDetailActivity.TOKEN_SYMBOL)
    private final String symbol;

    @SerializedName("tags")
    private final List<String> tags;
    private transient boolean up;
    private transient boolean up5;

    public AiAgent(Integer num, String str, String str2, String str3, Integer num2, Integer num3, String str4, String str5, String str6, List<String> list, Double d10, PriceInfo priceInfo, List<LatestPower> list2, Integer num4, Boolean bool, Integer num5, List<LatestTrade> list3, Integer num6, boolean z10, boolean z11, String str7, String str8) {
        this.aiAgentId = num;
        this.name = str;
        this.symbol = str2;
        this.logo = str3;
        this.status = num2;
        this.state = num3;
        this.description = str4;
        this.backgroundImg = str5;
        this.font = str6;
        this.tags = list;
        this.lastPrice = d10;
        this.priceInfo = priceInfo;
        this.latestPowers = list2;
        this.holders = num4;
        this.isInternal = bool;
        this.bondingCurveType = num5;
        this.latestTrades = list3;
        this.miningToTrade = num6;
        this.up = z10;
        this.up5 = z11;
        this.sPrice = str7;
        this.sPercent = str8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AiAgent copy$default(AiAgent aiAgent, Integer num, String str, String str2, String str3, Integer num2, Integer num3, String str4, String str5, String str6, List list, Double d10, PriceInfo priceInfo, List list2, Integer num4, Boolean bool, Integer num5, List list3, Integer num6, boolean z10, boolean z11, String str7, String str8, int i10, Object obj) {
        String str9;
        String str10;
        Integer num7 = (i10 & 1) != 0 ? aiAgent.aiAgentId : num;
        String str11 = (i10 & 2) != 0 ? aiAgent.name : str;
        String str12 = (i10 & 4) != 0 ? aiAgent.symbol : str2;
        String str13 = (i10 & 8) != 0 ? aiAgent.logo : str3;
        Integer num8 = (i10 & 16) != 0 ? aiAgent.status : num2;
        Integer num9 = (i10 & 32) != 0 ? aiAgent.state : num3;
        String str14 = (i10 & 64) != 0 ? aiAgent.description : str4;
        String str15 = (i10 & 128) != 0 ? aiAgent.backgroundImg : str5;
        String str16 = (i10 & 256) != 0 ? aiAgent.font : str6;
        List list4 = (i10 & 512) != 0 ? aiAgent.tags : list;
        Double d11 = (i10 & 1024) != 0 ? aiAgent.lastPrice : d10;
        PriceInfo priceInfo2 = (i10 & 2048) != 0 ? aiAgent.priceInfo : priceInfo;
        List list5 = (i10 & 4096) != 0 ? aiAgent.latestPowers : list2;
        Integer num10 = (i10 & 8192) != 0 ? aiAgent.holders : num4;
        Integer num11 = num7;
        Boolean bool2 = (i10 & 16384) != 0 ? aiAgent.isInternal : bool;
        Integer num12 = (i10 & 32768) != 0 ? aiAgent.bondingCurveType : num5;
        List list6 = (i10 & 65536) != 0 ? aiAgent.latestTrades : list3;
        Integer num13 = (i10 & 131072) != 0 ? aiAgent.miningToTrade : num6;
        boolean z12 = (i10 & 262144) != 0 ? aiAgent.up : z10;
        boolean z13 = (i10 & 524288) != 0 ? aiAgent.up5 : z11;
        String str17 = (i10 & 1048576) != 0 ? aiAgent.sPrice : str7;
        if ((i10 & 2097152) != 0) {
            str10 = str17;
            str9 = aiAgent.sPercent;
        } else {
            str9 = str8;
            str10 = str17;
        }
        return aiAgent.copy(num11, str11, str12, str13, num8, num9, str14, str15, str16, list4, d11, priceInfo2, list5, num10, bool2, num12, list6, num13, z12, z13, str10, str9);
    }

    private final String getCurrentPercentInternal() {
        double d10;
        String str;
        Double price;
        Double d11 = this.lastPrice;
        double dDoubleValue = b.AUDIO_AMPLITUDE_NONE;
        double dDoubleValue2 = d11 != null ? d11.doubleValue() : 0.0d;
        if (dDoubleValue2 == b.AUDIO_AMPLITUDE_NONE) {
            this.up = true;
            return "100+%";
        }
        PriceInfo priceInfo = this.priceInfo;
        if (priceInfo != null && (price = priceInfo.getPrice()) != null) {
            dDoubleValue = price.doubleValue();
        }
        boolean z10 = dDoubleValue >= dDoubleValue2;
        this.up = z10;
        if (z10) {
            d10 = dDoubleValue - dDoubleValue2;
            str = "";
        } else {
            d10 = dDoubleValue2 - dDoubleValue;
            str = "-";
        }
        double d12 = (d10 * ((double) 100)) / dDoubleValue2;
        if (z10) {
            this.up5 = d12 >= 5.0d;
        }
        if (d12 < 0.001d) {
            this.up = true;
            return "0%";
        }
        return str + m2.humanWalletNum(d12, 2) + '%';
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getAiAgentId() {
        return this.aiAgentId;
    }

    public final List<String> component10() {
        return this.tags;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getLastPrice() {
        return this.lastPrice;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final PriceInfo getPriceInfo() {
        return this.priceInfo;
    }

    public final List<LatestPower> component13() {
        return this.latestPowers;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getHolders() {
        return this.holders;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getIsInternal() {
        return this.isInternal;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getBondingCurveType() {
        return this.bondingCurveType;
    }

    public final List<LatestTrade> component17() {
        return this.latestTrades;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getMiningToTrade() {
        return this.miningToTrade;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getUp() {
        return this.up;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getUp5() {
        return this.up5;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getSPrice() {
        return this.sPrice;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getSPercent() {
        return this.sPercent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSymbol() {
        return this.symbol;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBackgroundImg() {
        return this.backgroundImg;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFont() {
        return this.font;
    }

    @NotNull
    public final AiAgent copy(Integer aiAgentId, String name, String symbol, String logo, Integer status, Integer state, String description, String backgroundImg, String font, List<String> tags, Double lastPrice, PriceInfo priceInfo, List<LatestPower> latestPowers, Integer holders, Boolean isInternal, Integer bondingCurveType, List<LatestTrade> latestTrades, Integer miningToTrade, boolean up, boolean up5, String sPrice, String sPercent) {
        return new AiAgent(aiAgentId, name, symbol, logo, status, state, description, backgroundImg, font, tags, lastPrice, priceInfo, latestPowers, holders, isInternal, bondingCurveType, latestTrades, miningToTrade, up, up5, sPrice, sPercent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiAgent)) {
            return false;
        }
        AiAgent aiAgent = (AiAgent) other;
        return Intrinsics.areEqual(this.aiAgentId, aiAgent.aiAgentId) && Intrinsics.areEqual(this.name, aiAgent.name) && Intrinsics.areEqual(this.symbol, aiAgent.symbol) && Intrinsics.areEqual(this.logo, aiAgent.logo) && Intrinsics.areEqual(this.status, aiAgent.status) && Intrinsics.areEqual(this.state, aiAgent.state) && Intrinsics.areEqual(this.description, aiAgent.description) && Intrinsics.areEqual(this.backgroundImg, aiAgent.backgroundImg) && Intrinsics.areEqual(this.font, aiAgent.font) && Intrinsics.areEqual(this.tags, aiAgent.tags) && Intrinsics.areEqual((Object) this.lastPrice, (Object) aiAgent.lastPrice) && Intrinsics.areEqual(this.priceInfo, aiAgent.priceInfo) && Intrinsics.areEqual(this.latestPowers, aiAgent.latestPowers) && Intrinsics.areEqual(this.holders, aiAgent.holders) && Intrinsics.areEqual(this.isInternal, aiAgent.isInternal) && Intrinsics.areEqual(this.bondingCurveType, aiAgent.bondingCurveType) && Intrinsics.areEqual(this.latestTrades, aiAgent.latestTrades) && Intrinsics.areEqual(this.miningToTrade, aiAgent.miningToTrade) && this.up == aiAgent.up && this.up5 == aiAgent.up5 && Intrinsics.areEqual(this.sPrice, aiAgent.sPrice) && Intrinsics.areEqual(this.sPercent, aiAgent.sPercent);
    }

    public final Integer getAiAgentId() {
        return this.aiAgentId;
    }

    public final String getBackgroundImg() {
        return this.backgroundImg;
    }

    public final Integer getBondingCurveType() {
        return this.bondingCurveType;
    }

    @NotNull
    public final String getCurrentPercent() {
        String str = this.sPercent;
        if (str == null || str.length() == 0) {
            this.sPercent = getCurrentPercentInternal();
        }
        String str2 = this.sPercent;
        return str2 == null ? "" : str2;
    }

    @NotNull
    public final String getCurrentPrice() {
        Double priceUsdt;
        String str = this.sPrice;
        if (str == null || str.length() == 0) {
            PriceInfo priceInfo = this.priceInfo;
            this.sPrice = '$' + m2.simNumanWalletNum((priceInfo == null || (priceUsdt = priceInfo.getPriceUsdt()) == null) ? b.AUDIO_AMPLITUDE_NONE : priceUsdt.doubleValue());
        }
        String str2 = this.sPrice;
        return str2 == null ? "" : str2;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getFont() {
        return this.font;
    }

    public final Integer getHolders() {
        return this.holders;
    }

    public final Double getLastPrice() {
        return this.lastPrice;
    }

    public final List<LatestPower> getLatestPowers() {
        return this.latestPowers;
    }

    public final List<LatestTrade> getLatestTrades() {
        return this.latestTrades;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final Integer getMiningToTrade() {
        return this.miningToTrade;
    }

    public final String getName() {
        return this.name;
    }

    public final PriceInfo getPriceInfo() {
        return this.priceInfo;
    }

    public final String getSPercent() {
        return this.sPercent;
    }

    public final String getSPrice() {
        return this.sPrice;
    }

    public final Integer getState() {
        return this.state;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getSymbol() {
        return this.symbol;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final boolean getUp() {
        return this.up;
    }

    public final boolean getUp5() {
        return this.up5;
    }

    public int hashCode() {
        Integer num = this.aiAgentId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.symbol;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.logo;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.status;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.state;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.description;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.backgroundImg;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.font;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<String> list = this.tags;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        Double d10 = this.lastPrice;
        int iHashCode11 = (iHashCode10 + (d10 == null ? 0 : d10.hashCode())) * 31;
        PriceInfo priceInfo = this.priceInfo;
        int iHashCode12 = (iHashCode11 + (priceInfo == null ? 0 : priceInfo.hashCode())) * 31;
        List<LatestPower> list2 = this.latestPowers;
        int iHashCode13 = (iHashCode12 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num4 = this.holders;
        int iHashCode14 = (iHashCode13 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Boolean bool = this.isInternal;
        int iHashCode15 = (iHashCode14 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num5 = this.bondingCurveType;
        int iHashCode16 = (iHashCode15 + (num5 == null ? 0 : num5.hashCode())) * 31;
        List<LatestTrade> list3 = this.latestTrades;
        int iHashCode17 = (iHashCode16 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num6 = this.miningToTrade;
        int iHashCode18 = (((((iHashCode17 + (num6 == null ? 0 : num6.hashCode())) * 31) + f.a(this.up)) * 31) + f.a(this.up5)) * 31;
        String str7 = this.sPrice;
        int iHashCode19 = (iHashCode18 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.sPercent;
        return iHashCode19 + (str8 != null ? str8.hashCode() : 0);
    }

    public final Boolean isInternal() {
        return this.isInternal;
    }

    public final void setSPercent(String str) {
        this.sPercent = str;
    }

    public final void setSPrice(String str) {
        this.sPrice = str;
    }

    public final void setUp(boolean z10) {
        this.up = z10;
    }

    public final void setUp5(boolean z10) {
        this.up5 = z10;
    }

    @NotNull
    public String toString() {
        return "AiAgent(aiAgentId=" + this.aiAgentId + ", name=" + this.name + ", symbol=" + this.symbol + ", logo=" + this.logo + ", status=" + this.status + ", state=" + this.state + ", description=" + this.description + ", backgroundImg=" + this.backgroundImg + ", font=" + this.font + ", tags=" + this.tags + ", lastPrice=" + this.lastPrice + ", priceInfo=" + this.priceInfo + ", latestPowers=" + this.latestPowers + ", holders=" + this.holders + ", isInternal=" + this.isInternal + ", bondingCurveType=" + this.bondingCurveType + ", latestTrades=" + this.latestTrades + ", miningToTrade=" + this.miningToTrade + ", up=" + this.up + ", up5=" + this.up5 + ", sPrice=" + this.sPrice + ", sPercent=" + this.sPercent + ')';
    }

    public /* synthetic */ AiAgent(Integer num, String str, String str2, String str3, Integer num2, Integer num3, String str4, String str5, String str6, List list, Double d10, PriceInfo priceInfo, List list2, Integer num4, Boolean bool, Integer num5, List list3, Integer num6, boolean z10, boolean z11, String str7, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, str, str2, str3, num2, num3, str4, str5, str6, list, d10, priceInfo, list2, num4, bool, num5, list3, num6, (i10 & 262144) != 0 ? true : z10, (i10 & 524288) != 0 ? true : z11, (i10 & 1048576) != 0 ? null : str7, (i10 & 2097152) != 0 ? null : str8);
    }
}
