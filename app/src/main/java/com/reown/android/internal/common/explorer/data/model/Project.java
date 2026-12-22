package com.reown.android.internal.common.explorer.data.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0019J`\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019¨\u0006+"}, d2 = {"Lcom/reown/android/internal/common/explorer/data/model/Project;", "", "id", "", "name", "homepage", "imageId", "description", "imageUrl", "Lcom/reown/android/internal/common/explorer/data/model/ImageUrl;", "dappUrl", "order", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/explorer/data/model/ImageUrl;Ljava/lang/String;Ljava/lang/Long;)V", "getId", "()Ljava/lang/String;", "getName", "getHomepage", "getImageId", "getDescription", "getImageUrl", "()Lcom/reown/android/internal/common/explorer/data/model/ImageUrl;", "getDappUrl", "getOrder", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/explorer/data/model/ImageUrl;Ljava/lang/String;Ljava/lang/Long;)Lcom/reown/android/internal/common/explorer/data/model/Project;", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Project {

    @NotNull
    private final String dappUrl;

    @NotNull
    private final String description;

    @NotNull
    private final String homepage;

    @NotNull
    private final String id;

    @NotNull
    private final String imageId;

    @NotNull
    private final ImageUrl imageUrl;

    @NotNull
    private final String name;
    private final Long order;

    public Project(@NotNull String id2, @NotNull String name, @NotNull String homepage, @NotNull String imageId, @NotNull String description, @NotNull ImageUrl imageUrl, @NotNull String dappUrl, Long l10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(homepage, "homepage");
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(dappUrl, "dappUrl");
        this.id = id2;
        this.name = name;
        this.homepage = homepage;
        this.imageId = imageId;
        this.description = description;
        this.imageUrl = imageUrl;
        this.dappUrl = dappUrl;
        this.order = l10;
    }

    public static /* synthetic */ Project copy$default(Project project, String str, String str2, String str3, String str4, String str5, ImageUrl imageUrl, String str6, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = project.id;
        }
        if ((i10 & 2) != 0) {
            str2 = project.name;
        }
        if ((i10 & 4) != 0) {
            str3 = project.homepage;
        }
        if ((i10 & 8) != 0) {
            str4 = project.imageId;
        }
        if ((i10 & 16) != 0) {
            str5 = project.description;
        }
        if ((i10 & 32) != 0) {
            imageUrl = project.imageUrl;
        }
        if ((i10 & 64) != 0) {
            str6 = project.dappUrl;
        }
        if ((i10 & 128) != 0) {
            l10 = project.order;
        }
        String str7 = str6;
        Long l11 = l10;
        String str8 = str5;
        ImageUrl imageUrl2 = imageUrl;
        return project.copy(str, str2, str3, str4, str8, imageUrl2, str7, l11);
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

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHomepage() {
        return this.homepage;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ImageUrl getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDappUrl() {
        return this.dappUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getOrder() {
        return this.order;
    }

    @NotNull
    public final Project copy(@NotNull String id2, @NotNull String name, @NotNull String homepage, @NotNull String imageId, @NotNull String description, @NotNull ImageUrl imageUrl, @NotNull String dappUrl, Long order) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(homepage, "homepage");
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(dappUrl, "dappUrl");
        return new Project(id2, name, homepage, imageId, description, imageUrl, dappUrl, order);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Project)) {
            return false;
        }
        Project project = (Project) other;
        return Intrinsics.areEqual(this.id, project.id) && Intrinsics.areEqual(this.name, project.name) && Intrinsics.areEqual(this.homepage, project.homepage) && Intrinsics.areEqual(this.imageId, project.imageId) && Intrinsics.areEqual(this.description, project.description) && Intrinsics.areEqual(this.imageUrl, project.imageUrl) && Intrinsics.areEqual(this.dappUrl, project.dappUrl) && Intrinsics.areEqual(this.order, project.order);
    }

    @NotNull
    public final String getDappUrl() {
        return this.dappUrl;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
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
    public final ImageUrl getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final Long getOrder() {
        return this.order;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.homepage.hashCode()) * 31) + this.imageId.hashCode()) * 31) + this.description.hashCode()) * 31) + this.imageUrl.hashCode()) * 31) + this.dappUrl.hashCode()) * 31;
        Long l10 = this.order;
        return iHashCode + (l10 == null ? 0 : l10.hashCode());
    }

    @NotNull
    public String toString() {
        return "Project(id=" + this.id + ", name=" + this.name + ", homepage=" + this.homepage + ", imageId=" + this.imageId + ", description=" + this.description + ", imageUrl=" + this.imageUrl + ", dappUrl=" + this.dappUrl + ", order=" + this.order + ")";
    }
}
