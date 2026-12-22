package pro.xworld.app.net.bean;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\\\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lpro/xworld/app/net/bean/MarketInfo;", "", "percent", "", FirebaseAnalytics.Param.PRICE, "", TokenDetailActivity.TOKEN_SYMBOL, TokenDetailActivity.TOKEN_LOGO, "pricestr", "kline", "", "Lpro/xworld/app/net/bean/KLine;", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getPercent", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPrice", "()Ljava/lang/String;", "getSymbol", "getLogo", "getPricestr", "getKline", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lpro/xworld/app/net/bean/MarketInfo;", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MarketInfo {

    @SerializedName("kline")
    private final List<KLine> kline;

    @SerializedName(TokenDetailActivity.TOKEN_LOGO)
    private final String logo;

    @SerializedName("change_percent")
    private final Double percent;

    @SerializedName(FirebaseAnalytics.Param.PRICE)
    private final String price;

    @SerializedName("pricestr")
    private final String pricestr;

    @SerializedName(TokenDetailActivity.TOKEN_SYMBOL)
    private final String symbol;

    public MarketInfo(Double d10, String str, String str2, String str3, String str4, List<KLine> list) {
        this.percent = d10;
        this.price = str;
        this.symbol = str2;
        this.logo = str3;
        this.pricestr = str4;
        this.kline = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MarketInfo copy$default(MarketInfo marketInfo, Double d10, String str, String str2, String str3, String str4, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = marketInfo.percent;
        }
        if ((i10 & 2) != 0) {
            str = marketInfo.price;
        }
        if ((i10 & 4) != 0) {
            str2 = marketInfo.symbol;
        }
        if ((i10 & 8) != 0) {
            str3 = marketInfo.logo;
        }
        if ((i10 & 16) != 0) {
            str4 = marketInfo.pricestr;
        }
        if ((i10 & 32) != 0) {
            list = marketInfo.kline;
        }
        String str5 = str4;
        List list2 = list;
        return marketInfo.copy(d10, str, str2, str3, str5, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getPercent() {
        return this.percent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrice() {
        return this.price;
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
    public final String getPricestr() {
        return this.pricestr;
    }

    public final List<KLine> component6() {
        return this.kline;
    }

    @NotNull
    public final MarketInfo copy(Double percent, String price, String symbol, String logo, String pricestr, List<KLine> kline) {
        return new MarketInfo(percent, price, symbol, logo, pricestr, kline);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketInfo)) {
            return false;
        }
        MarketInfo marketInfo = (MarketInfo) other;
        return Intrinsics.areEqual((Object) this.percent, (Object) marketInfo.percent) && Intrinsics.areEqual(this.price, marketInfo.price) && Intrinsics.areEqual(this.symbol, marketInfo.symbol) && Intrinsics.areEqual(this.logo, marketInfo.logo) && Intrinsics.areEqual(this.pricestr, marketInfo.pricestr) && Intrinsics.areEqual(this.kline, marketInfo.kline);
    }

    public final List<KLine> getKline() {
        return this.kline;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final Double getPercent() {
        return this.percent;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getPricestr() {
        return this.pricestr;
    }

    public final String getSymbol() {
        return this.symbol;
    }

    public int hashCode() {
        Double d10 = this.percent;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        String str = this.price;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.symbol;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.logo;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pricestr;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<KLine> list = this.kline;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MarketInfo(percent=" + this.percent + ", price=" + this.price + ", symbol=" + this.symbol + ", logo=" + this.logo + ", pricestr=" + this.pricestr + ", kline=" + this.kline + ')';
    }
}
