package com.reown.android.internal.common.explorer.data.model;

import androidx.compose.animation.f;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010 \u001a\u00020\rHÆ\u0003JW\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010\"\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0019¨\u0006'"}, d2 = {"Lcom/reown/android/internal/common/explorer/data/model/NotifyConfig;", "", "dappUrl", "", "name", "homepage", "description", "types", "", "Lcom/reown/android/internal/common/explorer/data/model/NotificationType;", "imageUrl", "Lcom/reown/android/internal/common/explorer/data/model/ImageUrl;", "isVerified", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/reown/android/internal/common/explorer/data/model/ImageUrl;Z)V", "getDappUrl", "()Ljava/lang/String;", "getName", "getHomepage", "getDescription", "getTypes", "()Ljava/util/List;", "getImageUrl", "()Lcom/reown/android/internal/common/explorer/data/model/ImageUrl;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NotifyConfig {

    @NotNull
    private final String dappUrl;

    @NotNull
    private final String description;

    @NotNull
    private final String homepage;
    private final ImageUrl imageUrl;
    private final boolean isVerified;

    @NotNull
    private final String name;

    @NotNull
    private final List<NotificationType> types;

    public NotifyConfig(@NotNull String dappUrl, @NotNull String name, @NotNull String homepage, @NotNull String description, @NotNull List<NotificationType> types, ImageUrl imageUrl, boolean z10) {
        Intrinsics.checkNotNullParameter(dappUrl, "dappUrl");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(homepage, "homepage");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(types, "types");
        this.dappUrl = dappUrl;
        this.name = name;
        this.homepage = homepage;
        this.description = description;
        this.types = types;
        this.imageUrl = imageUrl;
        this.isVerified = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NotifyConfig copy$default(NotifyConfig notifyConfig, String str, String str2, String str3, String str4, List list, ImageUrl imageUrl, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = notifyConfig.dappUrl;
        }
        if ((i10 & 2) != 0) {
            str2 = notifyConfig.name;
        }
        if ((i10 & 4) != 0) {
            str3 = notifyConfig.homepage;
        }
        if ((i10 & 8) != 0) {
            str4 = notifyConfig.description;
        }
        if ((i10 & 16) != 0) {
            list = notifyConfig.types;
        }
        if ((i10 & 32) != 0) {
            imageUrl = notifyConfig.imageUrl;
        }
        if ((i10 & 64) != 0) {
            z10 = notifyConfig.isVerified;
        }
        ImageUrl imageUrl2 = imageUrl;
        boolean z11 = z10;
        List list2 = list;
        String str5 = str3;
        return notifyConfig.copy(str, str2, str5, str4, list2, imageUrl2, z11);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDappUrl() {
        return this.dappUrl;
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
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final List<NotificationType> component5() {
        return this.types;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ImageUrl getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsVerified() {
        return this.isVerified;
    }

    @NotNull
    public final NotifyConfig copy(@NotNull String dappUrl, @NotNull String name, @NotNull String homepage, @NotNull String description, @NotNull List<NotificationType> types, ImageUrl imageUrl, boolean isVerified) {
        Intrinsics.checkNotNullParameter(dappUrl, "dappUrl");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(homepage, "homepage");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(types, "types");
        return new NotifyConfig(dappUrl, name, homepage, description, types, imageUrl, isVerified);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotifyConfig)) {
            return false;
        }
        NotifyConfig notifyConfig = (NotifyConfig) other;
        return Intrinsics.areEqual(this.dappUrl, notifyConfig.dappUrl) && Intrinsics.areEqual(this.name, notifyConfig.name) && Intrinsics.areEqual(this.homepage, notifyConfig.homepage) && Intrinsics.areEqual(this.description, notifyConfig.description) && Intrinsics.areEqual(this.types, notifyConfig.types) && Intrinsics.areEqual(this.imageUrl, notifyConfig.imageUrl) && this.isVerified == notifyConfig.isVerified;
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

    public final ImageUrl getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<NotificationType> getTypes() {
        return this.types;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.dappUrl.hashCode() * 31) + this.name.hashCode()) * 31) + this.homepage.hashCode()) * 31) + this.description.hashCode()) * 31) + this.types.hashCode()) * 31;
        ImageUrl imageUrl = this.imageUrl;
        return ((iHashCode + (imageUrl == null ? 0 : imageUrl.hashCode())) * 31) + f.a(this.isVerified);
    }

    public final boolean isVerified() {
        return this.isVerified;
    }

    @NotNull
    public String toString() {
        return "NotifyConfig(dappUrl=" + this.dappUrl + ", name=" + this.name + ", homepage=" + this.homepage + ", description=" + this.description + ", types=" + this.types + ", imageUrl=" + this.imageUrl + ", isVerified=" + this.isVerified + ")";
    }
}
