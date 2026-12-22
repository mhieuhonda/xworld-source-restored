package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003Jn\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\tHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0014\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0017\u0010\u000fR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016¨\u0006("}, d2 = {"Lpro/xworld/app/net/bean/ReportUsage;", "", "minerCycleSecs", "", "remainBtcGifts", "periodBtcGifts", "todayMintSecs", "reclaimedCnt", "petAddition", "", "speed", "popupUrl", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getMinerCycleSecs", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRemainBtcGifts", "getPeriodBtcGifts", "getTodayMintSecs", "getReclaimedCnt", "getPetAddition", "()Ljava/lang/String;", "getSpeed", "getPopupUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lpro/xworld/app/net/bean/ReportUsage;", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ReportUsage {

    @SerializedName("miner_cycle_secs")
    private final Integer minerCycleSecs;

    @SerializedName("period_btc_gifts")
    private final Integer periodBtcGifts;

    @SerializedName("pet_addition")
    private final String petAddition;

    @SerializedName("popup_url")
    private final String popupUrl;

    @SerializedName("reclaimed_cnt")
    private final Integer reclaimedCnt;

    @SerializedName("remain_btc_gifts")
    private final Integer remainBtcGifts;

    @SerializedName("speed")
    private final Integer speed;

    @SerializedName("today_mint_secs")
    private final Integer todayMintSecs;

    public ReportUsage(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str, Integer num6, String str2) {
        this.minerCycleSecs = num;
        this.remainBtcGifts = num2;
        this.periodBtcGifts = num3;
        this.todayMintSecs = num4;
        this.reclaimedCnt = num5;
        this.petAddition = str;
        this.speed = num6;
        this.popupUrl = str2;
    }

    public static /* synthetic */ ReportUsage copy$default(ReportUsage reportUsage, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str, Integer num6, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = reportUsage.minerCycleSecs;
        }
        if ((i10 & 2) != 0) {
            num2 = reportUsage.remainBtcGifts;
        }
        if ((i10 & 4) != 0) {
            num3 = reportUsage.periodBtcGifts;
        }
        if ((i10 & 8) != 0) {
            num4 = reportUsage.todayMintSecs;
        }
        if ((i10 & 16) != 0) {
            num5 = reportUsage.reclaimedCnt;
        }
        if ((i10 & 32) != 0) {
            str = reportUsage.petAddition;
        }
        if ((i10 & 64) != 0) {
            num6 = reportUsage.speed;
        }
        if ((i10 & 128) != 0) {
            str2 = reportUsage.popupUrl;
        }
        Integer num7 = num6;
        String str3 = str2;
        Integer num8 = num5;
        String str4 = str;
        return reportUsage.copy(num, num2, num3, num4, num8, str4, num7, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getMinerCycleSecs() {
        return this.minerCycleSecs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRemainBtcGifts() {
        return this.remainBtcGifts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getPeriodBtcGifts() {
        return this.periodBtcGifts;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getTodayMintSecs() {
        return this.todayMintSecs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getReclaimedCnt() {
        return this.reclaimedCnt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPetAddition() {
        return this.petAddition;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPopupUrl() {
        return this.popupUrl;
    }

    @NotNull
    public final ReportUsage copy(Integer minerCycleSecs, Integer remainBtcGifts, Integer periodBtcGifts, Integer todayMintSecs, Integer reclaimedCnt, String petAddition, Integer speed, String popupUrl) {
        return new ReportUsage(minerCycleSecs, remainBtcGifts, periodBtcGifts, todayMintSecs, reclaimedCnt, petAddition, speed, popupUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportUsage)) {
            return false;
        }
        ReportUsage reportUsage = (ReportUsage) other;
        return Intrinsics.areEqual(this.minerCycleSecs, reportUsage.minerCycleSecs) && Intrinsics.areEqual(this.remainBtcGifts, reportUsage.remainBtcGifts) && Intrinsics.areEqual(this.periodBtcGifts, reportUsage.periodBtcGifts) && Intrinsics.areEqual(this.todayMintSecs, reportUsage.todayMintSecs) && Intrinsics.areEqual(this.reclaimedCnt, reportUsage.reclaimedCnt) && Intrinsics.areEqual(this.petAddition, reportUsage.petAddition) && Intrinsics.areEqual(this.speed, reportUsage.speed) && Intrinsics.areEqual(this.popupUrl, reportUsage.popupUrl);
    }

    public final Integer getMinerCycleSecs() {
        return this.minerCycleSecs;
    }

    public final Integer getPeriodBtcGifts() {
        return this.periodBtcGifts;
    }

    public final String getPetAddition() {
        return this.petAddition;
    }

    public final String getPopupUrl() {
        return this.popupUrl;
    }

    public final Integer getReclaimedCnt() {
        return this.reclaimedCnt;
    }

    public final Integer getRemainBtcGifts() {
        return this.remainBtcGifts;
    }

    public final Integer getSpeed() {
        return this.speed;
    }

    public final Integer getTodayMintSecs() {
        return this.todayMintSecs;
    }

    public int hashCode() {
        Integer num = this.minerCycleSecs;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.remainBtcGifts;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.periodBtcGifts;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.todayMintSecs;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.reclaimedCnt;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str = this.petAddition;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num6 = this.speed;
        int iHashCode7 = (iHashCode6 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str2 = this.popupUrl;
        return iHashCode7 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReportUsage(minerCycleSecs=" + this.minerCycleSecs + ", remainBtcGifts=" + this.remainBtcGifts + ", periodBtcGifts=" + this.periodBtcGifts + ", todayMintSecs=" + this.todayMintSecs + ", reclaimedCnt=" + this.reclaimedCnt + ", petAddition=" + this.petAddition + ", speed=" + this.speed + ", popupUrl=" + this.popupUrl + ')';
    }
}
