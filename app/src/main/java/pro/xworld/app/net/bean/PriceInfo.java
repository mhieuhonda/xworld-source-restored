package pro.xworld.app.net.bean;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJJ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0010\u0010\fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0011\u0010\fR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0012\u0010\f¨\u0006 "}, d2 = {"Lpro/xworld/app/net/bean/PriceInfo;", "", FirebaseAnalytics.Param.PRICE, "", "mintAccount", "", "cap", "priceUsdt", "priceWorld", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMintAccount", "()Ljava/lang/String;", "getCap", "getPriceUsdt", "getPriceWorld", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lpro/xworld/app/net/bean/PriceInfo;", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PriceInfo {

    @SerializedName("mkt_cap_in_world")
    private final Double cap;

    @SerializedName("mint_account")
    private final String mintAccount;

    @SerializedName(FirebaseAnalytics.Param.PRICE)
    private final Double price;

    @SerializedName("price_in_usdt")
    private final Double priceUsdt;

    @SerializedName("world_price")
    private final Double priceWorld;

    public PriceInfo(Double d10, String str, Double d11, Double d12, Double d13) {
        this.price = d10;
        this.mintAccount = str;
        this.cap = d11;
        this.priceUsdt = d12;
        this.priceWorld = d13;
    }

    public static /* synthetic */ PriceInfo copy$default(PriceInfo priceInfo, Double d10, String str, Double d11, Double d12, Double d13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = priceInfo.price;
        }
        if ((i10 & 2) != 0) {
            str = priceInfo.mintAccount;
        }
        if ((i10 & 4) != 0) {
            d11 = priceInfo.cap;
        }
        if ((i10 & 8) != 0) {
            d12 = priceInfo.priceUsdt;
        }
        if ((i10 & 16) != 0) {
            d13 = priceInfo.priceWorld;
        }
        Double d14 = d13;
        Double d15 = d11;
        return priceInfo.copy(d10, str, d15, d12, d14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMintAccount() {
        return this.mintAccount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getCap() {
        return this.cap;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getPriceUsdt() {
        return this.priceUsdt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getPriceWorld() {
        return this.priceWorld;
    }

    @NotNull
    public final PriceInfo copy(Double price, String mintAccount, Double cap, Double priceUsdt, Double priceWorld) {
        return new PriceInfo(price, mintAccount, cap, priceUsdt, priceWorld);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceInfo)) {
            return false;
        }
        PriceInfo priceInfo = (PriceInfo) other;
        return Intrinsics.areEqual((Object) this.price, (Object) priceInfo.price) && Intrinsics.areEqual(this.mintAccount, priceInfo.mintAccount) && Intrinsics.areEqual((Object) this.cap, (Object) priceInfo.cap) && Intrinsics.areEqual((Object) this.priceUsdt, (Object) priceInfo.priceUsdt) && Intrinsics.areEqual((Object) this.priceWorld, (Object) priceInfo.priceWorld);
    }

    public final Double getCap() {
        return this.cap;
    }

    public final String getMintAccount() {
        return this.mintAccount;
    }

    public final Double getPrice() {
        return this.price;
    }

    public final Double getPriceUsdt() {
        return this.priceUsdt;
    }

    public final Double getPriceWorld() {
        return this.priceWorld;
    }

    public int hashCode() {
        Double d10 = this.price;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        String str = this.mintAccount;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d11 = this.cap;
        int iHashCode3 = (iHashCode2 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.priceUsdt;
        int iHashCode4 = (iHashCode3 + (d12 == null ? 0 : d12.hashCode())) * 31;
        Double d13 = this.priceWorld;
        return iHashCode4 + (d13 != null ? d13.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceInfo(price=" + this.price + ", mintAccount=" + this.mintAccount + ", cap=" + this.cap + ", priceUsdt=" + this.priceUsdt + ", priceWorld=" + this.priceWorld + ')';
    }
}
