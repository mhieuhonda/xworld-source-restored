package pro.xworld.app.net.bean;

import androidx.compose.animation.f;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.sudcompress.archivers.zip.UnixStat;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;
import r7.e;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b1\b\u0086\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tHÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010 J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010:\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010;\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u0010=\u001a\u00020\u0013HÆ\u0003J¢\u0001\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001¢\u0006\u0002\u0010?J\u0013\u0010@\u001a\u00020\u00132\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\u000bHÖ\u0001J\t\u0010C\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R \u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001a\"\u0004\b#\u0010$R \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010$R\"\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b'\u0010 \"\u0004\b(\u0010)R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b-\u0010\u0017R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u0006D"}, d2 = {"Lpro/xworld/app/net/bean/StakeProduct;", "", "productId", "", "title", "", "packageName", TokenDetailActivity.TOKEN_LOGO, "imgs", "", "catelogId", "", "type", "link", "linkSource", FirebaseAnalytics.Param.SCORE, "", e.DEFAULT_BUILD_METHOD, "reportImped", "", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Long;Z)V", "getProductId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTitle", "()Ljava/lang/String;", "getPackageName", "getLogo", "getImgs", "()Ljava/util/List;", "getCatelogId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getType", "setType", "(Ljava/lang/String;)V", "getLink", "setLink", "getLinkSource", "setLinkSource", "(Ljava/lang/Integer;)V", "getScore", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getBuild", "getReportImped", "()Z", "setReportImped", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Long;Z)Lpro/xworld/app/net/bean/StakeProduct;", "equals", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class StakeProduct {

    @SerializedName(e.DEFAULT_BUILD_METHOD)
    private final Long build;

    @SerializedName("catelog_id")
    private final Integer catelogId;

    @SerializedName("imglist")
    private final List<String> imgs;

    @SerializedName("link")
    private String link;

    @SerializedName("link_source")
    private Integer linkSource;

    @SerializedName("image_url")
    private final String logo;

    @SerializedName("package_name")
    private final String packageName;

    @SerializedName("product_id")
    private final Long productId;
    private transient boolean reportImped;

    @SerializedName(FirebaseAnalytics.Param.SCORE)
    private final Float score;

    @SerializedName("title")
    private final String title;

    @SerializedName("type")
    private String type;

    public StakeProduct() {
        this(null, null, null, null, null, null, null, null, null, null, null, false, UnixStat.PERM_MASK, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StakeProduct copy$default(StakeProduct stakeProduct, Long l10, String str, String str2, String str3, List list, Integer num, String str4, String str5, Integer num2, Float f10, Long l11, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = stakeProduct.productId;
        }
        if ((i10 & 2) != 0) {
            str = stakeProduct.title;
        }
        if ((i10 & 4) != 0) {
            str2 = stakeProduct.packageName;
        }
        if ((i10 & 8) != 0) {
            str3 = stakeProduct.logo;
        }
        if ((i10 & 16) != 0) {
            list = stakeProduct.imgs;
        }
        if ((i10 & 32) != 0) {
            num = stakeProduct.catelogId;
        }
        if ((i10 & 64) != 0) {
            str4 = stakeProduct.type;
        }
        if ((i10 & 128) != 0) {
            str5 = stakeProduct.link;
        }
        if ((i10 & 256) != 0) {
            num2 = stakeProduct.linkSource;
        }
        if ((i10 & 512) != 0) {
            f10 = stakeProduct.score;
        }
        if ((i10 & 1024) != 0) {
            l11 = stakeProduct.build;
        }
        if ((i10 & 2048) != 0) {
            z10 = stakeProduct.reportImped;
        }
        Long l12 = l11;
        boolean z11 = z10;
        Integer num3 = num2;
        Float f11 = f10;
        String str6 = str4;
        String str7 = str5;
        List list2 = list;
        Integer num4 = num;
        return stakeProduct.copy(l10, str, str2, str3, list2, num4, str6, str7, num3, f11, l12, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Float getScore() {
        return this.score;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getBuild() {
        return this.build;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getReportImped() {
        return this.reportImped;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    public final List<String> component5() {
        return this.imgs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getCatelogId() {
        return this.catelogId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getLinkSource() {
        return this.linkSource;
    }

    @NotNull
    public final StakeProduct copy(Long productId, String title, String packageName, String logo, List<String> imgs, Integer catelogId, String type, String link, Integer linkSource, Float score, Long build, boolean reportImped) {
        return new StakeProduct(productId, title, packageName, logo, imgs, catelogId, type, link, linkSource, score, build, reportImped);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StakeProduct)) {
            return false;
        }
        StakeProduct stakeProduct = (StakeProduct) other;
        return Intrinsics.areEqual(this.productId, stakeProduct.productId) && Intrinsics.areEqual(this.title, stakeProduct.title) && Intrinsics.areEqual(this.packageName, stakeProduct.packageName) && Intrinsics.areEqual(this.logo, stakeProduct.logo) && Intrinsics.areEqual(this.imgs, stakeProduct.imgs) && Intrinsics.areEqual(this.catelogId, stakeProduct.catelogId) && Intrinsics.areEqual(this.type, stakeProduct.type) && Intrinsics.areEqual(this.link, stakeProduct.link) && Intrinsics.areEqual(this.linkSource, stakeProduct.linkSource) && Intrinsics.areEqual((Object) this.score, (Object) stakeProduct.score) && Intrinsics.areEqual(this.build, stakeProduct.build) && this.reportImped == stakeProduct.reportImped;
    }

    public final Long getBuild() {
        return this.build;
    }

    public final Integer getCatelogId() {
        return this.catelogId;
    }

    public final List<String> getImgs() {
        return this.imgs;
    }

    public final String getLink() {
        return this.link;
    }

    public final Integer getLinkSource() {
        return this.linkSource;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Long getProductId() {
        return this.productId;
    }

    public final boolean getReportImped() {
        return this.reportImped;
    }

    public final Float getScore() {
        return this.score;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        Long l10 = this.productId;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.packageName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.logo;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.imgs;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.catelogId;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.type;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.link;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.linkSource;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f10 = this.score;
        int iHashCode10 = (iHashCode9 + (f10 == null ? 0 : f10.hashCode())) * 31;
        Long l11 = this.build;
        return ((iHashCode10 + (l11 != null ? l11.hashCode() : 0)) * 31) + f.a(this.reportImped);
    }

    public final void setLink(String str) {
        this.link = str;
    }

    public final void setLinkSource(Integer num) {
        this.linkSource = num;
    }

    public final void setReportImped(boolean z10) {
        this.reportImped = z10;
    }

    public final void setType(String str) {
        this.type = str;
    }

    @NotNull
    public String toString() {
        return "StakeProduct(productId=" + this.productId + ", title=" + this.title + ", packageName=" + this.packageName + ", logo=" + this.logo + ", imgs=" + this.imgs + ", catelogId=" + this.catelogId + ", type=" + this.type + ", link=" + this.link + ", linkSource=" + this.linkSource + ", score=" + this.score + ", build=" + this.build + ", reportImped=" + this.reportImped + ')';
    }

    public StakeProduct(Long l10, String str, String str2, String str3, List<String> list, Integer num, String str4, String str5, Integer num2, Float f10, Long l11, boolean z10) {
        this.productId = l10;
        this.title = str;
        this.packageName = str2;
        this.logo = str3;
        this.imgs = list;
        this.catelogId = num;
        this.type = str4;
        this.link = str5;
        this.linkSource = num2;
        this.score = f10;
        this.build = l11;
        this.reportImped = z10;
    }

    public /* synthetic */ StakeProduct(Long l10, String str, String str2, String str3, List list, Integer num, String str4, String str5, Integer num2, Float f10, Long l11, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : l10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : list, (i10 & 32) != 0 ? null : num, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? null : num2, (i10 & 512) != 0 ? null : f10, (i10 & 1024) != 0 ? null : l11, (i10 & 2048) != 0 ? false : z10);
    }
}
