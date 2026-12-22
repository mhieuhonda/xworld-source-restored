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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b8\b\u0086\b\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010#J\t\u0010>\u001a\u00020\nHÆ\u0003J\t\u0010?\u001a\u00020\nHÆ\u0003J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010C\u001a\u00020\nHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0016HÆ\u0003J\t\u0010G\u001a\u00020\u0016HÆ\u0003JÊ\u0001\u0010H\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0016HÆ\u0001¢\u0006\u0002\u0010IJ\u0013\u0010J\u001a\u00020\u00162\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010L\u001a\u00020\nHÖ\u0001J\t\u0010M\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0016\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001bR\u001e\u0010\u0012\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010&\"\u0004\b,\u0010-R \u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001b\"\u0004\b/\u00100R \u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001b\"\u0004\b2\u00100R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0016\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00104¨\u0006N"}, d2 = {"Lpro/xworld/app/net/bean/ProductData;", "", "pg", "", "productId", "", "title", "packageName", TokenDetailActivity.TOKEN_LOGO, "catelogId", "", "canReclaimCnt", "durationCanReclaimCnt", "durationTaskList", "", "Lpro/xworld/app/net/bean/DurationTask;", "offerUrl", "mchRebateUrl", "isChecked", "type", "link", "reportImped", "", "h5duration", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IILjava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZ)V", "getPg", "()Ljava/lang/String;", "getProductId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTitle", "getPackageName", "getLogo", "getCatelogId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCanReclaimCnt", "()I", "getDurationCanReclaimCnt", "getDurationTaskList", "()Ljava/util/List;", "getOfferUrl", "getMchRebateUrl", "setChecked", "(I)V", "getType", "setType", "(Ljava/lang/String;)V", "getLink", "setLink", "getReportImped", "()Z", "setReportImped", "(Z)V", "getH5duration", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IILjava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZ)Lpro/xworld/app/net/bean/ProductData;", "equals", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductData {

    @SerializedName("can_reclaim_cnt")
    private final int canReclaimCnt;

    @SerializedName("catelog_id")
    private final Integer catelogId;

    @SerializedName("duration_task_can_reclaim_cnt")
    private final int durationCanReclaimCnt;

    @SerializedName("duration_task_list")
    private final List<DurationTask> durationTaskList;

    @SerializedName("h5duration")
    private final boolean h5duration;

    @SerializedName("isChecked")
    private int isChecked;

    @SerializedName("link")
    private String link;

    @SerializedName("image_url")
    private final String logo;

    @SerializedName("mch_rebate_url")
    private final String mchRebateUrl;

    @SerializedName("offer_url")
    private final String offerUrl;

    @SerializedName("package_name")
    private final String packageName;

    @SerializedName("pg")
    private final String pg;

    @SerializedName("product_id")
    private final Long productId;
    private transient boolean reportImped;

    @SerializedName("title")
    private final String title;

    @SerializedName("type")
    private String type;

    public ProductData(String str, Long l10, String str2, String str3, String str4, Integer num, int i10, int i11, List<DurationTask> list, String str5, String str6, int i12, String str7, String str8, boolean z10, boolean z11) {
        this.pg = str;
        this.productId = l10;
        this.title = str2;
        this.packageName = str3;
        this.logo = str4;
        this.catelogId = num;
        this.canReclaimCnt = i10;
        this.durationCanReclaimCnt = i11;
        this.durationTaskList = list;
        this.offerUrl = str5;
        this.mchRebateUrl = str6;
        this.isChecked = i12;
        this.type = str7;
        this.link = str8;
        this.reportImped = z10;
        this.h5duration = z11;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPg() {
        return this.pg;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getOfferUrl() {
        return this.offerUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMchRebateUrl() {
        return this.mchRebateUrl;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getIsChecked() {
        return this.isChecked;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getReportImped() {
        return this.reportImped;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getH5duration() {
        return this.h5duration;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getCatelogId() {
        return this.catelogId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getCanReclaimCnt() {
        return this.canReclaimCnt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getDurationCanReclaimCnt() {
        return this.durationCanReclaimCnt;
    }

    public final List<DurationTask> component9() {
        return this.durationTaskList;
    }

    @NotNull
    public final ProductData copy(String pg2, Long productId, String title, String packageName, String logo, Integer catelogId, int canReclaimCnt, int durationCanReclaimCnt, List<DurationTask> durationTaskList, String offerUrl, String mchRebateUrl, int isChecked, String type, String link, boolean reportImped, boolean h5duration) {
        return new ProductData(pg2, productId, title, packageName, logo, catelogId, canReclaimCnt, durationCanReclaimCnt, durationTaskList, offerUrl, mchRebateUrl, isChecked, type, link, reportImped, h5duration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductData)) {
            return false;
        }
        ProductData productData = (ProductData) other;
        return Intrinsics.areEqual(this.pg, productData.pg) && Intrinsics.areEqual(this.productId, productData.productId) && Intrinsics.areEqual(this.title, productData.title) && Intrinsics.areEqual(this.packageName, productData.packageName) && Intrinsics.areEqual(this.logo, productData.logo) && Intrinsics.areEqual(this.catelogId, productData.catelogId) && this.canReclaimCnt == productData.canReclaimCnt && this.durationCanReclaimCnt == productData.durationCanReclaimCnt && Intrinsics.areEqual(this.durationTaskList, productData.durationTaskList) && Intrinsics.areEqual(this.offerUrl, productData.offerUrl) && Intrinsics.areEqual(this.mchRebateUrl, productData.mchRebateUrl) && this.isChecked == productData.isChecked && Intrinsics.areEqual(this.type, productData.type) && Intrinsics.areEqual(this.link, productData.link) && this.reportImped == productData.reportImped && this.h5duration == productData.h5duration;
    }

    public final int getCanReclaimCnt() {
        return this.canReclaimCnt;
    }

    public final Integer getCatelogId() {
        return this.catelogId;
    }

    public final int getDurationCanReclaimCnt() {
        return this.durationCanReclaimCnt;
    }

    public final List<DurationTask> getDurationTaskList() {
        return this.durationTaskList;
    }

    public final boolean getH5duration() {
        return this.h5duration;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getMchRebateUrl() {
        return this.mchRebateUrl;
    }

    public final String getOfferUrl() {
        return this.offerUrl;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getPg() {
        return this.pg;
    }

    public final Long getProductId() {
        return this.productId;
    }

    public final boolean getReportImped() {
        return this.reportImped;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.pg;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l10 = this.productId;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.packageName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.logo;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.catelogId;
        int iHashCode6 = (((((iHashCode5 + (num == null ? 0 : num.hashCode())) * 31) + this.canReclaimCnt) * 31) + this.durationCanReclaimCnt) * 31;
        List<DurationTask> list = this.durationTaskList;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.offerUrl;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.mchRebateUrl;
        int iHashCode9 = (((iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.isChecked) * 31;
        String str7 = this.type;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.link;
        return ((((iHashCode10 + (str8 != null ? str8.hashCode() : 0)) * 31) + f.a(this.reportImped)) * 31) + f.a(this.h5duration);
    }

    public final int isChecked() {
        return this.isChecked;
    }

    public final void setChecked(int i10) {
        this.isChecked = i10;
    }

    public final void setLink(String str) {
        this.link = str;
    }

    public final void setReportImped(boolean z10) {
        this.reportImped = z10;
    }

    public final void setType(String str) {
        this.type = str;
    }

    @NotNull
    public String toString() {
        return "ProductData(pg=" + this.pg + ", productId=" + this.productId + ", title=" + this.title + ", packageName=" + this.packageName + ", logo=" + this.logo + ", catelogId=" + this.catelogId + ", canReclaimCnt=" + this.canReclaimCnt + ", durationCanReclaimCnt=" + this.durationCanReclaimCnt + ", durationTaskList=" + this.durationTaskList + ", offerUrl=" + this.offerUrl + ", mchRebateUrl=" + this.mchRebateUrl + ", isChecked=" + this.isChecked + ", type=" + this.type + ", link=" + this.link + ", reportImped=" + this.reportImped + ", h5duration=" + this.h5duration + ')';
    }

    public /* synthetic */ ProductData(String str, Long l10, String str2, String str3, String str4, Integer num, int i10, int i11, List list, String str5, String str6, int i12, String str7, String str8, boolean z10, boolean z11, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, l10, str2, str3, str4, num, (i13 & 64) != 0 ? 0 : i10, (i13 & 128) != 0 ? 0 : i11, list, str5, str6, (i13 & 2048) != 0 ? 0 : i12, str7, str8, (i13 & 16384) != 0 ? false : z10, (i13 & 32768) != 0 ? false : z11);
    }
}
