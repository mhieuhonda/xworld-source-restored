package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b)\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010,\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010%Jn\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\u000e2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u0007HÖ\u0001J\t\u00106\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u001eR \u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010!R \u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010!R\"\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u00067"}, d2 = {"Lpro/xworld/app/net/bean/Award;", "", "campId", "", "tokenName", "", "tokenType", "", "totalAmount", "", "awardType", TokenDetailActivity.TOKEN_LOGO, "tokenSymbol", TJAdUnitConstants.String.BEACON_SHOW_PATH, "", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getCampId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTokenName", "()Ljava/lang/String;", "getTokenType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotalAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAwardType", "setAwardType", "(Ljava/lang/Integer;)V", "getLogo", "setLogo", "(Ljava/lang/String;)V", "getTokenSymbol", "setTokenSymbol", "getShow", "()Ljava/lang/Boolean;", "setShow", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lpro/xworld/app/net/bean/Award;", "equals", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Award {

    @SerializedName("award_type")
    private Integer awardType;

    @SerializedName("camp_id")
    private final Long campId;

    @SerializedName(TokenDetailActivity.TOKEN_LOGO)
    private String logo;

    @SerializedName(TJAdUnitConstants.String.BEACON_SHOW_PATH)
    private Boolean show;

    @SerializedName("token_name")
    private final String tokenName;

    @SerializedName("token_symbol")
    private String tokenSymbol;

    @SerializedName("token_type")
    private final Integer tokenType;

    @SerializedName("total_amount")
    private final Double totalAmount;

    public Award(Long l10, String str, Integer num, Double d10, Integer num2, String str2, String str3, Boolean bool) {
        this.campId = l10;
        this.tokenName = str;
        this.tokenType = num;
        this.totalAmount = d10;
        this.awardType = num2;
        this.logo = str2;
        this.tokenSymbol = str3;
        this.show = bool;
    }

    public static /* synthetic */ Award copy$default(Award award, Long l10, String str, Integer num, Double d10, Integer num2, String str2, String str3, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = award.campId;
        }
        if ((i10 & 2) != 0) {
            str = award.tokenName;
        }
        if ((i10 & 4) != 0) {
            num = award.tokenType;
        }
        if ((i10 & 8) != 0) {
            d10 = award.totalAmount;
        }
        if ((i10 & 16) != 0) {
            num2 = award.awardType;
        }
        if ((i10 & 32) != 0) {
            str2 = award.logo;
        }
        if ((i10 & 64) != 0) {
            str3 = award.tokenSymbol;
        }
        if ((i10 & 128) != 0) {
            bool = award.show;
        }
        String str4 = str3;
        Boolean bool2 = bool;
        Integer num3 = num2;
        String str5 = str2;
        return award.copy(l10, str, num, d10, num3, str5, str4, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getCampId() {
        return this.campId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTokenName() {
        return this.tokenName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTokenType() {
        return this.tokenType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getTotalAmount() {
        return this.totalAmount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getAwardType() {
        return this.awardType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTokenSymbol() {
        return this.tokenSymbol;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getShow() {
        return this.show;
    }

    @NotNull
    public final Award copy(Long campId, String tokenName, Integer tokenType, Double totalAmount, Integer awardType, String logo, String tokenSymbol, Boolean show) {
        return new Award(campId, tokenName, tokenType, totalAmount, awardType, logo, tokenSymbol, show);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Award)) {
            return false;
        }
        Award award = (Award) other;
        return Intrinsics.areEqual(this.campId, award.campId) && Intrinsics.areEqual(this.tokenName, award.tokenName) && Intrinsics.areEqual(this.tokenType, award.tokenType) && Intrinsics.areEqual((Object) this.totalAmount, (Object) award.totalAmount) && Intrinsics.areEqual(this.awardType, award.awardType) && Intrinsics.areEqual(this.logo, award.logo) && Intrinsics.areEqual(this.tokenSymbol, award.tokenSymbol) && Intrinsics.areEqual(this.show, award.show);
    }

    public final Integer getAwardType() {
        return this.awardType;
    }

    public final Long getCampId() {
        return this.campId;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final Boolean getShow() {
        return this.show;
    }

    public final String getTokenName() {
        return this.tokenName;
    }

    public final String getTokenSymbol() {
        return this.tokenSymbol;
    }

    public final Integer getTokenType() {
        return this.tokenType;
    }

    public final Double getTotalAmount() {
        return this.totalAmount;
    }

    public int hashCode() {
        Long l10 = this.campId;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        String str = this.tokenName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.tokenType;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Double d10 = this.totalAmount;
        int iHashCode4 = (iHashCode3 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Integer num2 = this.awardType;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.logo;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tokenSymbol;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.show;
        return iHashCode7 + (bool != null ? bool.hashCode() : 0);
    }

    public final void setAwardType(Integer num) {
        this.awardType = num;
    }

    public final void setLogo(String str) {
        this.logo = str;
    }

    public final void setShow(Boolean bool) {
        this.show = bool;
    }

    public final void setTokenSymbol(String str) {
        this.tokenSymbol = str;
    }

    @NotNull
    public String toString() {
        return "Award(campId=" + this.campId + ", tokenName=" + this.tokenName + ", tokenType=" + this.tokenType + ", totalAmount=" + this.totalAmount + ", awardType=" + this.awardType + ", logo=" + this.logo + ", tokenSymbol=" + this.tokenSymbol + ", show=" + this.show + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Award(Long l10, String str, Integer num, Double d10, Integer num2, String str2, String str3, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bool2;
        String str4;
        String str5;
        Integer num3;
        Double d11;
        Integer num4;
        String str6;
        l10 = (i10 & 1) != 0 ? null : l10;
        if ((i10 & 2) != 0) {
            bool2 = bool;
            str4 = str3;
            str5 = str2;
            num3 = num2;
            d11 = d10;
            num4 = num;
            str6 = null;
        } else {
            bool2 = bool;
            str4 = str3;
            str5 = str2;
            num3 = num2;
            d11 = d10;
            num4 = num;
            str6 = str;
        }
        this(l10, str6, num4, d11, num3, str5, str4, bool2);
    }
}
