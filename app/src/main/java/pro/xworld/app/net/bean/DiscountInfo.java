package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001f"}, d2 = {"Lpro/xworld/app/net/bean/DiscountInfo;", "", "discountCost", "", "originCost", "timeout", "", "remainSecs", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Long;)V", "getDiscountCost", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getOriginCost", "getTimeout", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRemainSecs", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Long;)Lpro/xworld/app/net/bean/DiscountInfo;", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DiscountInfo {

    @SerializedName("discount_cost")
    private final Double discountCost;

    @SerializedName("origin_cost")
    private final Double originCost;

    @SerializedName("remain_secs")
    private final Long remainSecs;

    @SerializedName("timeout")
    private final Long timeout;

    public DiscountInfo(Double d10, Double d11, Long l10, Long l11) {
        this.discountCost = d10;
        this.originCost = d11;
        this.timeout = l10;
        this.remainSecs = l11;
    }

    public static /* synthetic */ DiscountInfo copy$default(DiscountInfo discountInfo, Double d10, Double d11, Long l10, Long l11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = discountInfo.discountCost;
        }
        if ((i10 & 2) != 0) {
            d11 = discountInfo.originCost;
        }
        if ((i10 & 4) != 0) {
            l10 = discountInfo.timeout;
        }
        if ((i10 & 8) != 0) {
            l11 = discountInfo.remainSecs;
        }
        return discountInfo.copy(d10, d11, l10, l11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getDiscountCost() {
        return this.discountCost;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getOriginCost() {
        return this.originCost;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getTimeout() {
        return this.timeout;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getRemainSecs() {
        return this.remainSecs;
    }

    @NotNull
    public final DiscountInfo copy(Double discountCost, Double originCost, Long timeout, Long remainSecs) {
        return new DiscountInfo(discountCost, originCost, timeout, remainSecs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscountInfo)) {
            return false;
        }
        DiscountInfo discountInfo = (DiscountInfo) other;
        return Intrinsics.areEqual((Object) this.discountCost, (Object) discountInfo.discountCost) && Intrinsics.areEqual((Object) this.originCost, (Object) discountInfo.originCost) && Intrinsics.areEqual(this.timeout, discountInfo.timeout) && Intrinsics.areEqual(this.remainSecs, discountInfo.remainSecs);
    }

    public final Double getDiscountCost() {
        return this.discountCost;
    }

    public final Double getOriginCost() {
        return this.originCost;
    }

    public final Long getRemainSecs() {
        return this.remainSecs;
    }

    public final Long getTimeout() {
        return this.timeout;
    }

    public int hashCode() {
        Double d10 = this.discountCost;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Double d11 = this.originCost;
        int iHashCode2 = (iHashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        Long l10 = this.timeout;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.remainSecs;
        return iHashCode3 + (l11 != null ? l11.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DiscountInfo(discountCost=" + this.discountCost + ", originCost=" + this.originCost + ", timeout=" + this.timeout + ", remainSecs=" + this.remainSecs + ')';
    }
}
