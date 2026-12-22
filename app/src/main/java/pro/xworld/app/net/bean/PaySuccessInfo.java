package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJJ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\u000eR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0012\u0010\u000e¨\u0006 "}, d2 = {"Lpro/xworld/app/net/bean/PaySuccessInfo;", "", "icon", "", "count", "", "name", "build2usdt", "rewardUsdt", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V", "getIcon", "()Ljava/lang/String;", "getCount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getName", "getBuild2usdt", "getRewardUsdt", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)Lpro/xworld/app/net/bean/PaySuccessInfo;", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PaySuccessInfo {

    @SerializedName("build2usdt")
    private final Double build2usdt;

    @SerializedName("reward_count")
    private final Double count;

    @SerializedName("reward_img")
    private final String icon;

    @SerializedName("reward_name")
    private final String name;

    @SerializedName("reward_usdt")
    private final Double rewardUsdt;

    public PaySuccessInfo(String str, Double d10, String str2, Double d11, Double d12) {
        this.icon = str;
        this.count = d10;
        this.name = str2;
        this.build2usdt = d11;
        this.rewardUsdt = d12;
    }

    public static /* synthetic */ PaySuccessInfo copy$default(PaySuccessInfo paySuccessInfo, String str, Double d10, String str2, Double d11, Double d12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = paySuccessInfo.icon;
        }
        if ((i10 & 2) != 0) {
            d10 = paySuccessInfo.count;
        }
        if ((i10 & 4) != 0) {
            str2 = paySuccessInfo.name;
        }
        if ((i10 & 8) != 0) {
            d11 = paySuccessInfo.build2usdt;
        }
        if ((i10 & 16) != 0) {
            d12 = paySuccessInfo.rewardUsdt;
        }
        Double d13 = d12;
        String str3 = str2;
        return paySuccessInfo.copy(str, d10, str3, d11, d13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getBuild2usdt() {
        return this.build2usdt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getRewardUsdt() {
        return this.rewardUsdt;
    }

    @NotNull
    public final PaySuccessInfo copy(String icon, Double count, String name, Double build2usdt, Double rewardUsdt) {
        return new PaySuccessInfo(icon, count, name, build2usdt, rewardUsdt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaySuccessInfo)) {
            return false;
        }
        PaySuccessInfo paySuccessInfo = (PaySuccessInfo) other;
        return Intrinsics.areEqual(this.icon, paySuccessInfo.icon) && Intrinsics.areEqual((Object) this.count, (Object) paySuccessInfo.count) && Intrinsics.areEqual(this.name, paySuccessInfo.name) && Intrinsics.areEqual((Object) this.build2usdt, (Object) paySuccessInfo.build2usdt) && Intrinsics.areEqual((Object) this.rewardUsdt, (Object) paySuccessInfo.rewardUsdt);
    }

    public final Double getBuild2usdt() {
        return this.build2usdt;
    }

    public final Double getCount() {
        return this.count;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final Double getRewardUsdt() {
        return this.rewardUsdt;
    }

    public int hashCode() {
        String str = this.icon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d10 = this.count;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d11 = this.build2usdt;
        int iHashCode4 = (iHashCode3 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.rewardUsdt;
        return iHashCode4 + (d12 != null ? d12.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaySuccessInfo(icon=" + this.icon + ", count=" + this.count + ", name=" + this.name + ", build2usdt=" + this.build2usdt + ", rewardUsdt=" + this.rewardUsdt + ')';
    }
}
