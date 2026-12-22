package com.reown.android.internal.common.explorer.data.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/reown/android/internal/common/explorer/data/model/NotificationType;", "", "name", "", "id", "description", "imageUrl", "Lcom/reown/android/internal/common/explorer/data/model/ImageUrl;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/explorer/data/model/ImageUrl;)V", "getName", "()Ljava/lang/String;", "getId", "getDescription", "getImageUrl", "()Lcom/reown/android/internal/common/explorer/data/model/ImageUrl;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NotificationType {

    @NotNull
    private final String description;

    @NotNull
    private final String id;
    private final ImageUrl imageUrl;

    @NotNull
    private final String name;

    public NotificationType(@NotNull String name, @NotNull String id2, @NotNull String description, ImageUrl imageUrl) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(description, "description");
        this.name = name;
        this.id = id2;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    public static /* synthetic */ NotificationType copy$default(NotificationType notificationType, String str, String str2, String str3, ImageUrl imageUrl, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = notificationType.name;
        }
        if ((i10 & 2) != 0) {
            str2 = notificationType.id;
        }
        if ((i10 & 4) != 0) {
            str3 = notificationType.description;
        }
        if ((i10 & 8) != 0) {
            imageUrl = notificationType.imageUrl;
        }
        return notificationType.copy(str, str2, str3, imageUrl);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ImageUrl getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final NotificationType copy(@NotNull String name, @NotNull String id2, @NotNull String description, ImageUrl imageUrl) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(description, "description");
        return new NotificationType(name, id2, description, imageUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationType)) {
            return false;
        }
        NotificationType notificationType = (NotificationType) other;
        return Intrinsics.areEqual(this.name, notificationType.name) && Intrinsics.areEqual(this.id, notificationType.id) && Intrinsics.areEqual(this.description, notificationType.description) && Intrinsics.areEqual(this.imageUrl, notificationType.imageUrl);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final ImageUrl getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = ((((this.name.hashCode() * 31) + this.id.hashCode()) * 31) + this.description.hashCode()) * 31;
        ImageUrl imageUrl = this.imageUrl;
        return iHashCode + (imageUrl == null ? 0 : imageUrl.hashCode());
    }

    @NotNull
    public String toString() {
        return "NotificationType(name=" + this.name + ", id=" + this.id + ", description=" + this.description + ", imageUrl=" + this.imageUrl + ")";
    }
}
