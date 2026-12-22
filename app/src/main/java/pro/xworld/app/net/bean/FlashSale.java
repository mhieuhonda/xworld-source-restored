package pro.xworld.app.net.bean;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010$\u001a\u0004\u0018\u00010\fHÆ\u0003Jj\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020\fHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0019\u0010\u0010R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u001a\u0010\u0010R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006,"}, d2 = {"Lpro/xworld/app/net/bean/FlashSale;", "", "scaleCount", "", "saleCount", "maxRebatePercent", "maxSaleCount", "estimatedPriceLocal", "", "expiredTs", "startTs", FirebaseAnalytics.Param.DISCOUNT, "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;IILjava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getScaleCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSaleCount", "getMaxRebatePercent", "()I", "getMaxSaleCount", "getEstimatedPriceLocal", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getExpiredTs", "getStartTs", "getDiscount", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;IILjava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lpro/xworld/app/net/bean/FlashSale;", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FlashSale {

    @SerializedName(FirebaseAnalytics.Param.DISCOUNT)
    private final String discount;

    @SerializedName("estimated_price_local")
    private final Double estimatedPriceLocal;

    @SerializedName("expired_ts")
    private final Integer expiredTs;

    @SerializedName("max_rebate_percent")
    private final int maxRebatePercent;

    @SerializedName("max_sale_count")
    private final int maxSaleCount;

    @SerializedName("sale_count")
    private final Integer saleCount;

    @SerializedName("scale_count")
    private final Integer scaleCount;

    @SerializedName("start_ts")
    private final Integer startTs;

    public FlashSale(Integer num, Integer num2, int i10, int i11, Double d10, Integer num3, Integer num4, String str) {
        this.scaleCount = num;
        this.saleCount = num2;
        this.maxRebatePercent = i10;
        this.maxSaleCount = i11;
        this.estimatedPriceLocal = d10;
        this.expiredTs = num3;
        this.startTs = num4;
        this.discount = str;
    }

    public static /* synthetic */ FlashSale copy$default(FlashSale flashSale, Integer num, Integer num2, int i10, int i11, Double d10, Integer num3, Integer num4, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            num = flashSale.scaleCount;
        }
        if ((i12 & 2) != 0) {
            num2 = flashSale.saleCount;
        }
        if ((i12 & 4) != 0) {
            i10 = flashSale.maxRebatePercent;
        }
        if ((i12 & 8) != 0) {
            i11 = flashSale.maxSaleCount;
        }
        if ((i12 & 16) != 0) {
            d10 = flashSale.estimatedPriceLocal;
        }
        if ((i12 & 32) != 0) {
            num3 = flashSale.expiredTs;
        }
        if ((i12 & 64) != 0) {
            num4 = flashSale.startTs;
        }
        if ((i12 & 128) != 0) {
            str = flashSale.discount;
        }
        Integer num5 = num4;
        String str2 = str;
        Double d11 = d10;
        Integer num6 = num3;
        return flashSale.copy(num, num2, i10, i11, d11, num6, num5, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getScaleCount() {
        return this.scaleCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getSaleCount() {
        return this.saleCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMaxRebatePercent() {
        return this.maxRebatePercent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMaxSaleCount() {
        return this.maxSaleCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getEstimatedPriceLocal() {
        return this.estimatedPriceLocal;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getExpiredTs() {
        return this.expiredTs;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getStartTs() {
        return this.startTs;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDiscount() {
        return this.discount;
    }

    @NotNull
    public final FlashSale copy(Integer scaleCount, Integer saleCount, int maxRebatePercent, int maxSaleCount, Double estimatedPriceLocal, Integer expiredTs, Integer startTs, String discount) {
        return new FlashSale(scaleCount, saleCount, maxRebatePercent, maxSaleCount, estimatedPriceLocal, expiredTs, startTs, discount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlashSale)) {
            return false;
        }
        FlashSale flashSale = (FlashSale) other;
        return Intrinsics.areEqual(this.scaleCount, flashSale.scaleCount) && Intrinsics.areEqual(this.saleCount, flashSale.saleCount) && this.maxRebatePercent == flashSale.maxRebatePercent && this.maxSaleCount == flashSale.maxSaleCount && Intrinsics.areEqual((Object) this.estimatedPriceLocal, (Object) flashSale.estimatedPriceLocal) && Intrinsics.areEqual(this.expiredTs, flashSale.expiredTs) && Intrinsics.areEqual(this.startTs, flashSale.startTs) && Intrinsics.areEqual(this.discount, flashSale.discount);
    }

    public final String getDiscount() {
        return this.discount;
    }

    public final Double getEstimatedPriceLocal() {
        return this.estimatedPriceLocal;
    }

    public final Integer getExpiredTs() {
        return this.expiredTs;
    }

    public final int getMaxRebatePercent() {
        return this.maxRebatePercent;
    }

    public final int getMaxSaleCount() {
        return this.maxSaleCount;
    }

    public final Integer getSaleCount() {
        return this.saleCount;
    }

    public final Integer getScaleCount() {
        return this.scaleCount;
    }

    public final Integer getStartTs() {
        return this.startTs;
    }

    public int hashCode() {
        Integer num = this.scaleCount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.saleCount;
        int iHashCode2 = (((((iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31) + this.maxRebatePercent) * 31) + this.maxSaleCount) * 31;
        Double d10 = this.estimatedPriceLocal;
        int iHashCode3 = (iHashCode2 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Integer num3 = this.expiredTs;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.startTs;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str = this.discount;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlashSale(scaleCount=" + this.scaleCount + ", saleCount=" + this.saleCount + ", maxRebatePercent=" + this.maxRebatePercent + ", maxSaleCount=" + this.maxSaleCount + ", estimatedPriceLocal=" + this.estimatedPriceLocal + ", expiredTs=" + this.expiredTs + ", startTs=" + this.startTs + ", discount=" + this.discount + ')';
    }
}
