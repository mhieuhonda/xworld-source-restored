package com.reown.android.internal.common.modal.data.network.model;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0083\u0001\u0010'\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006."}, d2 = {"Lcom/reown/android/internal/common/modal/data/network/model/WalletDTO;", "", "id", "", "name", "homePage", "imageId", "order", "mobileLink", "desktopLink", "webappLink", "appStore", "playStore", "linkMode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getHomePage", "getImageId", "getOrder", "getMobileLink", "getDesktopLink", "getWebappLink", "getAppStore", "getPlayStore", "getLinkMode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WalletDTO {
    private final String appStore;
    private final String desktopLink;

    @NotNull
    private final String homePage;

    @NotNull
    private final String id;

    @NotNull
    private final String imageId;
    private final String linkMode;
    private final String mobileLink;

    @NotNull
    private final String name;

    @NotNull
    private final String order;
    private final String playStore;
    private final String webappLink;

    public WalletDTO(@Json(name = "id") @NotNull String id2, @Json(name = "name") @NotNull String name, @Json(name = "homepage") @NotNull String homePage, @Json(name = "image_id") @NotNull String imageId, @Json(name = "order") @NotNull String order, @Json(name = "mobile_link") String str, @Json(name = "desktop_link") String str2, @Json(name = "webapp_link") String str3, @Json(name = "app_store") String str4, @Json(name = "play_store") String str5, @Json(name = "link_mode") String str6) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(homePage, "homePage");
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Intrinsics.checkNotNullParameter(order, "order");
        this.id = id2;
        this.name = name;
        this.homePage = homePage;
        this.imageId = imageId;
        this.order = order;
        this.mobileLink = str;
        this.desktopLink = str2;
        this.webappLink = str3;
        this.appStore = str4;
        this.playStore = str5;
        this.linkMode = str6;
    }

    public static /* synthetic */ WalletDTO copy$default(WalletDTO walletDTO, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = walletDTO.id;
        }
        if ((i10 & 2) != 0) {
            str2 = walletDTO.name;
        }
        if ((i10 & 4) != 0) {
            str3 = walletDTO.homePage;
        }
        if ((i10 & 8) != 0) {
            str4 = walletDTO.imageId;
        }
        if ((i10 & 16) != 0) {
            str5 = walletDTO.order;
        }
        if ((i10 & 32) != 0) {
            str6 = walletDTO.mobileLink;
        }
        if ((i10 & 64) != 0) {
            str7 = walletDTO.desktopLink;
        }
        if ((i10 & 128) != 0) {
            str8 = walletDTO.webappLink;
        }
        if ((i10 & 256) != 0) {
            str9 = walletDTO.appStore;
        }
        if ((i10 & 512) != 0) {
            str10 = walletDTO.playStore;
        }
        if ((i10 & 1024) != 0) {
            str11 = walletDTO.linkMode;
        }
        String str12 = str10;
        String str13 = str11;
        String str14 = str8;
        String str15 = str9;
        String str16 = str6;
        String str17 = str7;
        String str18 = str5;
        String str19 = str3;
        return walletDTO.copy(str, str2, str19, str4, str18, str16, str17, str14, str15, str12, str13);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPlayStore() {
        return this.playStore;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getLinkMode() {
        return this.linkMode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHomePage() {
        return this.homePage;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMobileLink() {
        return this.mobileLink;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDesktopLink() {
        return this.desktopLink;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getWebappLink() {
        return this.webappLink;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAppStore() {
        return this.appStore;
    }

    @NotNull
    public final WalletDTO copy(@Json(name = "id") @NotNull String id2, @Json(name = "name") @NotNull String name, @Json(name = "homepage") @NotNull String homePage, @Json(name = "image_id") @NotNull String imageId, @Json(name = "order") @NotNull String order, @Json(name = "mobile_link") String mobileLink, @Json(name = "desktop_link") String desktopLink, @Json(name = "webapp_link") String webappLink, @Json(name = "app_store") String appStore, @Json(name = "play_store") String playStore, @Json(name = "link_mode") String linkMode) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(homePage, "homePage");
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Intrinsics.checkNotNullParameter(order, "order");
        return new WalletDTO(id2, name, homePage, imageId, order, mobileLink, desktopLink, webappLink, appStore, playStore, linkMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletDTO)) {
            return false;
        }
        WalletDTO walletDTO = (WalletDTO) other;
        return Intrinsics.areEqual(this.id, walletDTO.id) && Intrinsics.areEqual(this.name, walletDTO.name) && Intrinsics.areEqual(this.homePage, walletDTO.homePage) && Intrinsics.areEqual(this.imageId, walletDTO.imageId) && Intrinsics.areEqual(this.order, walletDTO.order) && Intrinsics.areEqual(this.mobileLink, walletDTO.mobileLink) && Intrinsics.areEqual(this.desktopLink, walletDTO.desktopLink) && Intrinsics.areEqual(this.webappLink, walletDTO.webappLink) && Intrinsics.areEqual(this.appStore, walletDTO.appStore) && Intrinsics.areEqual(this.playStore, walletDTO.playStore) && Intrinsics.areEqual(this.linkMode, walletDTO.linkMode);
    }

    public final String getAppStore() {
        return this.appStore;
    }

    public final String getDesktopLink() {
        return this.desktopLink;
    }

    @NotNull
    public final String getHomePage() {
        return this.homePage;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImageId() {
        return this.imageId;
    }

    public final String getLinkMode() {
        return this.linkMode;
    }

    public final String getMobileLink() {
        return this.mobileLink;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getOrder() {
        return this.order;
    }

    public final String getPlayStore() {
        return this.playStore;
    }

    public final String getWebappLink() {
        return this.webappLink;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.homePage.hashCode()) * 31) + this.imageId.hashCode()) * 31) + this.order.hashCode()) * 31;
        String str = this.mobileLink;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.desktopLink;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.webappLink;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.appStore;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.playStore;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.linkMode;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WalletDTO(id=" + this.id + ", name=" + this.name + ", homePage=" + this.homePage + ", imageId=" + this.imageId + ", order=" + this.order + ", mobileLink=" + this.mobileLink + ", desktopLink=" + this.desktopLink + ", webappLink=" + this.webappLink + ", appStore=" + this.appStore + ", playStore=" + this.playStore + ", linkMode=" + this.linkMode + ")";
    }
}
