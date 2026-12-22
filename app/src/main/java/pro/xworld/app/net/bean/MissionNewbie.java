package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;
import r7.e;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0017JJ\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\nHÖ\u0001J\t\u0010#\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lpro/xworld/app/net/bean/MissionNewbie;", "", "showLastGift", "", "remainSecs", "", TokenDetailActivity.TOKEN_LOGO, "", "showValue", e.DEFAULT_BUILD_METHOD, "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getShowLastGift", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getRemainSecs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLogo", "()Ljava/lang/String;", "getShowValue", "getBuild", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lpro/xworld/app/net/bean/MissionNewbie;", "equals", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MissionNewbie {

    @SerializedName(e.DEFAULT_BUILD_METHOD)
    private final Integer build;

    @SerializedName(TokenDetailActivity.TOKEN_LOGO)
    private final String logo;

    @SerializedName("remain_secs")
    private final Long remainSecs;

    @SerializedName("showlastgift")
    private final Boolean showLastGift;

    @SerializedName("showvalue")
    private final String showValue;

    public MissionNewbie(Boolean bool, Long l10, String str, String str2, Integer num) {
        this.showLastGift = bool;
        this.remainSecs = l10;
        this.logo = str;
        this.showValue = str2;
        this.build = num;
    }

    public static /* synthetic */ MissionNewbie copy$default(MissionNewbie missionNewbie, Boolean bool, Long l10, String str, String str2, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = missionNewbie.showLastGift;
        }
        if ((i10 & 2) != 0) {
            l10 = missionNewbie.remainSecs;
        }
        if ((i10 & 4) != 0) {
            str = missionNewbie.logo;
        }
        if ((i10 & 8) != 0) {
            str2 = missionNewbie.showValue;
        }
        if ((i10 & 16) != 0) {
            num = missionNewbie.build;
        }
        Integer num2 = num;
        String str3 = str;
        return missionNewbie.copy(bool, l10, str3, str2, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getShowLastGift() {
        return this.showLastGift;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getRemainSecs() {
        return this.remainSecs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShowValue() {
        return this.showValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getBuild() {
        return this.build;
    }

    @NotNull
    public final MissionNewbie copy(Boolean showLastGift, Long remainSecs, String logo, String showValue, Integer build) {
        return new MissionNewbie(showLastGift, remainSecs, logo, showValue, build);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MissionNewbie)) {
            return false;
        }
        MissionNewbie missionNewbie = (MissionNewbie) other;
        return Intrinsics.areEqual(this.showLastGift, missionNewbie.showLastGift) && Intrinsics.areEqual(this.remainSecs, missionNewbie.remainSecs) && Intrinsics.areEqual(this.logo, missionNewbie.logo) && Intrinsics.areEqual(this.showValue, missionNewbie.showValue) && Intrinsics.areEqual(this.build, missionNewbie.build);
    }

    public final Integer getBuild() {
        return this.build;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final Long getRemainSecs() {
        return this.remainSecs;
    }

    public final Boolean getShowLastGift() {
        return this.showLastGift;
    }

    public final String getShowValue() {
        return this.showValue;
    }

    public int hashCode() {
        Boolean bool = this.showLastGift;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l10 = this.remainSecs;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.logo;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.showValue;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.build;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MissionNewbie(showLastGift=" + this.showLastGift + ", remainSecs=" + this.remainSecs + ", logo=" + this.logo + ", showValue=" + this.showValue + ", build=" + this.build + ')';
    }
}
