package com.reown.android.sdk.storage.data.dao;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0017J`\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/reown/android/sdk/storage/data/dao/GetMetadataByTopicAndType;", "", "name", "", "description", "url", "icons", "", "native", "app_link", "link_mode", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getName", "()Ljava/lang/String;", "getDescription", "getUrl", "getIcons", "()Ljava/util/List;", "getNative", "getApp_link", "getLink_mode", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/reown/android/sdk/storage/data/dao/GetMetadataByTopicAndType;", "equals", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetMetadataByTopicAndType {
    private final String app_link;

    @NotNull
    private final String description;

    @NotNull
    private final List<String> icons;
    private final Boolean link_mode;

    @NotNull
    private final String name;
    private final String native;

    @NotNull
    private final String url;

    public GetMetadataByTopicAndType(@NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<String> icons, String str, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(icons, "icons");
        this.name = name;
        this.description = description;
        this.url = url;
        this.icons = icons;
        this.native = str;
        this.app_link = str2;
        this.link_mode = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetMetadataByTopicAndType copy$default(GetMetadataByTopicAndType getMetadataByTopicAndType, String str, String str2, String str3, List list, String str4, String str5, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = getMetadataByTopicAndType.name;
        }
        if ((i10 & 2) != 0) {
            str2 = getMetadataByTopicAndType.description;
        }
        if ((i10 & 4) != 0) {
            str3 = getMetadataByTopicAndType.url;
        }
        if ((i10 & 8) != 0) {
            list = getMetadataByTopicAndType.icons;
        }
        if ((i10 & 16) != 0) {
            str4 = getMetadataByTopicAndType.native;
        }
        if ((i10 & 32) != 0) {
            str5 = getMetadataByTopicAndType.app_link;
        }
        if ((i10 & 64) != 0) {
            bool = getMetadataByTopicAndType.link_mode;
        }
        String str6 = str5;
        Boolean bool2 = bool;
        String str7 = str4;
        String str8 = str3;
        return getMetadataByTopicAndType.copy(str, str2, str8, list, str7, str6, bool2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final List<String> component4() {
        return this.icons;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNative() {
        return this.native;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getApp_link() {
        return this.app_link;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getLink_mode() {
        return this.link_mode;
    }

    @NotNull
    public final GetMetadataByTopicAndType copy(@NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<String> icons, String str, String app_link, Boolean link_mode) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(icons, "icons");
        return new GetMetadataByTopicAndType(name, description, url, icons, str, app_link, link_mode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetMetadataByTopicAndType)) {
            return false;
        }
        GetMetadataByTopicAndType getMetadataByTopicAndType = (GetMetadataByTopicAndType) other;
        return Intrinsics.areEqual(this.name, getMetadataByTopicAndType.name) && Intrinsics.areEqual(this.description, getMetadataByTopicAndType.description) && Intrinsics.areEqual(this.url, getMetadataByTopicAndType.url) && Intrinsics.areEqual(this.icons, getMetadataByTopicAndType.icons) && Intrinsics.areEqual(this.native, getMetadataByTopicAndType.native) && Intrinsics.areEqual(this.app_link, getMetadataByTopicAndType.app_link) && Intrinsics.areEqual(this.link_mode, getMetadataByTopicAndType.link_mode);
    }

    public final String getApp_link() {
        return this.app_link;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final List<String> getIcons() {
        return this.icons;
    }

    public final Boolean getLink_mode() {
        return this.link_mode;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final String getNative() {
        return this.native;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((((((this.name.hashCode() * 31) + this.description.hashCode()) * 31) + this.url.hashCode()) * 31) + this.icons.hashCode()) * 31;
        String str = this.native;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.app_link;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.link_mode;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GetMetadataByTopicAndType(name=" + this.name + ", description=" + this.description + ", url=" + this.url + ", icons=" + this.icons + ", native=" + this.native + ", app_link=" + this.app_link + ", link_mode=" + this.link_mode + ")";
    }
}
