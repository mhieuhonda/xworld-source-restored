package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003JJ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006 "}, d2 = {"Lpro/xworld/app/net/bean/TotalAsset;", "", "totalInUsdt", "", "hostingFunds", "tokenList", "", "Lpro/xworld/app/net/bean/WalletToken;", "currencyList", "Lpro/xworld/app/net/bean/AssetCurrency;", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;Ljava/util/List;)V", "getTotalInUsdt", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getHostingFunds", "getTokenList", "()Ljava/util/List;", "getCurrencyList", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;Ljava/util/List;)Lpro/xworld/app/net/bean/TotalAsset;", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TotalAsset {

    @SerializedName("currency_list")
    private final List<AssetCurrency> currencyList;

    @SerializedName("hosting_funds")
    private final Double hostingFunds;

    @SerializedName("token_list")
    private final List<WalletToken> tokenList;

    @SerializedName("total_in_usdt")
    private final Double totalInUsdt;

    public TotalAsset(Double d10, Double d11, List<WalletToken> list, List<AssetCurrency> list2) {
        this.totalInUsdt = d10;
        this.hostingFunds = d11;
        this.tokenList = list;
        this.currencyList = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TotalAsset copy$default(TotalAsset totalAsset, Double d10, Double d11, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = totalAsset.totalInUsdt;
        }
        if ((i10 & 2) != 0) {
            d11 = totalAsset.hostingFunds;
        }
        if ((i10 & 4) != 0) {
            list = totalAsset.tokenList;
        }
        if ((i10 & 8) != 0) {
            list2 = totalAsset.currencyList;
        }
        return totalAsset.copy(d10, d11, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getTotalInUsdt() {
        return this.totalInUsdt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getHostingFunds() {
        return this.hostingFunds;
    }

    public final List<WalletToken> component3() {
        return this.tokenList;
    }

    public final List<AssetCurrency> component4() {
        return this.currencyList;
    }

    @NotNull
    public final TotalAsset copy(Double totalInUsdt, Double hostingFunds, List<WalletToken> tokenList, List<AssetCurrency> currencyList) {
        return new TotalAsset(totalInUsdt, hostingFunds, tokenList, currencyList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TotalAsset)) {
            return false;
        }
        TotalAsset totalAsset = (TotalAsset) other;
        return Intrinsics.areEqual((Object) this.totalInUsdt, (Object) totalAsset.totalInUsdt) && Intrinsics.areEqual((Object) this.hostingFunds, (Object) totalAsset.hostingFunds) && Intrinsics.areEqual(this.tokenList, totalAsset.tokenList) && Intrinsics.areEqual(this.currencyList, totalAsset.currencyList);
    }

    public final List<AssetCurrency> getCurrencyList() {
        return this.currencyList;
    }

    public final Double getHostingFunds() {
        return this.hostingFunds;
    }

    public final List<WalletToken> getTokenList() {
        return this.tokenList;
    }

    public final Double getTotalInUsdt() {
        return this.totalInUsdt;
    }

    public int hashCode() {
        Double d10 = this.totalInUsdt;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Double d11 = this.hostingFunds;
        int iHashCode2 = (iHashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        List<WalletToken> list = this.tokenList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<AssetCurrency> list2 = this.currencyList;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TotalAsset(totalInUsdt=" + this.totalInUsdt + ", hostingFunds=" + this.hostingFunds + ", tokenList=" + this.tokenList + ", currencyList=" + this.currencyList + ')';
    }
}
