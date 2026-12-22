package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R \u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lpro/xworld/app/net/bean/Rank;", "", "rankList", "", "Lpro/xworld/app/net/bean/RankData;", "myself", "<init>", "(Ljava/util/List;Lpro/xworld/app/net/bean/RankData;)V", "getRankList", "()Ljava/util/List;", "getMyself", "()Lpro/xworld/app/net/bean/RankData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Rank {

    @SerializedName("myself")
    private final RankData myself;

    @SerializedName("rank_list")
    private final List<RankData> rankList;

    public Rank(List<RankData> list, RankData rankData) {
        this.rankList = list;
        this.myself = rankData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Rank copy$default(Rank rank, List list, RankData rankData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = rank.rankList;
        }
        if ((i10 & 2) != 0) {
            rankData = rank.myself;
        }
        return rank.copy(list, rankData);
    }

    public final List<RankData> component1() {
        return this.rankList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RankData getMyself() {
        return this.myself;
    }

    @NotNull
    public final Rank copy(List<RankData> rankList, RankData myself) {
        return new Rank(rankList, myself);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Rank)) {
            return false;
        }
        Rank rank = (Rank) other;
        return Intrinsics.areEqual(this.rankList, rank.rankList) && Intrinsics.areEqual(this.myself, rank.myself);
    }

    public final RankData getMyself() {
        return this.myself;
    }

    public final List<RankData> getRankList() {
        return this.rankList;
    }

    public int hashCode() {
        List<RankData> list = this.rankList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        RankData rankData = this.myself;
        return iHashCode + (rankData != null ? rankData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Rank(rankList=" + this.rankList + ", myself=" + this.myself + ')';
    }
}
