package com.reown.android.internal.common.explorer.data.network.model;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import com.tapjoy.TapjoyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/reown/android/internal/common/explorer/data/network/model/WalletDTO;", "", "id", "", "name", "description", "homePage", "imageId", "mobile", "Lcom/reown/android/internal/common/explorer/data/network/model/MobileDTO;", TapjoyConstants.TJC_APP_PLACEMENT, "Lcom/reown/android/internal/common/explorer/data/network/model/AppDTO;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/explorer/data/network/model/MobileDTO;Lcom/reown/android/internal/common/explorer/data/network/model/AppDTO;)V", "getId", "()Ljava/lang/String;", "getName", "getDescription", "getHomePage", "getImageId", "getMobile", "()Lcom/reown/android/internal/common/explorer/data/network/model/MobileDTO;", "getApp", "()Lcom/reown/android/internal/common/explorer/data/network/model/AppDTO;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WalletDTO {

    @NotNull
    private final AppDTO app;
    private final String description;

    @NotNull
    private final String homePage;

    @NotNull
    private final String id;

    @NotNull
    private final String imageId;

    @NotNull
    private final MobileDTO mobile;

    @NotNull
    private final String name;

    public WalletDTO(@Json(name = "id") @NotNull String id2, @Json(name = "name") @NotNull String name, @Json(name = "description") String str, @Json(name = "homepage") @NotNull String homePage, @Json(name = "image_id") @NotNull String imageId, @Json(name = "mobile") @NotNull MobileDTO mobile, @Json(name = TapjoyConstants.TJC_APP_PLACEMENT) @NotNull AppDTO app2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(homePage, "homePage");
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(app2, "app");
        this.id = id2;
        this.name = name;
        this.description = str;
        this.homePage = homePage;
        this.imageId = imageId;
        this.mobile = mobile;
        this.app = app2;
    }

    public static /* synthetic */ WalletDTO copy$default(WalletDTO walletDTO, String str, String str2, String str3, String str4, String str5, MobileDTO mobileDTO, AppDTO appDTO, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = walletDTO.id;
        }
        if ((i10 & 2) != 0) {
            str2 = walletDTO.name;
        }
        if ((i10 & 4) != 0) {
            str3 = walletDTO.description;
        }
        if ((i10 & 8) != 0) {
            str4 = walletDTO.homePage;
        }
        if ((i10 & 16) != 0) {
            str5 = walletDTO.imageId;
        }
        if ((i10 & 32) != 0) {
            mobileDTO = walletDTO.mobile;
        }
        if ((i10 & 64) != 0) {
            appDTO = walletDTO.app;
        }
        MobileDTO mobileDTO2 = mobileDTO;
        AppDTO appDTO2 = appDTO;
        String str6 = str5;
        String str7 = str3;
        return walletDTO.copy(str, str2, str7, str4, str6, mobileDTO2, appDTO2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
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
    public final String getHomePage() {
        return this.homePage;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MobileDTO getMobile() {
        return this.mobile;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final AppDTO getApp() {
        return this.app;
    }

    @NotNull
    public final WalletDTO copy(@Json(name = "id") @NotNull String id2, @Json(name = "name") @NotNull String name, @Json(name = "description") String description, @Json(name = "homepage") @NotNull String homePage, @Json(name = "image_id") @NotNull String imageId, @Json(name = "mobile") @NotNull MobileDTO mobile, @Json(name = TapjoyConstants.TJC_APP_PLACEMENT) @NotNull AppDTO app2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(homePage, "homePage");
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(app2, "app");
        return new WalletDTO(id2, name, description, homePage, imageId, mobile, app2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletDTO)) {
            return false;
        }
        WalletDTO walletDTO = (WalletDTO) other;
        return Intrinsics.areEqual(this.id, walletDTO.id) && Intrinsics.areEqual(this.name, walletDTO.name) && Intrinsics.areEqual(this.description, walletDTO.description) && Intrinsics.areEqual(this.homePage, walletDTO.homePage) && Intrinsics.areEqual(this.imageId, walletDTO.imageId) && Intrinsics.areEqual(this.mobile, walletDTO.mobile) && Intrinsics.areEqual(this.app, walletDTO.app);
    }

    @NotNull
    public final AppDTO getApp() {
        return this.app;
    }

    public final String getDescription() {
        return this.description;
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

    @NotNull
    public final MobileDTO getMobile() {
        return this.mobile;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.name.hashCode()) * 31;
        String str = this.description;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.homePage.hashCode()) * 31) + this.imageId.hashCode()) * 31) + this.mobile.hashCode()) * 31) + this.app.hashCode();
    }

    @NotNull
    public String toString() {
        return "WalletDTO(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", homePage=" + this.homePage + ", imageId=" + this.imageId + ", mobile=" + this.mobile + ", app=" + this.app + ")";
    }
}
