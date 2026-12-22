package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003JV\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lpro/xworld/app/net/bean/MissionProgress;", "", "totalCnt", "", "completeCnt", "pendingReclaimCnt", "completeProgress", "", "newbieInfo", "Lpro/xworld/app/net/bean/MissionNewbie;", "newbieInfo2", "Lpro/xworld/app/net/bean/MissionNewbie2;", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Lpro/xworld/app/net/bean/MissionNewbie;Lpro/xworld/app/net/bean/MissionNewbie2;)V", "getTotalCnt", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCompleteCnt", "getPendingReclaimCnt", "getCompleteProgress", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getNewbieInfo", "()Lpro/xworld/app/net/bean/MissionNewbie;", "getNewbieInfo2", "()Lpro/xworld/app/net/bean/MissionNewbie2;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Lpro/xworld/app/net/bean/MissionNewbie;Lpro/xworld/app/net/bean/MissionNewbie2;)Lpro/xworld/app/net/bean/MissionProgress;", "equals", "", "other", "hashCode", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MissionProgress {

    @SerializedName("complete_cnt")
    private final Integer completeCnt;

    @SerializedName("complete_progress")
    private final Double completeProgress;

    @SerializedName("newbie_gift_info")
    private final MissionNewbie newbieInfo;

    @SerializedName("newbie_info_v2")
    private final MissionNewbie2 newbieInfo2;

    @SerializedName("pending_reclaim_cnt")
    private final Integer pendingReclaimCnt;

    @SerializedName("total_cnt")
    private final Integer totalCnt;

    public MissionProgress(Integer num, Integer num2, Integer num3, Double d10, MissionNewbie missionNewbie, MissionNewbie2 missionNewbie2) {
        this.totalCnt = num;
        this.completeCnt = num2;
        this.pendingReclaimCnt = num3;
        this.completeProgress = d10;
        this.newbieInfo = missionNewbie;
        this.newbieInfo2 = missionNewbie2;
    }

    public static /* synthetic */ MissionProgress copy$default(MissionProgress missionProgress, Integer num, Integer num2, Integer num3, Double d10, MissionNewbie missionNewbie, MissionNewbie2 missionNewbie2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = missionProgress.totalCnt;
        }
        if ((i10 & 2) != 0) {
            num2 = missionProgress.completeCnt;
        }
        if ((i10 & 4) != 0) {
            num3 = missionProgress.pendingReclaimCnt;
        }
        if ((i10 & 8) != 0) {
            d10 = missionProgress.completeProgress;
        }
        if ((i10 & 16) != 0) {
            missionNewbie = missionProgress.newbieInfo;
        }
        if ((i10 & 32) != 0) {
            missionNewbie2 = missionProgress.newbieInfo2;
        }
        MissionNewbie missionNewbie3 = missionNewbie;
        MissionNewbie2 missionNewbie22 = missionNewbie2;
        return missionProgress.copy(num, num2, num3, d10, missionNewbie3, missionNewbie22);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getTotalCnt() {
        return this.totalCnt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getCompleteCnt() {
        return this.completeCnt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getPendingReclaimCnt() {
        return this.pendingReclaimCnt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getCompleteProgress() {
        return this.completeProgress;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MissionNewbie getNewbieInfo() {
        return this.newbieInfo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MissionNewbie2 getNewbieInfo2() {
        return this.newbieInfo2;
    }

    @NotNull
    public final MissionProgress copy(Integer totalCnt, Integer completeCnt, Integer pendingReclaimCnt, Double completeProgress, MissionNewbie newbieInfo, MissionNewbie2 newbieInfo2) {
        return new MissionProgress(totalCnt, completeCnt, pendingReclaimCnt, completeProgress, newbieInfo, newbieInfo2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MissionProgress)) {
            return false;
        }
        MissionProgress missionProgress = (MissionProgress) other;
        return Intrinsics.areEqual(this.totalCnt, missionProgress.totalCnt) && Intrinsics.areEqual(this.completeCnt, missionProgress.completeCnt) && Intrinsics.areEqual(this.pendingReclaimCnt, missionProgress.pendingReclaimCnt) && Intrinsics.areEqual((Object) this.completeProgress, (Object) missionProgress.completeProgress) && Intrinsics.areEqual(this.newbieInfo, missionProgress.newbieInfo) && Intrinsics.areEqual(this.newbieInfo2, missionProgress.newbieInfo2);
    }

    public final Integer getCompleteCnt() {
        return this.completeCnt;
    }

    public final Double getCompleteProgress() {
        return this.completeProgress;
    }

    public final MissionNewbie getNewbieInfo() {
        return this.newbieInfo;
    }

    public final MissionNewbie2 getNewbieInfo2() {
        return this.newbieInfo2;
    }

    public final Integer getPendingReclaimCnt() {
        return this.pendingReclaimCnt;
    }

    public final Integer getTotalCnt() {
        return this.totalCnt;
    }

    public int hashCode() {
        Integer num = this.totalCnt;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.completeCnt;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.pendingReclaimCnt;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Double d10 = this.completeProgress;
        int iHashCode4 = (iHashCode3 + (d10 == null ? 0 : d10.hashCode())) * 31;
        MissionNewbie missionNewbie = this.newbieInfo;
        int iHashCode5 = (iHashCode4 + (missionNewbie == null ? 0 : missionNewbie.hashCode())) * 31;
        MissionNewbie2 missionNewbie2 = this.newbieInfo2;
        return iHashCode5 + (missionNewbie2 != null ? missionNewbie2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MissionProgress(totalCnt=" + this.totalCnt + ", completeCnt=" + this.completeCnt + ", pendingReclaimCnt=" + this.pendingReclaimCnt + ", completeProgress=" + this.completeProgress + ", newbieInfo=" + this.newbieInfo + ", newbieInfo2=" + this.newbieInfo2 + ')';
    }
}
