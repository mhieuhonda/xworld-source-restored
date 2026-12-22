package pro.xworld.app.net.bean;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.sudcompress.archivers.zip.UnixStat;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010$J\u009e\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\bHÖ\u0001J\t\u00108\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0007\u0010\u001aR\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001d\u0010\u0015R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u001a\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b \u0010\u001aR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b!\u0010\u001aR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$¨\u00069"}, d2 = {"Lpro/xworld/app/net/bean/SudGameResult;", "", "mgId", "", "roundId", "", "winStatus", "isEscaped", "", "awardAmount", "userId", "username", "headUrl", FirebaseAnalytics.Param.SCORE, "gameRank", "assetType", "awardAmountUsdt", "", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;)V", "getMgId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRoundId", "()Ljava/lang/String;", "getWinStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAwardAmount", "getUserId", "getUsername", "getHeadUrl", "getScore", "getGameRank", "getAssetType", "getAwardAmountUsdt", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;)Lpro/xworld/app/net/bean/SudGameResult;", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SudGameResult {

    @SerializedName("asset_type")
    private final String assetType;

    @SerializedName("award_amount")
    private final Long awardAmount;

    @SerializedName("award_amount_usdt")
    private final Double awardAmountUsdt;

    @SerializedName("game_rank")
    private final Integer gameRank;

    @SerializedName("head_url")
    private final String headUrl;

    @SerializedName("is_escaped")
    private final Integer isEscaped;

    @SerializedName("mg_id")
    private final Long mgId;

    @SerializedName("round_id")
    private final String roundId;

    @SerializedName(FirebaseAnalytics.Param.SCORE)
    private final Integer score;

    @SerializedName("user_id")
    private final Long userId;

    @SerializedName("username")
    private final String username;

    @SerializedName("win_status")
    private final String winStatus;

    public SudGameResult() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, UnixStat.PERM_MASK, null);
    }

    public static /* synthetic */ SudGameResult copy$default(SudGameResult sudGameResult, Long l10, String str, String str2, Integer num, Long l11, Long l12, String str3, String str4, Integer num2, Integer num3, String str5, Double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = sudGameResult.mgId;
        }
        if ((i10 & 2) != 0) {
            str = sudGameResult.roundId;
        }
        if ((i10 & 4) != 0) {
            str2 = sudGameResult.winStatus;
        }
        if ((i10 & 8) != 0) {
            num = sudGameResult.isEscaped;
        }
        if ((i10 & 16) != 0) {
            l11 = sudGameResult.awardAmount;
        }
        if ((i10 & 32) != 0) {
            l12 = sudGameResult.userId;
        }
        if ((i10 & 64) != 0) {
            str3 = sudGameResult.username;
        }
        if ((i10 & 128) != 0) {
            str4 = sudGameResult.headUrl;
        }
        if ((i10 & 256) != 0) {
            num2 = sudGameResult.score;
        }
        if ((i10 & 512) != 0) {
            num3 = sudGameResult.gameRank;
        }
        if ((i10 & 1024) != 0) {
            str5 = sudGameResult.assetType;
        }
        if ((i10 & 2048) != 0) {
            d10 = sudGameResult.awardAmountUsdt;
        }
        String str6 = str5;
        Double d11 = d10;
        Integer num4 = num2;
        Integer num5 = num3;
        String str7 = str3;
        String str8 = str4;
        Long l13 = l11;
        Long l14 = l12;
        return sudGameResult.copy(l10, str, str2, num, l13, l14, str7, str8, num4, num5, str6, d11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getMgId() {
        return this.mgId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getGameRank() {
        return this.gameRank;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAssetType() {
        return this.assetType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Double getAwardAmountUsdt() {
        return this.awardAmountUsdt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRoundId() {
        return this.roundId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWinStatus() {
        return this.winStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getIsEscaped() {
        return this.isEscaped;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getAwardAmount() {
        return this.awardAmount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getHeadUrl() {
        return this.headUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getScore() {
        return this.score;
    }

    @NotNull
    public final SudGameResult copy(Long mgId, String roundId, String winStatus, Integer isEscaped, Long awardAmount, Long userId, String username, String headUrl, Integer score, Integer gameRank, String assetType, Double awardAmountUsdt) {
        return new SudGameResult(mgId, roundId, winStatus, isEscaped, awardAmount, userId, username, headUrl, score, gameRank, assetType, awardAmountUsdt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SudGameResult)) {
            return false;
        }
        SudGameResult sudGameResult = (SudGameResult) other;
        return Intrinsics.areEqual(this.mgId, sudGameResult.mgId) && Intrinsics.areEqual(this.roundId, sudGameResult.roundId) && Intrinsics.areEqual(this.winStatus, sudGameResult.winStatus) && Intrinsics.areEqual(this.isEscaped, sudGameResult.isEscaped) && Intrinsics.areEqual(this.awardAmount, sudGameResult.awardAmount) && Intrinsics.areEqual(this.userId, sudGameResult.userId) && Intrinsics.areEqual(this.username, sudGameResult.username) && Intrinsics.areEqual(this.headUrl, sudGameResult.headUrl) && Intrinsics.areEqual(this.score, sudGameResult.score) && Intrinsics.areEqual(this.gameRank, sudGameResult.gameRank) && Intrinsics.areEqual(this.assetType, sudGameResult.assetType) && Intrinsics.areEqual((Object) this.awardAmountUsdt, (Object) sudGameResult.awardAmountUsdt);
    }

    public final String getAssetType() {
        return this.assetType;
    }

    public final Long getAwardAmount() {
        return this.awardAmount;
    }

    public final Double getAwardAmountUsdt() {
        return this.awardAmountUsdt;
    }

    public final Integer getGameRank() {
        return this.gameRank;
    }

    public final String getHeadUrl() {
        return this.headUrl;
    }

    public final Long getMgId() {
        return this.mgId;
    }

    public final String getRoundId() {
        return this.roundId;
    }

    public final Integer getScore() {
        return this.score;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getWinStatus() {
        return this.winStatus;
    }

    public int hashCode() {
        Long l10 = this.mgId;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        String str = this.roundId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.winStatus;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.isEscaped;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Long l11 = this.awardAmount;
        int iHashCode5 = (iHashCode4 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.userId;
        int iHashCode6 = (iHashCode5 + (l12 == null ? 0 : l12.hashCode())) * 31;
        String str3 = this.username;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.headUrl;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.score;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.gameRank;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str5 = this.assetType;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Double d10 = this.awardAmountUsdt;
        return iHashCode11 + (d10 != null ? d10.hashCode() : 0);
    }

    public final Integer isEscaped() {
        return this.isEscaped;
    }

    @NotNull
    public String toString() {
        return "SudGameResult(mgId=" + this.mgId + ", roundId=" + this.roundId + ", winStatus=" + this.winStatus + ", isEscaped=" + this.isEscaped + ", awardAmount=" + this.awardAmount + ", userId=" + this.userId + ", username=" + this.username + ", headUrl=" + this.headUrl + ", score=" + this.score + ", gameRank=" + this.gameRank + ", assetType=" + this.assetType + ", awardAmountUsdt=" + this.awardAmountUsdt + ')';
    }

    public SudGameResult(Long l10, String str, String str2, Integer num, Long l11, Long l12, String str3, String str4, Integer num2, Integer num3, String str5, Double d10) {
        this.mgId = l10;
        this.roundId = str;
        this.winStatus = str2;
        this.isEscaped = num;
        this.awardAmount = l11;
        this.userId = l12;
        this.username = str3;
        this.headUrl = str4;
        this.score = num2;
        this.gameRank = num3;
        this.assetType = str5;
        this.awardAmountUsdt = d10;
    }

    public /* synthetic */ SudGameResult(Long l10, String str, String str2, Integer num, Long l11, Long l12, String str3, String str4, Integer num2, Integer num3, String str5, Double d10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : l10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : l11, (i10 & 32) != 0 ? null : l12, (i10 & 64) != 0 ? null : str3, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? null : num2, (i10 & 512) != 0 ? null : num3, (i10 & 1024) != 0 ? null : str5, (i10 & 2048) != 0 ? null : d10);
    }
}
