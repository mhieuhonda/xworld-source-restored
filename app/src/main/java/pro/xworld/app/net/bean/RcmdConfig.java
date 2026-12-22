package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010!\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jn\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0007HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010¨\u0006*"}, d2 = {"Lpro/xworld/app/net/bean/RcmdConfig;", "", "strategy", "", "scene", "titleKey", "itemShowType", "", "blockShowType", "multiPages", "", "title", "collectionUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getStrategy", "()Ljava/lang/String;", "getScene", "getTitleKey", "getItemShowType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBlockShowType", "getMultiPages", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTitle", "getCollectionUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lpro/xworld/app/net/bean/RcmdConfig;", "equals", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RcmdConfig {

    @SerializedName("block_show_type")
    private final Integer blockShowType;

    @SerializedName("collection_url")
    private final String collectionUrl;

    @SerializedName("item_show_type")
    private final Integer itemShowType;

    @SerializedName("multi_pages")
    private final Boolean multiPages;

    @SerializedName("scene")
    private final String scene;

    @SerializedName("strategy")
    private final String strategy;

    @SerializedName("title")
    private final String title;

    @SerializedName("title_key")
    private final String titleKey;

    public RcmdConfig() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ RcmdConfig copy$default(RcmdConfig rcmdConfig, String str, String str2, String str3, Integer num, Integer num2, Boolean bool, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = rcmdConfig.strategy;
        }
        if ((i10 & 2) != 0) {
            str2 = rcmdConfig.scene;
        }
        if ((i10 & 4) != 0) {
            str3 = rcmdConfig.titleKey;
        }
        if ((i10 & 8) != 0) {
            num = rcmdConfig.itemShowType;
        }
        if ((i10 & 16) != 0) {
            num2 = rcmdConfig.blockShowType;
        }
        if ((i10 & 32) != 0) {
            bool = rcmdConfig.multiPages;
        }
        if ((i10 & 64) != 0) {
            str4 = rcmdConfig.title;
        }
        if ((i10 & 128) != 0) {
            str5 = rcmdConfig.collectionUrl;
        }
        String str6 = str4;
        String str7 = str5;
        Integer num3 = num2;
        Boolean bool2 = bool;
        return rcmdConfig.copy(str, str2, str3, num, num3, bool2, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStrategy() {
        return this.strategy;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScene() {
        return this.scene;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitleKey() {
        return this.titleKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getItemShowType() {
        return this.itemShowType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getBlockShowType() {
        return this.blockShowType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getMultiPages() {
        return this.multiPages;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCollectionUrl() {
        return this.collectionUrl;
    }

    @NotNull
    public final RcmdConfig copy(String strategy, String scene, String titleKey, Integer itemShowType, Integer blockShowType, Boolean multiPages, String title, String collectionUrl) {
        return new RcmdConfig(strategy, scene, titleKey, itemShowType, blockShowType, multiPages, title, collectionUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RcmdConfig)) {
            return false;
        }
        RcmdConfig rcmdConfig = (RcmdConfig) other;
        return Intrinsics.areEqual(this.strategy, rcmdConfig.strategy) && Intrinsics.areEqual(this.scene, rcmdConfig.scene) && Intrinsics.areEqual(this.titleKey, rcmdConfig.titleKey) && Intrinsics.areEqual(this.itemShowType, rcmdConfig.itemShowType) && Intrinsics.areEqual(this.blockShowType, rcmdConfig.blockShowType) && Intrinsics.areEqual(this.multiPages, rcmdConfig.multiPages) && Intrinsics.areEqual(this.title, rcmdConfig.title) && Intrinsics.areEqual(this.collectionUrl, rcmdConfig.collectionUrl);
    }

    public final Integer getBlockShowType() {
        return this.blockShowType;
    }

    public final String getCollectionUrl() {
        return this.collectionUrl;
    }

    public final Integer getItemShowType() {
        return this.itemShowType;
    }

    public final Boolean getMultiPages() {
        return this.multiPages;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getStrategy() {
        return this.strategy;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleKey() {
        return this.titleKey;
    }

    public int hashCode() {
        String str = this.strategy;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.scene;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.titleKey;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.itemShowType;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.blockShowType;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.multiPages;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.collectionUrl;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RcmdConfig(strategy=" + this.strategy + ", scene=" + this.scene + ", titleKey=" + this.titleKey + ", itemShowType=" + this.itemShowType + ", blockShowType=" + this.blockShowType + ", multiPages=" + this.multiPages + ", title=" + this.title + ", collectionUrl=" + this.collectionUrl + ')';
    }

    public RcmdConfig(String str, String str2, String str3, Integer num, Integer num2, Boolean bool, String str4, String str5) {
        this.strategy = str;
        this.scene = str2;
        this.titleKey = str3;
        this.itemShowType = num;
        this.blockShowType = num2;
        this.multiPages = bool;
        this.title = str4;
        this.collectionUrl = str5;
    }

    public /* synthetic */ RcmdConfig(String str, String str2, String str3, Integer num, Integer num2, Boolean bool, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? 0 : num, (i10 & 16) != 0 ? 0 : num2, (i10 & 32) != 0 ? Boolean.FALSE : bool, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? null : str5);
    }
}
