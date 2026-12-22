package com.reown.android.internal.common.explorer.data.network.model;

import androidx.compose.animation.f;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0001\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010 \u001a\u00020\rHÆ\u0003JY\u0010!\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0003\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010\"\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0019¨\u0006'"}, d2 = {"Lcom/reown/android/internal/common/explorer/data/network/model/NotifyConfigDataDTO;", "", "name", "", "homepage", "description", "dappUrl", "imageUrl", "Lcom/reown/android/internal/common/explorer/data/network/model/ImageUrlDTO;", "notificationTypes", "", "Lcom/reown/android/internal/common/explorer/data/network/model/NotificationTypeDTO;", "isVerified", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/explorer/data/network/model/ImageUrlDTO;Ljava/util/List;Z)V", "getName", "()Ljava/lang/String;", "getHomepage", "getDescription", "getDappUrl", "getImageUrl", "()Lcom/reown/android/internal/common/explorer/data/network/model/ImageUrlDTO;", "getNotificationTypes", "()Ljava/util/List;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NotifyConfigDataDTO {

    @NotNull
    private final String dappUrl;

    @NotNull
    private final String description;
    private final String homepage;
    private final ImageUrlDTO imageUrl;
    private final boolean isVerified;

    @NotNull
    private final String name;

    @NotNull
    private final List<NotificationTypeDTO> notificationTypes;

    public NotifyConfigDataDTO(@Json(name = "name") @NotNull String name, @Json(name = "homepage") String str, @Json(name = "description") @NotNull String description, @Json(name = "dapp_url") @NotNull String dappUrl, @Json(name = "image_url") ImageUrlDTO imageUrlDTO, @Json(name = "notificationTypes") @NotNull List<NotificationTypeDTO> notificationTypes, @Json(name = "isVerified") boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(dappUrl, "dappUrl");
        Intrinsics.checkNotNullParameter(notificationTypes, "notificationTypes");
        this.name = name;
        this.homepage = str;
        this.description = description;
        this.dappUrl = dappUrl;
        this.imageUrl = imageUrlDTO;
        this.notificationTypes = notificationTypes;
        this.isVerified = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NotifyConfigDataDTO copy$default(NotifyConfigDataDTO notifyConfigDataDTO, String str, String str2, String str3, String str4, ImageUrlDTO imageUrlDTO, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = notifyConfigDataDTO.name;
        }
        if ((i10 & 2) != 0) {
            str2 = notifyConfigDataDTO.homepage;
        }
        if ((i10 & 4) != 0) {
            str3 = notifyConfigDataDTO.description;
        }
        if ((i10 & 8) != 0) {
            str4 = notifyConfigDataDTO.dappUrl;
        }
        if ((i10 & 16) != 0) {
            imageUrlDTO = notifyConfigDataDTO.imageUrl;
        }
        if ((i10 & 32) != 0) {
            list = notifyConfigDataDTO.notificationTypes;
        }
        if ((i10 & 64) != 0) {
            z10 = notifyConfigDataDTO.isVerified;
        }
        List list2 = list;
        boolean z11 = z10;
        ImageUrlDTO imageUrlDTO2 = imageUrlDTO;
        String str5 = str3;
        return notifyConfigDataDTO.copy(str, str2, str5, str4, imageUrlDTO2, list2, z11);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHomepage() {
        return this.homepage;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDappUrl() {
        return this.dappUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ImageUrlDTO getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final List<NotificationTypeDTO> component6() {
        return this.notificationTypes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsVerified() {
        return this.isVerified;
    }

    @NotNull
    public final NotifyConfigDataDTO copy(@Json(name = "name") @NotNull String name, @Json(name = "homepage") String homepage, @Json(name = "description") @NotNull String description, @Json(name = "dapp_url") @NotNull String dappUrl, @Json(name = "image_url") ImageUrlDTO imageUrl, @Json(name = "notificationTypes") @NotNull List<NotificationTypeDTO> notificationTypes, @Json(name = "isVerified") boolean isVerified) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(dappUrl, "dappUrl");
        Intrinsics.checkNotNullParameter(notificationTypes, "notificationTypes");
        return new NotifyConfigDataDTO(name, homepage, description, dappUrl, imageUrl, notificationTypes, isVerified);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotifyConfigDataDTO)) {
            return false;
        }
        NotifyConfigDataDTO notifyConfigDataDTO = (NotifyConfigDataDTO) other;
        return Intrinsics.areEqual(this.name, notifyConfigDataDTO.name) && Intrinsics.areEqual(this.homepage, notifyConfigDataDTO.homepage) && Intrinsics.areEqual(this.description, notifyConfigDataDTO.description) && Intrinsics.areEqual(this.dappUrl, notifyConfigDataDTO.dappUrl) && Intrinsics.areEqual(this.imageUrl, notifyConfigDataDTO.imageUrl) && Intrinsics.areEqual(this.notificationTypes, notifyConfigDataDTO.notificationTypes) && this.isVerified == notifyConfigDataDTO.isVerified;
    }

    @NotNull
    public final String getDappUrl() {
        return this.dappUrl;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final String getHomepage() {
        return this.homepage;
    }

    public final ImageUrlDTO getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<NotificationTypeDTO> getNotificationTypes() {
        return this.notificationTypes;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        String str = this.homepage;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.description.hashCode()) * 31) + this.dappUrl.hashCode()) * 31;
        ImageUrlDTO imageUrlDTO = this.imageUrl;
        return ((((iHashCode2 + (imageUrlDTO != null ? imageUrlDTO.hashCode() : 0)) * 31) + this.notificationTypes.hashCode()) * 31) + f.a(this.isVerified);
    }

    public final boolean isVerified() {
        return this.isVerified;
    }

    @NotNull
    public String toString() {
        return "NotifyConfigDataDTO(name=" + this.name + ", homepage=" + this.homepage + ", description=" + this.description + ", dappUrl=" + this.dappUrl + ", imageUrl=" + this.imageUrl + ", notificationTypes=" + this.notificationTypes + ", isVerified=" + this.isVerified + ")";
    }
}
