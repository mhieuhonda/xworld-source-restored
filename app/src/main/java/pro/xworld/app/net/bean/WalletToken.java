package pro.xworld.app.net.bean;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.tapjoy.TJAdUnitConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u00100\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010#J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0010HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010#J\u0098\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u00020\u000e2\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001b\u0010\u0018R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001c\u0010\u0018R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0016R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b(\u0010#¨\u0006;"}, d2 = {"Lpro/xworld/app/net/bean/WalletToken;", "", TokenDetailActivity.TOKEN_SYMBOL, "", "balance", "", "balanceInUsdt", FirebaseAnalytics.Param.PRICE, "changePercent", "tokenInfo", "Lpro/xworld/app/net/bean/WalletTokenInfo;", "tractId", "", "multiChain", "", "multiChainList", "", TJAdUnitConstants.String.VIDEO_INFO, "cantTrade", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lpro/xworld/app/net/bean/WalletTokenInfo;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)V", "getSymbol", "()Ljava/lang/String;", "getBalance", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getBalanceInUsdt", "getPrice", "getChangePercent", "getTokenInfo", "()Lpro/xworld/app/net/bean/WalletTokenInfo;", "getTractId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMultiChain", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMultiChainList", "()Ljava/util/List;", "getInfo", "getCantTrade", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lpro/xworld/app/net/bean/WalletTokenInfo;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)Lpro/xworld/app/net/bean/WalletToken;", "equals", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WalletToken {

    @SerializedName("balance")
    private final Double balance;

    @SerializedName("balance_in_usdt")
    private final Double balanceInUsdt;

    @SerializedName("cant_trade")
    private final Boolean cantTrade;

    @SerializedName("change_percent")
    private final Double changePercent;

    @SerializedName(TJAdUnitConstants.String.VIDEO_INFO)
    private final String info;

    @SerializedName("multi_chain")
    private final Boolean multiChain;

    @SerializedName("multi_chain_list")
    private final List<WalletToken> multiChainList;

    @SerializedName(FirebaseAnalytics.Param.PRICE)
    private final Double price;

    @SerializedName(TokenDetailActivity.TOKEN_SYMBOL)
    private final String symbol;

    @SerializedName("token_info")
    private final WalletTokenInfo tokenInfo;

    @SerializedName("tract_id")
    private final Long tractId;

    public WalletToken(String str, Double d10, Double d11, Double d12, Double d13, WalletTokenInfo walletTokenInfo, Long l10, Boolean bool, List<WalletToken> list, String str2, Boolean bool2) {
        this.symbol = str;
        this.balance = d10;
        this.balanceInUsdt = d11;
        this.price = d12;
        this.changePercent = d13;
        this.tokenInfo = walletTokenInfo;
        this.tractId = l10;
        this.multiChain = bool;
        this.multiChainList = list;
        this.info = str2;
        this.cantTrade = bool2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WalletToken copy$default(WalletToken walletToken, String str, Double d10, Double d11, Double d12, Double d13, WalletTokenInfo walletTokenInfo, Long l10, Boolean bool, List list, String str2, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = walletToken.symbol;
        }
        if ((i10 & 2) != 0) {
            d10 = walletToken.balance;
        }
        if ((i10 & 4) != 0) {
            d11 = walletToken.balanceInUsdt;
        }
        if ((i10 & 8) != 0) {
            d12 = walletToken.price;
        }
        if ((i10 & 16) != 0) {
            d13 = walletToken.changePercent;
        }
        if ((i10 & 32) != 0) {
            walletTokenInfo = walletToken.tokenInfo;
        }
        if ((i10 & 64) != 0) {
            l10 = walletToken.tractId;
        }
        if ((i10 & 128) != 0) {
            bool = walletToken.multiChain;
        }
        if ((i10 & 256) != 0) {
            list = walletToken.multiChainList;
        }
        if ((i10 & 512) != 0) {
            str2 = walletToken.info;
        }
        if ((i10 & 1024) != 0) {
            bool2 = walletToken.cantTrade;
        }
        String str3 = str2;
        Boolean bool3 = bool2;
        Boolean bool4 = bool;
        List list2 = list;
        WalletTokenInfo walletTokenInfo2 = walletTokenInfo;
        Long l11 = l10;
        Double d14 = d13;
        Double d15 = d11;
        return walletToken.copy(str, d10, d15, d12, d14, walletTokenInfo2, l11, bool4, list2, str3, bool3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSymbol() {
        return this.symbol;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getCantTrade() {
        return this.cantTrade;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getBalanceInUsdt() {
        return this.balanceInUsdt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getChangePercent() {
        return this.changePercent;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final WalletTokenInfo getTokenInfo() {
        return this.tokenInfo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getTractId() {
        return this.tractId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getMultiChain() {
        return this.multiChain;
    }

    public final List<WalletToken> component9() {
        return this.multiChainList;
    }

    @NotNull
    public final WalletToken copy(String symbol, Double balance, Double balanceInUsdt, Double price, Double changePercent, WalletTokenInfo tokenInfo, Long tractId, Boolean multiChain, List<WalletToken> multiChainList, String info, Boolean cantTrade) {
        return new WalletToken(symbol, balance, balanceInUsdt, price, changePercent, tokenInfo, tractId, multiChain, multiChainList, info, cantTrade);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletToken)) {
            return false;
        }
        WalletToken walletToken = (WalletToken) other;
        return Intrinsics.areEqual(this.symbol, walletToken.symbol) && Intrinsics.areEqual((Object) this.balance, (Object) walletToken.balance) && Intrinsics.areEqual((Object) this.balanceInUsdt, (Object) walletToken.balanceInUsdt) && Intrinsics.areEqual((Object) this.price, (Object) walletToken.price) && Intrinsics.areEqual((Object) this.changePercent, (Object) walletToken.changePercent) && Intrinsics.areEqual(this.tokenInfo, walletToken.tokenInfo) && Intrinsics.areEqual(this.tractId, walletToken.tractId) && Intrinsics.areEqual(this.multiChain, walletToken.multiChain) && Intrinsics.areEqual(this.multiChainList, walletToken.multiChainList) && Intrinsics.areEqual(this.info, walletToken.info) && Intrinsics.areEqual(this.cantTrade, walletToken.cantTrade);
    }

    public final Double getBalance() {
        return this.balance;
    }

    public final Double getBalanceInUsdt() {
        return this.balanceInUsdt;
    }

    public final Boolean getCantTrade() {
        return this.cantTrade;
    }

    public final Double getChangePercent() {
        return this.changePercent;
    }

    public final String getInfo() {
        return this.info;
    }

    public final Boolean getMultiChain() {
        return this.multiChain;
    }

    public final List<WalletToken> getMultiChainList() {
        return this.multiChainList;
    }

    public final Double getPrice() {
        return this.price;
    }

    public final String getSymbol() {
        return this.symbol;
    }

    public final WalletTokenInfo getTokenInfo() {
        return this.tokenInfo;
    }

    public final Long getTractId() {
        return this.tractId;
    }

    public int hashCode() {
        String str = this.symbol;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d10 = this.balance;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.balanceInUsdt;
        int iHashCode3 = (iHashCode2 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.price;
        int iHashCode4 = (iHashCode3 + (d12 == null ? 0 : d12.hashCode())) * 31;
        Double d13 = this.changePercent;
        int iHashCode5 = (iHashCode4 + (d13 == null ? 0 : d13.hashCode())) * 31;
        WalletTokenInfo walletTokenInfo = this.tokenInfo;
        int iHashCode6 = (iHashCode5 + (walletTokenInfo == null ? 0 : walletTokenInfo.hashCode())) * 31;
        Long l10 = this.tractId;
        int iHashCode7 = (iHashCode6 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Boolean bool = this.multiChain;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<WalletToken> list = this.multiChainList;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.info;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.cantTrade;
        return iHashCode10 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WalletToken(symbol=" + this.symbol + ", balance=" + this.balance + ", balanceInUsdt=" + this.balanceInUsdt + ", price=" + this.price + ", changePercent=" + this.changePercent + ", tokenInfo=" + this.tokenInfo + ", tractId=" + this.tractId + ", multiChain=" + this.multiChain + ", multiChainList=" + this.multiChainList + ", info=" + this.info + ", cantTrade=" + this.cantTrade + ')';
    }

    public /* synthetic */ WalletToken(String str, Double d10, Double d11, Double d12, Double d13, WalletTokenInfo walletTokenInfo, Long l10, Boolean bool, List list, String str2, Boolean bool2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, d10, d11, d12, d13, walletTokenInfo, l10, bool, list, str2, (i10 & 1024) != 0 ? null : bool2);
    }
}
