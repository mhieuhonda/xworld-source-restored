package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lpro/xworld/app/net/bean/TokenInfo;", "", "balance", "", "balance2usdt", "changePercent", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getBalance", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getBalance2usdt", "getChangePercent", "component1", "component2", "component3", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lpro/xworld/app/net/bean/TokenInfo;", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TokenInfo {

    @SerializedName("balance")
    private final Double balance;

    @SerializedName("balace2usdt")
    private final Double balance2usdt;

    @SerializedName("change_percent")
    private final Double changePercent;

    public TokenInfo(Double d10, Double d11, Double d12) {
        this.balance = d10;
        this.balance2usdt = d11;
        this.changePercent = d12;
    }

    public static /* synthetic */ TokenInfo copy$default(TokenInfo tokenInfo, Double d10, Double d11, Double d12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = tokenInfo.balance;
        }
        if ((i10 & 2) != 0) {
            d11 = tokenInfo.balance2usdt;
        }
        if ((i10 & 4) != 0) {
            d12 = tokenInfo.changePercent;
        }
        return tokenInfo.copy(d10, d11, d12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getBalance2usdt() {
        return this.balance2usdt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getChangePercent() {
        return this.changePercent;
    }

    @NotNull
    public final TokenInfo copy(Double balance, Double balance2usdt, Double changePercent) {
        return new TokenInfo(balance, balance2usdt, changePercent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenInfo)) {
            return false;
        }
        TokenInfo tokenInfo = (TokenInfo) other;
        return Intrinsics.areEqual((Object) this.balance, (Object) tokenInfo.balance) && Intrinsics.areEqual((Object) this.balance2usdt, (Object) tokenInfo.balance2usdt) && Intrinsics.areEqual((Object) this.changePercent, (Object) tokenInfo.changePercent);
    }

    public final Double getBalance() {
        return this.balance;
    }

    public final Double getBalance2usdt() {
        return this.balance2usdt;
    }

    public final Double getChangePercent() {
        return this.changePercent;
    }

    public int hashCode() {
        Double d10 = this.balance;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Double d11 = this.balance2usdt;
        int iHashCode2 = (iHashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.changePercent;
        return iHashCode2 + (d12 != null ? d12.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TokenInfo(balance=" + this.balance + ", balance2usdt=" + this.balance2usdt + ", changePercent=" + this.changePercent + ')';
    }
}
