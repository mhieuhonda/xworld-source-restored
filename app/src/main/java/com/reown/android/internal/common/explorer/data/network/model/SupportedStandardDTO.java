package com.reown.android.internal.common.explorer.data.network.model;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/reown/android/internal/common/explorer/data/network/model/SupportedStandardDTO;", "", "id", "", "url", "title", "standardId", "", "standardPrefix", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getUrl", "getTitle", "getStandardId", "()I", "getStandardPrefix", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SupportedStandardDTO {

    @NotNull
    private final String id;
    private final int standardId;

    @NotNull
    private final String standardPrefix;

    @NotNull
    private final String title;

    @NotNull
    private final String url;

    public SupportedStandardDTO(@Json(name = "id") @NotNull String id2, @Json(name = "url") @NotNull String url, @Json(name = "title") @NotNull String title, @Json(name = "standard_id") int i10, @Json(name = "standard_prefix") @NotNull String standardPrefix) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(standardPrefix, "standardPrefix");
        this.id = id2;
        this.url = url;
        this.title = title;
        this.standardId = i10;
        this.standardPrefix = standardPrefix;
    }

    public static /* synthetic */ SupportedStandardDTO copy$default(SupportedStandardDTO supportedStandardDTO, String str, String str2, String str3, int i10, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = supportedStandardDTO.id;
        }
        if ((i11 & 2) != 0) {
            str2 = supportedStandardDTO.url;
        }
        if ((i11 & 4) != 0) {
            str3 = supportedStandardDTO.title;
        }
        if ((i11 & 8) != 0) {
            i10 = supportedStandardDTO.standardId;
        }
        if ((i11 & 16) != 0) {
            str4 = supportedStandardDTO.standardPrefix;
        }
        String str5 = str4;
        String str6 = str3;
        return supportedStandardDTO.copy(str, str2, str6, i10, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getStandardId() {
        return this.standardId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStandardPrefix() {
        return this.standardPrefix;
    }

    @NotNull
    public final SupportedStandardDTO copy(@Json(name = "id") @NotNull String id2, @Json(name = "url") @NotNull String url, @Json(name = "title") @NotNull String title, @Json(name = "standard_id") int standardId, @Json(name = "standard_prefix") @NotNull String standardPrefix) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(standardPrefix, "standardPrefix");
        return new SupportedStandardDTO(id2, url, title, standardId, standardPrefix);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SupportedStandardDTO)) {
            return false;
        }
        SupportedStandardDTO supportedStandardDTO = (SupportedStandardDTO) other;
        return Intrinsics.areEqual(this.id, supportedStandardDTO.id) && Intrinsics.areEqual(this.url, supportedStandardDTO.url) && Intrinsics.areEqual(this.title, supportedStandardDTO.title) && this.standardId == supportedStandardDTO.standardId && Intrinsics.areEqual(this.standardPrefix, supportedStandardDTO.standardPrefix);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getStandardId() {
        return this.standardId;
    }

    @NotNull
    public final String getStandardPrefix() {
        return this.standardPrefix;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.url.hashCode()) * 31) + this.title.hashCode()) * 31) + this.standardId) * 31) + this.standardPrefix.hashCode();
    }

    @NotNull
    public String toString() {
        return "SupportedStandardDTO(id=" + this.id + ", url=" + this.url + ", title=" + this.title + ", standardId=" + this.standardId + ", standardPrefix=" + this.standardPrefix + ")";
    }
}
