package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJV\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0012\u0010\rR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0013\u0010\rR\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0014\u0010\r¨\u0006\""}, d2 = {"Lpro/xworld/app/net/bean/MissionNewbie2;", "", "remainDays", "", TokenDetailActivity.TOKEN_LOGO, "", "completeRate", "totalCnt", "completeCnt", "pendingCnt", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getRemainDays", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLogo", "()Ljava/lang/String;", "getCompleteRate", "getTotalCnt", "getCompleteCnt", "getPendingCnt", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lpro/xworld/app/net/bean/MissionNewbie2;", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MissionNewbie2 {

    @SerializedName("complete_cnt")
    private final Integer completeCnt;

    @SerializedName("complete_rate")
    private final String completeRate;

    @SerializedName(TokenDetailActivity.TOKEN_LOGO)
    private final String logo;

    @SerializedName("pending_cnt")
    private final Integer pendingCnt;

    @SerializedName("remain_days")
    private final Integer remainDays;

    @SerializedName("total_cnt")
    private final Integer totalCnt;

    public MissionNewbie2(Integer num, String str, String str2, Integer num2, Integer num3, Integer num4) {
        this.remainDays = num;
        this.logo = str;
        this.completeRate = str2;
        this.totalCnt = num2;
        this.completeCnt = num3;
        this.pendingCnt = num4;
    }

    public static /* synthetic */ MissionNewbie2 copy$default(MissionNewbie2 missionNewbie2, Integer num, String str, String str2, Integer num2, Integer num3, Integer num4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = missionNewbie2.remainDays;
        }
        if ((i10 & 2) != 0) {
            str = missionNewbie2.logo;
        }
        if ((i10 & 4) != 0) {
            str2 = missionNewbie2.completeRate;
        }
        if ((i10 & 8) != 0) {
            num2 = missionNewbie2.totalCnt;
        }
        if ((i10 & 16) != 0) {
            num3 = missionNewbie2.completeCnt;
        }
        if ((i10 & 32) != 0) {
            num4 = missionNewbie2.pendingCnt;
        }
        Integer num5 = num3;
        Integer num6 = num4;
        return missionNewbie2.copy(num, str, str2, num2, num5, num6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getRemainDays() {
        return this.remainDays;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCompleteRate() {
        return this.completeRate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getTotalCnt() {
        return this.totalCnt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getCompleteCnt() {
        return this.completeCnt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getPendingCnt() {
        return this.pendingCnt;
    }

    @NotNull
    public final MissionNewbie2 copy(Integer remainDays, String logo, String completeRate, Integer totalCnt, Integer completeCnt, Integer pendingCnt) {
        return new MissionNewbie2(remainDays, logo, completeRate, totalCnt, completeCnt, pendingCnt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MissionNewbie2)) {
            return false;
        }
        MissionNewbie2 missionNewbie2 = (MissionNewbie2) other;
        return Intrinsics.areEqual(this.remainDays, missionNewbie2.remainDays) && Intrinsics.areEqual(this.logo, missionNewbie2.logo) && Intrinsics.areEqual(this.completeRate, missionNewbie2.completeRate) && Intrinsics.areEqual(this.totalCnt, missionNewbie2.totalCnt) && Intrinsics.areEqual(this.completeCnt, missionNewbie2.completeCnt) && Intrinsics.areEqual(this.pendingCnt, missionNewbie2.pendingCnt);
    }

    public final Integer getCompleteCnt() {
        return this.completeCnt;
    }

    public final String getCompleteRate() {
        return this.completeRate;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final Integer getPendingCnt() {
        return this.pendingCnt;
    }

    public final Integer getRemainDays() {
        return this.remainDays;
    }

    public final Integer getTotalCnt() {
        return this.totalCnt;
    }

    public int hashCode() {
        Integer num = this.remainDays;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.logo;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.completeRate;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.totalCnt;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.completeCnt;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.pendingCnt;
        return iHashCode5 + (num4 != null ? num4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MissionNewbie2(remainDays=" + this.remainDays + ", logo=" + this.logo + ", completeRate=" + this.completeRate + ", totalCnt=" + this.totalCnt + ", completeCnt=" + this.completeCnt + ", pendingCnt=" + this.pendingCnt + ')';
    }
}
