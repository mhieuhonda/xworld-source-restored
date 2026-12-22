package pro.xworld.app.net.bean;

import com.facebook.internal.ServerProtocol;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010'\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010(\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010*\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018Jz\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\f2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\t\u00100\u001a\u000201HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0016\u0010\u0012R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b \u0010\u0012R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b!\u0010\u0018¨\u00062"}, d2 = {"Lpro/xworld/app/net/bean/NewbieMission;", "", "missionId", "", FirebaseAnalytics.Param.INDEX, FirebaseAnalytics.Param.LEVEL, ServerProtocol.DIALOG_PARAM_STATE, "awardMulti", "", "remainSecs", "", "lastMission", "", "totalMissionCnt", "totalRewardAmount", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Double;)V", "getMissionId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIndex", "getLevel", "getState", "getAwardMulti", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getRemainSecs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLastMission", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTotalMissionCnt", "getTotalRewardAmount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Double;)Lpro/xworld/app/net/bean/NewbieMission;", "equals", "other", "hashCode", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NewbieMission {

    @SerializedName("award_multi")
    private final Double awardMulti;

    @SerializedName(FirebaseAnalytics.Param.INDEX)
    private final Integer index;

    @SerializedName("last_mission")
    private final Boolean lastMission;

    @SerializedName("unlock_daily_mission_index")
    private final Integer level;

    @SerializedName("mission_id")
    private final Integer missionId;

    @SerializedName("remain_secs")
    private final Long remainSecs;

    @SerializedName(ServerProtocol.DIALOG_PARAM_STATE)
    private final Integer state;

    @SerializedName("total_mission_cnt")
    private final Integer totalMissionCnt;

    @SerializedName("total_reward_amount")
    private final Double totalRewardAmount;

    public NewbieMission(Integer num, Integer num2, Integer num3, Integer num4, Double d10, Long l10, Boolean bool, Integer num5, Double d11) {
        this.missionId = num;
        this.index = num2;
        this.level = num3;
        this.state = num4;
        this.awardMulti = d10;
        this.remainSecs = l10;
        this.lastMission = bool;
        this.totalMissionCnt = num5;
        this.totalRewardAmount = d11;
    }

    public static /* synthetic */ NewbieMission copy$default(NewbieMission newbieMission, Integer num, Integer num2, Integer num3, Integer num4, Double d10, Long l10, Boolean bool, Integer num5, Double d11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = newbieMission.missionId;
        }
        if ((i10 & 2) != 0) {
            num2 = newbieMission.index;
        }
        if ((i10 & 4) != 0) {
            num3 = newbieMission.level;
        }
        if ((i10 & 8) != 0) {
            num4 = newbieMission.state;
        }
        if ((i10 & 16) != 0) {
            d10 = newbieMission.awardMulti;
        }
        if ((i10 & 32) != 0) {
            l10 = newbieMission.remainSecs;
        }
        if ((i10 & 64) != 0) {
            bool = newbieMission.lastMission;
        }
        if ((i10 & 128) != 0) {
            num5 = newbieMission.totalMissionCnt;
        }
        if ((i10 & 256) != 0) {
            d11 = newbieMission.totalRewardAmount;
        }
        Integer num6 = num5;
        Double d12 = d11;
        Long l11 = l10;
        Boolean bool2 = bool;
        Double d13 = d10;
        Integer num7 = num3;
        return newbieMission.copy(num, num2, num7, num4, d13, l11, bool2, num6, d12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getMissionId() {
        return this.missionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getAwardMulti() {
        return this.awardMulti;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getRemainSecs() {
        return this.remainSecs;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getLastMission() {
        return this.lastMission;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getTotalMissionCnt() {
        return this.totalMissionCnt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getTotalRewardAmount() {
        return this.totalRewardAmount;
    }

    @NotNull
    public final NewbieMission copy(Integer missionId, Integer index, Integer level, Integer state, Double awardMulti, Long remainSecs, Boolean lastMission, Integer totalMissionCnt, Double totalRewardAmount) {
        return new NewbieMission(missionId, index, level, state, awardMulti, remainSecs, lastMission, totalMissionCnt, totalRewardAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewbieMission)) {
            return false;
        }
        NewbieMission newbieMission = (NewbieMission) other;
        return Intrinsics.areEqual(this.missionId, newbieMission.missionId) && Intrinsics.areEqual(this.index, newbieMission.index) && Intrinsics.areEqual(this.level, newbieMission.level) && Intrinsics.areEqual(this.state, newbieMission.state) && Intrinsics.areEqual((Object) this.awardMulti, (Object) newbieMission.awardMulti) && Intrinsics.areEqual(this.remainSecs, newbieMission.remainSecs) && Intrinsics.areEqual(this.lastMission, newbieMission.lastMission) && Intrinsics.areEqual(this.totalMissionCnt, newbieMission.totalMissionCnt) && Intrinsics.areEqual((Object) this.totalRewardAmount, (Object) newbieMission.totalRewardAmount);
    }

    public final Double getAwardMulti() {
        return this.awardMulti;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final Boolean getLastMission() {
        return this.lastMission;
    }

    public final Integer getLevel() {
        return this.level;
    }

    public final Integer getMissionId() {
        return this.missionId;
    }

    public final Long getRemainSecs() {
        return this.remainSecs;
    }

    public final Integer getState() {
        return this.state;
    }

    public final Integer getTotalMissionCnt() {
        return this.totalMissionCnt;
    }

    public final Double getTotalRewardAmount() {
        return this.totalRewardAmount;
    }

    public int hashCode() {
        Integer num = this.missionId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.index;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.level;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.state;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Double d10 = this.awardMulti;
        int iHashCode5 = (iHashCode4 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Long l10 = this.remainSecs;
        int iHashCode6 = (iHashCode5 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Boolean bool = this.lastMission;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num5 = this.totalMissionCnt;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Double d11 = this.totalRewardAmount;
        return iHashCode8 + (d11 != null ? d11.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NewbieMission(missionId=" + this.missionId + ", index=" + this.index + ", level=" + this.level + ", state=" + this.state + ", awardMulti=" + this.awardMulti + ", remainSecs=" + this.remainSecs + ", lastMission=" + this.lastMission + ", totalMissionCnt=" + this.totalMissionCnt + ", totalRewardAmount=" + this.totalRewardAmount + ')';
    }
}
