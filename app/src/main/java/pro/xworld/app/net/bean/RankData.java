package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import com.vk.silentauth.SilentAuthInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0013\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tHÆ\u0003JF\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\b\u0002\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R \u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lpro/xworld/app/net/bean/RankData;", "", "rank", "", "totalRewardUsdt", "", SilentAuthInfo.KEY_USER, "Lpro/xworld/app/net/bean/RankUser;", "products", "", "Lpro/xworld/app/net/bean/RankProduct;", "<init>", "(Ljava/lang/Integer;Ljava/lang/Double;Lpro/xworld/app/net/bean/RankUser;Ljava/util/List;)V", "getRank", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotalRewardUsdt", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getUser", "()Lpro/xworld/app/net/bean/RankUser;", "getProducts", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Double;Lpro/xworld/app/net/bean/RankUser;Ljava/util/List;)Lpro/xworld/app/net/bean/RankData;", "equals", "", "other", "hashCode", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RankData {

    @SerializedName("products")
    private final List<RankProduct> products;

    @SerializedName("rank")
    private final Integer rank;

    @SerializedName("total_reward_usdt")
    private final Double totalRewardUsdt;

    @SerializedName(SilentAuthInfo.KEY_USER)
    private final RankUser user;

    public RankData(Integer num, Double d10, RankUser rankUser, List<RankProduct> list) {
        this.rank = num;
        this.totalRewardUsdt = d10;
        this.user = rankUser;
        this.products = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RankData copy$default(RankData rankData, Integer num, Double d10, RankUser rankUser, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = rankData.rank;
        }
        if ((i10 & 2) != 0) {
            d10 = rankData.totalRewardUsdt;
        }
        if ((i10 & 4) != 0) {
            rankUser = rankData.user;
        }
        if ((i10 & 8) != 0) {
            list = rankData.products;
        }
        return rankData.copy(num, d10, rankUser, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getRank() {
        return this.rank;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getTotalRewardUsdt() {
        return this.totalRewardUsdt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RankUser getUser() {
        return this.user;
    }

    public final List<RankProduct> component4() {
        return this.products;
    }

    @NotNull
    public final RankData copy(Integer rank, Double totalRewardUsdt, RankUser user, List<RankProduct> products) {
        return new RankData(rank, totalRewardUsdt, user, products);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RankData)) {
            return false;
        }
        RankData rankData = (RankData) other;
        return Intrinsics.areEqual(this.rank, rankData.rank) && Intrinsics.areEqual((Object) this.totalRewardUsdt, (Object) rankData.totalRewardUsdt) && Intrinsics.areEqual(this.user, rankData.user) && Intrinsics.areEqual(this.products, rankData.products);
    }

    public final List<RankProduct> getProducts() {
        return this.products;
    }

    public final Integer getRank() {
        return this.rank;
    }

    public final Double getTotalRewardUsdt() {
        return this.totalRewardUsdt;
    }

    public final RankUser getUser() {
        return this.user;
    }

    public int hashCode() {
        Integer num = this.rank;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Double d10 = this.totalRewardUsdt;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        RankUser rankUser = this.user;
        int iHashCode3 = (iHashCode2 + (rankUser == null ? 0 : rankUser.hashCode())) * 31;
        List<RankProduct> list = this.products;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RankData(rank=" + this.rank + ", totalRewardUsdt=" + this.totalRewardUsdt + ", user=" + this.user + ", products=" + this.products + ')';
    }
}
