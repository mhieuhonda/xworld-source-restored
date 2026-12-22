package pro.xworld.app.net.bean;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010!\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJV\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u001c\u0010\u000f¨\u0006)"}, d2 = {"Lpro/xworld/app/net/bean/LuckyDropInfo;", "", "pos", "", TokenDetailActivity.TOKEN_LOGO, "", "unlock", "", "lucky", "luckydropId", "", FirebaseAnalytics.Param.LEVEL, "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;)V", "getPos", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLogo", "()Ljava/lang/String;", "getUnlock", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLucky", "setLucky", "(Ljava/lang/Boolean;)V", "getLuckydropId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLevel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;)Lpro/xworld/app/net/bean/LuckyDropInfo;", "equals", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LuckyDropInfo {

    @SerializedName(FirebaseAnalytics.Param.LEVEL)
    private final Integer level;

    @SerializedName(TokenDetailActivity.TOKEN_LOGO)
    private final String logo;

    @SerializedName("lucky")
    private Boolean lucky;

    @SerializedName("luckydrop_id")
    private final Long luckydropId;

    @SerializedName("pos")
    private final Integer pos;

    @SerializedName("unlock")
    private final Boolean unlock;

    public LuckyDropInfo(Integer num, String str, Boolean bool, Boolean bool2, Long l10, Integer num2) {
        this.pos = num;
        this.logo = str;
        this.unlock = bool;
        this.lucky = bool2;
        this.luckydropId = l10;
        this.level = num2;
    }

    public static /* synthetic */ LuckyDropInfo copy$default(LuckyDropInfo luckyDropInfo, Integer num, String str, Boolean bool, Boolean bool2, Long l10, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = luckyDropInfo.pos;
        }
        if ((i10 & 2) != 0) {
            str = luckyDropInfo.logo;
        }
        if ((i10 & 4) != 0) {
            bool = luckyDropInfo.unlock;
        }
        if ((i10 & 8) != 0) {
            bool2 = luckyDropInfo.lucky;
        }
        if ((i10 & 16) != 0) {
            l10 = luckyDropInfo.luckydropId;
        }
        if ((i10 & 32) != 0) {
            num2 = luckyDropInfo.level;
        }
        Long l11 = l10;
        Integer num3 = num2;
        return luckyDropInfo.copy(num, str, bool, bool2, l11, num3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getPos() {
        return this.pos;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getUnlock() {
        return this.unlock;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getLucky() {
        return this.lucky;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getLuckydropId() {
        return this.luckydropId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getLevel() {
        return this.level;
    }

    @NotNull
    public final LuckyDropInfo copy(Integer pos, String logo, Boolean unlock, Boolean lucky, Long luckydropId, Integer level) {
        return new LuckyDropInfo(pos, logo, unlock, lucky, luckydropId, level);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LuckyDropInfo)) {
            return false;
        }
        LuckyDropInfo luckyDropInfo = (LuckyDropInfo) other;
        return Intrinsics.areEqual(this.pos, luckyDropInfo.pos) && Intrinsics.areEqual(this.logo, luckyDropInfo.logo) && Intrinsics.areEqual(this.unlock, luckyDropInfo.unlock) && Intrinsics.areEqual(this.lucky, luckyDropInfo.lucky) && Intrinsics.areEqual(this.luckydropId, luckyDropInfo.luckydropId) && Intrinsics.areEqual(this.level, luckyDropInfo.level);
    }

    public final Integer getLevel() {
        return this.level;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final Boolean getLucky() {
        return this.lucky;
    }

    public final Long getLuckydropId() {
        return this.luckydropId;
    }

    public final Integer getPos() {
        return this.pos;
    }

    public final Boolean getUnlock() {
        return this.unlock;
    }

    public int hashCode() {
        Integer num = this.pos;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.logo;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.unlock;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.lucky;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Long l10 = this.luckydropId;
        int iHashCode5 = (iHashCode4 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Integer num2 = this.level;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public final void setLucky(Boolean bool) {
        this.lucky = bool;
    }

    @NotNull
    public String toString() {
        return "LuckyDropInfo(pos=" + this.pos + ", logo=" + this.logo + ", unlock=" + this.unlock + ", lucky=" + this.lucky + ", luckydropId=" + this.luckydropId + ", level=" + this.level + ')';
    }
}
