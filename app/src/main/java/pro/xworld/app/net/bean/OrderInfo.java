package pro.xworld.app.net.bean;

import androidx.compose.animation.core.q;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J`\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018¨\u0006*"}, d2 = {"Lpro/xworld/app/net/bean/OrderInfo;", "", "balance", "", "mchName", "", "orderId", "ksdtAmount", "amount", "unit", "rebate", "rebateUsdt", "<init>", "(DLjava/lang/String;Ljava/lang/String;DDLjava/lang/String;DLjava/lang/Double;)V", "getBalance", "()D", "getMchName", "()Ljava/lang/String;", "getOrderId", "getKsdtAmount", "getAmount", "getUnit", "getRebate", "getRebateUsdt", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(DLjava/lang/String;Ljava/lang/String;DDLjava/lang/String;DLjava/lang/Double;)Lpro/xworld/app/net/bean/OrderInfo;", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderInfo {

    @SerializedName("amount")
    private final double amount;

    @SerializedName("ctoken_kusdt")
    private final double balance;

    @SerializedName("kusdt_amount")
    private final double ksdtAmount;

    @SerializedName("mch_name")
    @NotNull
    private final String mchName;

    @SerializedName("order_id")
    @NotNull
    private final String orderId;

    @SerializedName("rebate")
    private final double rebate;

    @SerializedName("rebate_usdt")
    private final Double rebateUsdt;

    @SerializedName("unit")
    @NotNull
    private final String unit;

    public OrderInfo(double d10, @NotNull String mchName, @NotNull String orderId, double d11, double d12, @NotNull String unit, double d13, Double d14) {
        Intrinsics.checkNotNullParameter(mchName, "mchName");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.balance = d10;
        this.mchName = mchName;
        this.orderId = orderId;
        this.ksdtAmount = d11;
        this.amount = d12;
        this.unit = unit;
        this.rebate = d13;
        this.rebateUsdt = d14;
    }

    public static /* synthetic */ OrderInfo copy$default(OrderInfo orderInfo, double d10, String str, String str2, double d11, double d12, String str3, double d13, Double d14, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = orderInfo.balance;
        }
        return orderInfo.copy(d10, (i10 & 2) != 0 ? orderInfo.mchName : str, (i10 & 4) != 0 ? orderInfo.orderId : str2, (i10 & 8) != 0 ? orderInfo.ksdtAmount : d11, (i10 & 16) != 0 ? orderInfo.amount : d12, (i10 & 32) != 0 ? orderInfo.unit : str3, (i10 & 64) != 0 ? orderInfo.rebate : d13, (i10 & 128) != 0 ? orderInfo.rebateUsdt : d14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getBalance() {
        return this.balance;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMchName() {
        return this.mchName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getKsdtAmount() {
        return this.ksdtAmount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUnit() {
        return this.unit;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getRebate() {
        return this.rebate;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getRebateUsdt() {
        return this.rebateUsdt;
    }

    @NotNull
    public final OrderInfo copy(double balance, @NotNull String mchName, @NotNull String orderId, double ksdtAmount, double amount, @NotNull String unit, double rebate, Double rebateUsdt) {
        Intrinsics.checkNotNullParameter(mchName, "mchName");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(unit, "unit");
        return new OrderInfo(balance, mchName, orderId, ksdtAmount, amount, unit, rebate, rebateUsdt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderInfo)) {
            return false;
        }
        OrderInfo orderInfo = (OrderInfo) other;
        return Double.compare(this.balance, orderInfo.balance) == 0 && Intrinsics.areEqual(this.mchName, orderInfo.mchName) && Intrinsics.areEqual(this.orderId, orderInfo.orderId) && Double.compare(this.ksdtAmount, orderInfo.ksdtAmount) == 0 && Double.compare(this.amount, orderInfo.amount) == 0 && Intrinsics.areEqual(this.unit, orderInfo.unit) && Double.compare(this.rebate, orderInfo.rebate) == 0 && Intrinsics.areEqual((Object) this.rebateUsdt, (Object) orderInfo.rebateUsdt);
    }

    public final double getAmount() {
        return this.amount;
    }

    public final double getBalance() {
        return this.balance;
    }

    public final double getKsdtAmount() {
        return this.ksdtAmount;
    }

    @NotNull
    public final String getMchName() {
        return this.mchName;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    public final double getRebate() {
        return this.rebate;
    }

    public final Double getRebateUsdt() {
        return this.rebateUsdt;
    }

    @NotNull
    public final String getUnit() {
        return this.unit;
    }

    public int hashCode() {
        int iA = ((((((((((((q.a(this.balance) * 31) + this.mchName.hashCode()) * 31) + this.orderId.hashCode()) * 31) + q.a(this.ksdtAmount)) * 31) + q.a(this.amount)) * 31) + this.unit.hashCode()) * 31) + q.a(this.rebate)) * 31;
        Double d10 = this.rebateUsdt;
        return iA + (d10 == null ? 0 : d10.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrderInfo(balance=" + this.balance + ", mchName=" + this.mchName + ", orderId=" + this.orderId + ", ksdtAmount=" + this.ksdtAmount + ", amount=" + this.amount + ", unit=" + this.unit + ", rebate=" + this.rebate + ", rebateUsdt=" + this.rebateUsdt + ')';
    }
}
