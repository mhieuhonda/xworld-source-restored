package com.reown.android.internal.common.explorer.data.network.model;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0019Jl\u0010#\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019¨\u0006+"}, d2 = {"Lcom/reown/android/internal/common/explorer/data/network/model/ProjectDTO;", "", "id", "", "name", "homepage", "imageId", "description", "imageUrl", "Lcom/reown/android/internal/common/explorer/data/network/model/ImageUrlDTO;", "dappUrl", "order", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/explorer/data/network/model/ImageUrlDTO;Ljava/lang/String;Ljava/lang/Long;)V", "getId", "()Ljava/lang/String;", "getName", "getHomepage", "getImageId", "getDescription", "getImageUrl", "()Lcom/reown/android/internal/common/explorer/data/network/model/ImageUrlDTO;", "getDappUrl", "getOrder", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/explorer/data/network/model/ImageUrlDTO;Ljava/lang/String;Ljava/lang/Long;)Lcom/reown/android/internal/common/explorer/data/network/model/ProjectDTO;", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProjectDTO {
    private final String dappUrl;
    private final String description;
    private final String homepage;

    @NotNull
    private final String id;
    private final String imageId;
    private final ImageUrlDTO imageUrl;
    private final String name;
    private final Long order;

    public ProjectDTO(@Json(name = "id") @NotNull String id2, @Json(name = "name") String str, @Json(name = "homepage") String str2, @Json(name = "image_id") String str3, @Json(name = "description") String str4, @Json(name = "image_url") ImageUrlDTO imageUrlDTO, @Json(name = "dapp_url") String str5, @Json(name = "order") Long l10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.id = id2;
        this.name = str;
        this.homepage = str2;
        this.imageId = str3;
        this.description = str4;
        this.imageUrl = imageUrlDTO;
        this.dappUrl = str5;
        this.order = l10;
    }

    public static /* synthetic */ ProjectDTO copy$default(ProjectDTO projectDTO, String str, String str2, String str3, String str4, String str5, ImageUrlDTO imageUrlDTO, String str6, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = projectDTO.id;
        }
        if ((i10 & 2) != 0) {
            str2 = projectDTO.name;
        }
        if ((i10 & 4) != 0) {
            str3 = projectDTO.homepage;
        }
        if ((i10 & 8) != 0) {
            str4 = projectDTO.imageId;
        }
        if ((i10 & 16) != 0) {
            str5 = projectDTO.description;
        }
        if ((i10 & 32) != 0) {
            imageUrlDTO = projectDTO.imageUrl;
        }
        if ((i10 & 64) != 0) {
            str6 = projectDTO.dappUrl;
        }
        if ((i10 & 128) != 0) {
            l10 = projectDTO.order;
        }
        String str7 = str6;
        Long l11 = l10;
        String str8 = str5;
        ImageUrlDTO imageUrlDTO2 = imageUrlDTO;
        return projectDTO.copy(str, str2, str3, str4, str8, imageUrlDTO2, str7, l11);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHomepage() {
        return this.homepage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ImageUrlDTO getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDappUrl() {
        return this.dappUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getOrder() {
        return this.order;
    }

    @NotNull
    public final ProjectDTO copy(@Json(name = "id") @NotNull String id2, @Json(name = "name") String name, @Json(name = "homepage") String homepage, @Json(name = "image_id") String imageId, @Json(name = "description") String description, @Json(name = "image_url") ImageUrlDTO imageUrl, @Json(name = "dapp_url") String dappUrl, @Json(name = "order") Long order) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return new ProjectDTO(id2, name, homepage, imageId, description, imageUrl, dappUrl, order);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProjectDTO)) {
            return false;
        }
        ProjectDTO projectDTO = (ProjectDTO) other;
        return Intrinsics.areEqual(this.id, projectDTO.id) && Intrinsics.areEqual(this.name, projectDTO.name) && Intrinsics.areEqual(this.homepage, projectDTO.homepage) && Intrinsics.areEqual(this.imageId, projectDTO.imageId) && Intrinsics.areEqual(this.description, projectDTO.description) && Intrinsics.areEqual(this.imageUrl, projectDTO.imageUrl) && Intrinsics.areEqual(this.dappUrl, projectDTO.dappUrl) && Intrinsics.areEqual(this.order, projectDTO.order);
    }

    public final String getDappUrl() {
        return this.dappUrl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getHomepage() {
        return this.homepage;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final String getImageId() {
        return this.imageId;
    }

    public final ImageUrlDTO getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final Long getOrder() {
        return this.order;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.homepage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.description;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ImageUrlDTO imageUrlDTO = this.imageUrl;
        int iHashCode6 = (iHashCode5 + (imageUrlDTO == null ? 0 : imageUrlDTO.hashCode())) * 31;
        String str5 = this.dappUrl;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l10 = this.order;
        return iHashCode7 + (l10 != null ? l10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProjectDTO(id=" + this.id + ", name=" + this.name + ", homepage=" + this.homepage + ", imageId=" + this.imageId + ", description=" + this.description + ", imageUrl=" + this.imageUrl + ", dappUrl=" + this.dappUrl + ", order=" + this.order + ")";
    }
}
