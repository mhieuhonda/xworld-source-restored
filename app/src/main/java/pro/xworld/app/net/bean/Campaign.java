package pro.xworld.app.net.bean;

import androidx.compose.animation.f;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u00107\u001a\u00020\u0013HÆ\u0003J¨\u0001\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020\u00132\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b$\u0010\u0017R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b%\u0010\u0017R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006?"}, d2 = {"Lpro/xworld/app/net/bean/Campaign;", "", "campId", "", "productId", "title", "", "imgs", "", "productInfo", "Lpro/xworld/app/net/bean/CPLTask;", "awards", "Lpro/xworld/app/net/bean/Award;", "campLogo", "begUtc", "endUtc", TokenDetailActivity.TOKEN_LOGO, "banner", "reportImped", "", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Lpro/xworld/app/net/bean/CPLTask;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Z)V", "getCampId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getProductId", "getTitle", "()Ljava/lang/String;", "getImgs", "()Ljava/util/List;", "getProductInfo", "()Lpro/xworld/app/net/bean/CPLTask;", "setProductInfo", "(Lpro/xworld/app/net/bean/CPLTask;)V", "getAwards", "getCampLogo", "getBegUtc", "getEndUtc", "getLogo", "getBanner", "getReportImped", "()Z", "setReportImped", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Lpro/xworld/app/net/bean/CPLTask;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Z)Lpro/xworld/app/net/bean/Campaign;", "equals", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Campaign {

    @SerializedName("award_list")
    private final List<Award> awards;

    @SerializedName("banner")
    private final String banner;

    @SerializedName("beg_utc")
    private final Long begUtc;

    @SerializedName("camp_id")
    private final Long campId;

    @SerializedName("camp_logo")
    private final String campLogo;

    @SerializedName("end_utc")
    private final Long endUtc;

    @SerializedName("imgs")
    private final List<String> imgs;

    @SerializedName(TokenDetailActivity.TOKEN_LOGO)
    private final String logo;

    @SerializedName("product_id")
    private final Long productId;

    @SerializedName("product_info")
    private CPLTask productInfo;
    private transient boolean reportImped;

    @SerializedName("title")
    private final String title;

    public Campaign(Long l10, Long l11, String str, List<String> list, CPLTask cPLTask, List<Award> list2, String str2, Long l12, Long l13, String str3, String str4, boolean z10) {
        this.campId = l10;
        this.productId = l11;
        this.title = str;
        this.imgs = list;
        this.productInfo = cPLTask;
        this.awards = list2;
        this.campLogo = str2;
        this.begUtc = l12;
        this.endUtc = l13;
        this.logo = str3;
        this.banner = str4;
        this.reportImped = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Campaign copy$default(Campaign campaign, Long l10, Long l11, String str, List list, CPLTask cPLTask, List list2, String str2, Long l12, Long l13, String str3, String str4, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = campaign.campId;
        }
        if ((i10 & 2) != 0) {
            l11 = campaign.productId;
        }
        if ((i10 & 4) != 0) {
            str = campaign.title;
        }
        if ((i10 & 8) != 0) {
            list = campaign.imgs;
        }
        if ((i10 & 16) != 0) {
            cPLTask = campaign.productInfo;
        }
        if ((i10 & 32) != 0) {
            list2 = campaign.awards;
        }
        if ((i10 & 64) != 0) {
            str2 = campaign.campLogo;
        }
        if ((i10 & 128) != 0) {
            l12 = campaign.begUtc;
        }
        if ((i10 & 256) != 0) {
            l13 = campaign.endUtc;
        }
        if ((i10 & 512) != 0) {
            str3 = campaign.logo;
        }
        if ((i10 & 1024) != 0) {
            str4 = campaign.banner;
        }
        if ((i10 & 2048) != 0) {
            z10 = campaign.reportImped;
        }
        String str5 = str4;
        boolean z11 = z10;
        Long l14 = l13;
        String str6 = str3;
        String str7 = str2;
        Long l15 = l12;
        CPLTask cPLTask2 = cPLTask;
        List list3 = list2;
        return campaign.copy(l10, l11, str, list, cPLTask2, list3, str7, l15, l14, str6, str5, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getCampId() {
        return this.campId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getBanner() {
        return this.banner;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getReportImped() {
        return this.reportImped;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<String> component4() {
        return this.imgs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CPLTask getProductInfo() {
        return this.productInfo;
    }

    public final List<Award> component6() {
        return this.awards;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCampLogo() {
        return this.campLogo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getBegUtc() {
        return this.begUtc;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getEndUtc() {
        return this.endUtc;
    }

    @NotNull
    public final Campaign copy(Long campId, Long productId, String title, List<String> imgs, CPLTask productInfo, List<Award> awards, String campLogo, Long begUtc, Long endUtc, String logo, String banner, boolean reportImped) {
        return new Campaign(campId, productId, title, imgs, productInfo, awards, campLogo, begUtc, endUtc, logo, banner, reportImped);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Campaign)) {
            return false;
        }
        Campaign campaign = (Campaign) other;
        return Intrinsics.areEqual(this.campId, campaign.campId) && Intrinsics.areEqual(this.productId, campaign.productId) && Intrinsics.areEqual(this.title, campaign.title) && Intrinsics.areEqual(this.imgs, campaign.imgs) && Intrinsics.areEqual(this.productInfo, campaign.productInfo) && Intrinsics.areEqual(this.awards, campaign.awards) && Intrinsics.areEqual(this.campLogo, campaign.campLogo) && Intrinsics.areEqual(this.begUtc, campaign.begUtc) && Intrinsics.areEqual(this.endUtc, campaign.endUtc) && Intrinsics.areEqual(this.logo, campaign.logo) && Intrinsics.areEqual(this.banner, campaign.banner) && this.reportImped == campaign.reportImped;
    }

    public final List<Award> getAwards() {
        return this.awards;
    }

    public final String getBanner() {
        return this.banner;
    }

    public final Long getBegUtc() {
        return this.begUtc;
    }

    public final Long getCampId() {
        return this.campId;
    }

    public final String getCampLogo() {
        return this.campLogo;
    }

    public final Long getEndUtc() {
        return this.endUtc;
    }

    public final List<String> getImgs() {
        return this.imgs;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final Long getProductId() {
        return this.productId;
    }

    public final CPLTask getProductInfo() {
        return this.productInfo;
    }

    public final boolean getReportImped() {
        return this.reportImped;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        Long l10 = this.campId;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Long l11 = this.productId;
        int iHashCode2 = (iHashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str = this.title;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.imgs;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        CPLTask cPLTask = this.productInfo;
        int iHashCode5 = (iHashCode4 + (cPLTask == null ? 0 : cPLTask.hashCode())) * 31;
        List<Award> list2 = this.awards;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.campLogo;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l12 = this.begUtc;
        int iHashCode8 = (iHashCode7 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Long l13 = this.endUtc;
        int iHashCode9 = (iHashCode8 + (l13 == null ? 0 : l13.hashCode())) * 31;
        String str3 = this.logo;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.banner;
        return ((iHashCode10 + (str4 != null ? str4.hashCode() : 0)) * 31) + f.a(this.reportImped);
    }

    public final void setProductInfo(CPLTask cPLTask) {
        this.productInfo = cPLTask;
    }

    public final void setReportImped(boolean z10) {
        this.reportImped = z10;
    }

    @NotNull
    public String toString() {
        return "Campaign(campId=" + this.campId + ", productId=" + this.productId + ", title=" + this.title + ", imgs=" + this.imgs + ", productInfo=" + this.productInfo + ", awards=" + this.awards + ", campLogo=" + this.campLogo + ", begUtc=" + this.begUtc + ", endUtc=" + this.endUtc + ", logo=" + this.logo + ", banner=" + this.banner + ", reportImped=" + this.reportImped + ')';
    }

    public /* synthetic */ Campaign(Long l10, Long l11, String str, List list, CPLTask cPLTask, List list2, String str2, Long l12, Long l13, String str3, String str4, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : l10, (i10 & 2) != 0 ? null : l11, str, list, cPLTask, list2, str2, (i10 & 128) != 0 ? null : l12, (i10 & 256) != 0 ? null : l13, str3, str4, (i10 & 2048) != 0 ? false : z10);
    }
}
