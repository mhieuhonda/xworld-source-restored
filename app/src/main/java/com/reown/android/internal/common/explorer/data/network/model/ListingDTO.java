package com.reown.android.internal.common.explorer.data.network.model;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import com.tapjoy.TapjoyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÓ\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0010\u0012\u0010\b\u0001\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\b\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0016\u0012\u000e\b\u0001\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\b\u0012\b\b\u0001\u0010\u0019\u001a\u00020\u001a\u0012\b\b\u0001\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u000eHÆ\u0003J\t\u0010@\u001a\u00020\u0010HÆ\u0003J\u0011\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\bHÆ\u0003J\t\u0010B\u001a\u00020\u0014HÆ\u0003J\t\u0010C\u001a\u00020\u0016HÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00180\bHÆ\u0003J\t\u0010E\u001a\u00020\u001aHÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003JÕ\u0001\u0010G\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0003\u0010\u000b\u001a\u00020\u00032\b\b\u0003\u0010\f\u001a\u00020\u00032\b\b\u0003\u0010\r\u001a\u00020\u000e2\b\b\u0003\u0010\u000f\u001a\u00020\u00102\u0010\b\u0003\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\b2\b\b\u0003\u0010\u0013\u001a\u00020\u00142\b\b\u0003\u0010\u0015\u001a\u00020\u00162\u000e\b\u0003\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\b2\b\b\u0003\u0010\u0019\u001a\u00020\u001a2\b\b\u0003\u0010\u001b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010K\u001a\u00020LHÖ\u0001J\t\u0010M\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010$R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001f¨\u0006N"}, d2 = {"Lcom/reown/android/internal/common/explorer/data/network/model/ListingDTO;", "", "id", "", "name", "description", "homepage", "chains", "", "versions", "sdks", "appType", "imageId", "imageUrl", "Lcom/reown/android/internal/common/explorer/data/network/model/ImageUrlDTO;", TapjoyConstants.TJC_APP_PLACEMENT, "Lcom/reown/android/internal/common/explorer/data/network/model/AppDTO;", "injected", "Lcom/reown/android/internal/common/explorer/data/network/model/InjectedDTO;", "mobile", "Lcom/reown/android/internal/common/explorer/data/network/model/MobileDTO;", "desktop", "Lcom/reown/android/internal/common/explorer/data/network/model/DesktopDTO;", "supportedStandards", "Lcom/reown/android/internal/common/explorer/data/network/model/SupportedStandardDTO;", "metadata", "Lcom/reown/android/internal/common/explorer/data/network/model/MetadataDTO;", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/explorer/data/network/model/ImageUrlDTO;Lcom/reown/android/internal/common/explorer/data/network/model/AppDTO;Ljava/util/List;Lcom/reown/android/internal/common/explorer/data/network/model/MobileDTO;Lcom/reown/android/internal/common/explorer/data/network/model/DesktopDTO;Ljava/util/List;Lcom/reown/android/internal/common/explorer/data/network/model/MetadataDTO;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getDescription", "getHomepage", "getChains", "()Ljava/util/List;", "getVersions", "getSdks", "getAppType", "getImageId", "getImageUrl", "()Lcom/reown/android/internal/common/explorer/data/network/model/ImageUrlDTO;", "getApp", "()Lcom/reown/android/internal/common/explorer/data/network/model/AppDTO;", "getInjected", "getMobile", "()Lcom/reown/android/internal/common/explorer/data/network/model/MobileDTO;", "getDesktop", "()Lcom/reown/android/internal/common/explorer/data/network/model/DesktopDTO;", "getSupportedStandards", "getMetadata", "()Lcom/reown/android/internal/common/explorer/data/network/model/MetadataDTO;", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ListingDTO {

    @NotNull
    private final AppDTO app;

    @NotNull
    private final String appType;

    @NotNull
    private final List<String> chains;
    private final String description;

    @NotNull
    private final DesktopDTO desktop;

    @NotNull
    private final String homepage;

    @NotNull
    private final String id;

    @NotNull
    private final String imageId;

    @NotNull
    private final ImageUrlDTO imageUrl;
    private final List<InjectedDTO> injected;

    @NotNull
    private final MetadataDTO metadata;

    @NotNull
    private final MobileDTO mobile;

    @NotNull
    private final String name;

    @NotNull
    private final List<String> sdks;

    @NotNull
    private final List<SupportedStandardDTO> supportedStandards;

    @NotNull
    private final String updatedAt;

    @NotNull
    private final List<String> versions;

    public ListingDTO(@Json(name = "id") @NotNull String id2, @Json(name = "name") @NotNull String name, @Json(name = "description") String str, @Json(name = "homepage") @NotNull String homepage, @Json(name = "chains") @NotNull List<String> chains, @Json(name = "versions") @NotNull List<String> versions, @Json(name = "sdks") @NotNull List<String> sdks, @Json(name = "app_type") @NotNull String appType, @Json(name = "image_id") @NotNull String imageId, @Json(name = "image_url") @NotNull ImageUrlDTO imageUrl, @Json(name = TapjoyConstants.TJC_APP_PLACEMENT) @NotNull AppDTO app2, @Json(name = "injected") List<InjectedDTO> list, @Json(name = "mobile") @NotNull MobileDTO mobile, @Json(name = "desktop") @NotNull DesktopDTO desktop, @Json(name = "supported_standards") @NotNull List<SupportedStandardDTO> supportedStandards, @Json(name = "metadata") @NotNull MetadataDTO metadata, @Json(name = "updatedAt") @NotNull String updatedAt) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(homepage, "homepage");
        Intrinsics.checkNotNullParameter(chains, "chains");
        Intrinsics.checkNotNullParameter(versions, "versions");
        Intrinsics.checkNotNullParameter(sdks, "sdks");
        Intrinsics.checkNotNullParameter(appType, "appType");
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(desktop, "desktop");
        Intrinsics.checkNotNullParameter(supportedStandards, "supportedStandards");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.id = id2;
        this.name = name;
        this.description = str;
        this.homepage = homepage;
        this.chains = chains;
        this.versions = versions;
        this.sdks = sdks;
        this.appType = appType;
        this.imageId = imageId;
        this.imageUrl = imageUrl;
        this.app = app2;
        this.injected = list;
        this.mobile = mobile;
        this.desktop = desktop;
        this.supportedStandards = supportedStandards;
        this.metadata = metadata;
        this.updatedAt = updatedAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ListingDTO copy$default(ListingDTO listingDTO, String str, String str2, String str3, String str4, List list, List list2, List list3, String str5, String str6, ImageUrlDTO imageUrlDTO, AppDTO appDTO, List list4, MobileDTO mobileDTO, DesktopDTO desktopDTO, List list5, MetadataDTO metadataDTO, String str7, int i10, Object obj) {
        String str8;
        MetadataDTO metadataDTO2;
        String str9;
        ListingDTO listingDTO2;
        List list6;
        String str10;
        String str11;
        String str12;
        List list7;
        List list8;
        List list9;
        String str13;
        String str14;
        ImageUrlDTO imageUrlDTO2;
        AppDTO appDTO2;
        List list10;
        MobileDTO mobileDTO2;
        DesktopDTO desktopDTO2;
        String str15 = (i10 & 1) != 0 ? listingDTO.id : str;
        String str16 = (i10 & 2) != 0 ? listingDTO.name : str2;
        String str17 = (i10 & 4) != 0 ? listingDTO.description : str3;
        String str18 = (i10 & 8) != 0 ? listingDTO.homepage : str4;
        List list11 = (i10 & 16) != 0 ? listingDTO.chains : list;
        List list12 = (i10 & 32) != 0 ? listingDTO.versions : list2;
        List list13 = (i10 & 64) != 0 ? listingDTO.sdks : list3;
        String str19 = (i10 & 128) != 0 ? listingDTO.appType : str5;
        String str20 = (i10 & 256) != 0 ? listingDTO.imageId : str6;
        ImageUrlDTO imageUrlDTO3 = (i10 & 512) != 0 ? listingDTO.imageUrl : imageUrlDTO;
        AppDTO appDTO3 = (i10 & 1024) != 0 ? listingDTO.app : appDTO;
        List list14 = (i10 & 2048) != 0 ? listingDTO.injected : list4;
        MobileDTO mobileDTO3 = (i10 & 4096) != 0 ? listingDTO.mobile : mobileDTO;
        DesktopDTO desktopDTO3 = (i10 & 8192) != 0 ? listingDTO.desktop : desktopDTO;
        String str21 = str15;
        List list15 = (i10 & 16384) != 0 ? listingDTO.supportedStandards : list5;
        MetadataDTO metadataDTO3 = (i10 & 32768) != 0 ? listingDTO.metadata : metadataDTO;
        if ((i10 & 65536) != 0) {
            metadataDTO2 = metadataDTO3;
            str8 = listingDTO.updatedAt;
            list6 = list15;
            str10 = str16;
            str11 = str17;
            str12 = str18;
            list7 = list11;
            list8 = list12;
            list9 = list13;
            str13 = str19;
            str14 = str20;
            imageUrlDTO2 = imageUrlDTO3;
            appDTO2 = appDTO3;
            list10 = list14;
            mobileDTO2 = mobileDTO3;
            desktopDTO2 = desktopDTO3;
            str9 = str21;
            listingDTO2 = listingDTO;
        } else {
            str8 = str7;
            metadataDTO2 = metadataDTO3;
            str9 = str21;
            listingDTO2 = listingDTO;
            list6 = list15;
            str10 = str16;
            str11 = str17;
            str12 = str18;
            list7 = list11;
            list8 = list12;
            list9 = list13;
            str13 = str19;
            str14 = str20;
            imageUrlDTO2 = imageUrlDTO3;
            appDTO2 = appDTO3;
            list10 = list14;
            mobileDTO2 = mobileDTO3;
            desktopDTO2 = desktopDTO3;
        }
        return listingDTO2.copy(str9, str10, str11, str12, list7, list8, list9, str13, str14, imageUrlDTO2, appDTO2, list10, mobileDTO2, desktopDTO2, list6, metadataDTO2, str8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ImageUrlDTO getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final AppDTO getApp() {
        return this.app;
    }

    public final List<InjectedDTO> component12() {
        return this.injected;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final MobileDTO getMobile() {
        return this.mobile;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final DesktopDTO getDesktop() {
        return this.desktop;
    }

    @NotNull
    public final List<SupportedStandardDTO> component15() {
        return this.supportedStandards;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final MetadataDTO getMetadata() {
        return this.metadata;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHomepage() {
        return this.homepage;
    }

    @NotNull
    public final List<String> component5() {
        return this.chains;
    }

    @NotNull
    public final List<String> component6() {
        return this.versions;
    }

    @NotNull
    public final List<String> component7() {
        return this.sdks;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAppType() {
        return this.appType;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    @NotNull
    public final ListingDTO copy(@Json(name = "id") @NotNull String id2, @Json(name = "name") @NotNull String name, @Json(name = "description") String description, @Json(name = "homepage") @NotNull String homepage, @Json(name = "chains") @NotNull List<String> chains, @Json(name = "versions") @NotNull List<String> versions, @Json(name = "sdks") @NotNull List<String> sdks, @Json(name = "app_type") @NotNull String appType, @Json(name = "image_id") @NotNull String imageId, @Json(name = "image_url") @NotNull ImageUrlDTO imageUrl, @Json(name = TapjoyConstants.TJC_APP_PLACEMENT) @NotNull AppDTO app2, @Json(name = "injected") List<InjectedDTO> injected, @Json(name = "mobile") @NotNull MobileDTO mobile, @Json(name = "desktop") @NotNull DesktopDTO desktop, @Json(name = "supported_standards") @NotNull List<SupportedStandardDTO> supportedStandards, @Json(name = "metadata") @NotNull MetadataDTO metadata, @Json(name = "updatedAt") @NotNull String updatedAt) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(homepage, "homepage");
        Intrinsics.checkNotNullParameter(chains, "chains");
        Intrinsics.checkNotNullParameter(versions, "versions");
        Intrinsics.checkNotNullParameter(sdks, "sdks");
        Intrinsics.checkNotNullParameter(appType, "appType");
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(desktop, "desktop");
        Intrinsics.checkNotNullParameter(supportedStandards, "supportedStandards");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new ListingDTO(id2, name, description, homepage, chains, versions, sdks, appType, imageId, imageUrl, app2, injected, mobile, desktop, supportedStandards, metadata, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListingDTO)) {
            return false;
        }
        ListingDTO listingDTO = (ListingDTO) other;
        return Intrinsics.areEqual(this.id, listingDTO.id) && Intrinsics.areEqual(this.name, listingDTO.name) && Intrinsics.areEqual(this.description, listingDTO.description) && Intrinsics.areEqual(this.homepage, listingDTO.homepage) && Intrinsics.areEqual(this.chains, listingDTO.chains) && Intrinsics.areEqual(this.versions, listingDTO.versions) && Intrinsics.areEqual(this.sdks, listingDTO.sdks) && Intrinsics.areEqual(this.appType, listingDTO.appType) && Intrinsics.areEqual(this.imageId, listingDTO.imageId) && Intrinsics.areEqual(this.imageUrl, listingDTO.imageUrl) && Intrinsics.areEqual(this.app, listingDTO.app) && Intrinsics.areEqual(this.injected, listingDTO.injected) && Intrinsics.areEqual(this.mobile, listingDTO.mobile) && Intrinsics.areEqual(this.desktop, listingDTO.desktop) && Intrinsics.areEqual(this.supportedStandards, listingDTO.supportedStandards) && Intrinsics.areEqual(this.metadata, listingDTO.metadata) && Intrinsics.areEqual(this.updatedAt, listingDTO.updatedAt);
    }

    @NotNull
    public final AppDTO getApp() {
        return this.app;
    }

    @NotNull
    public final String getAppType() {
        return this.appType;
    }

    @NotNull
    public final List<String> getChains() {
        return this.chains;
    }

    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final DesktopDTO getDesktop() {
        return this.desktop;
    }

    @NotNull
    public final String getHomepage() {
        return this.homepage;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImageId() {
        return this.imageId;
    }

    @NotNull
    public final ImageUrlDTO getImageUrl() {
        return this.imageUrl;
    }

    public final List<InjectedDTO> getInjected() {
        return this.injected;
    }

    @NotNull
    public final MetadataDTO getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final MobileDTO getMobile() {
        return this.mobile;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<String> getSdks() {
        return this.sdks;
    }

    @NotNull
    public final List<SupportedStandardDTO> getSupportedStandards() {
        return this.supportedStandards;
    }

    @NotNull
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    @NotNull
    public final List<String> getVersions() {
        return this.versions;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.name.hashCode()) * 31;
        String str = this.description;
        int iHashCode2 = (((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.homepage.hashCode()) * 31) + this.chains.hashCode()) * 31) + this.versions.hashCode()) * 31) + this.sdks.hashCode()) * 31) + this.appType.hashCode()) * 31) + this.imageId.hashCode()) * 31) + this.imageUrl.hashCode()) * 31) + this.app.hashCode()) * 31;
        List<InjectedDTO> list = this.injected;
        return ((((((((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.mobile.hashCode()) * 31) + this.desktop.hashCode()) * 31) + this.supportedStandards.hashCode()) * 31) + this.metadata.hashCode()) * 31) + this.updatedAt.hashCode();
    }

    @NotNull
    public String toString() {
        return "ListingDTO(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", homepage=" + this.homepage + ", chains=" + this.chains + ", versions=" + this.versions + ", sdks=" + this.sdks + ", appType=" + this.appType + ", imageId=" + this.imageId + ", imageUrl=" + this.imageUrl + ", app=" + this.app + ", injected=" + this.injected + ", mobile=" + this.mobile + ", desktop=" + this.desktop + ", supportedStandards=" + this.supportedStandards + ", metadata=" + this.metadata + ", updatedAt=" + this.updatedAt + ")";
    }
}
