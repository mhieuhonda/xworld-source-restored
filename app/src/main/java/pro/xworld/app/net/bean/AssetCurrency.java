package pro.xworld.app.net.bean;

import com.appsflyer.AppsFlyerProperties;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lpro/xworld/app/net/bean/AssetCurrency;", "", AppsFlyerProperties.CURRENCY_CODE, "", "amount", "", "currencySymbol", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "getCurrencyCode", "()Ljava/lang/String;", "getAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCurrencySymbol", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)Lpro/xworld/app/net/bean/AssetCurrency;", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AssetCurrency {

    @SerializedName("amount")
    private final Double amount;

    @SerializedName("currency_code")
    private final String currencyCode;

    @SerializedName("currency_symbol")
    private final String currencySymbol;

    public AssetCurrency(String str, Double d10, String str2) {
        this.currencyCode = str;
        this.amount = d10;
        this.currencySymbol = str2;
    }

    public static /* synthetic */ AssetCurrency copy$default(AssetCurrency assetCurrency, String str, Double d10, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = assetCurrency.currencyCode;
        }
        if ((i10 & 2) != 0) {
            d10 = assetCurrency.amount;
        }
        if ((i10 & 4) != 0) {
            str2 = assetCurrency.currencySymbol;
        }
        return assetCurrency.copy(str, d10, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCurrencySymbol() {
        return this.currencySymbol;
    }

    @NotNull
    public final AssetCurrency copy(String currencyCode, Double amount, String currencySymbol) {
        return new AssetCurrency(currencyCode, amount, currencySymbol);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssetCurrency)) {
            return false;
        }
        AssetCurrency assetCurrency = (AssetCurrency) other;
        return Intrinsics.areEqual(this.currencyCode, assetCurrency.currencyCode) && Intrinsics.areEqual((Object) this.amount, (Object) assetCurrency.amount) && Intrinsics.areEqual(this.currencySymbol, assetCurrency.currencySymbol);
    }

    public final Double getAmount() {
        return this.amount;
    }

    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    public final String getCurrencySymbol() {
        return this.currencySymbol;
    }

    public int hashCode() {
        String str = this.currencyCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d10 = this.amount;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str2 = this.currencySymbol;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AssetCurrency(currencyCode=" + this.currencyCode + ", amount=" + this.amount + ", currencySymbol=" + this.currencySymbol + ')';
    }
}
