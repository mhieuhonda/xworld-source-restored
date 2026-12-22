package com.reown.android.internal.common.model;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JO\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006#"}, d2 = {"Lcom/reown/android/internal/common/model/AppMetaData;", "", "description", "", "url", "icons", "", "name", "redirect", "Lcom/reown/android/internal/common/model/Redirect;", "verifyUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/reown/android/internal/common/model/Redirect;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getUrl", "getIcons", "()Ljava/util/List;", "getName", "getRedirect", "()Lcom/reown/android/internal/common/model/Redirect;", "getVerifyUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AppMetaData {

    @NotNull
    private final String description;

    @NotNull
    private final List<String> icons;

    @NotNull
    private final String name;
    private final Redirect redirect;

    @NotNull
    private final String url;
    private final String verifyUrl;

    public AppMetaData(@Json(name = "description") @NotNull String description, @Json(name = "url") @NotNull String url, @Json(name = "icons") @NotNull List<String> icons, @Json(name = "name") @NotNull String name, @Json(name = "redirect") Redirect redirect, @Json(name = "verifyUrl") String str) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(icons, "icons");
        Intrinsics.checkNotNullParameter(name, "name");
        this.description = description;
        this.url = url;
        this.icons = icons;
        this.name = name;
        this.redirect = redirect;
        this.verifyUrl = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppMetaData copy$default(AppMetaData appMetaData, String str, String str2, List list, String str3, Redirect redirect, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = appMetaData.description;
        }
        if ((i10 & 2) != 0) {
            str2 = appMetaData.url;
        }
        if ((i10 & 4) != 0) {
            list = appMetaData.icons;
        }
        if ((i10 & 8) != 0) {
            str3 = appMetaData.name;
        }
        if ((i10 & 16) != 0) {
            redirect = appMetaData.redirect;
        }
        if ((i10 & 32) != 0) {
            str4 = appMetaData.verifyUrl;
        }
        Redirect redirect2 = redirect;
        String str5 = str4;
        return appMetaData.copy(str, str2, list, str3, redirect2, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final List<String> component3() {
        return this.icons;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Redirect getRedirect() {
        return this.redirect;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVerifyUrl() {
        return this.verifyUrl;
    }

    @NotNull
    public final AppMetaData copy(@Json(name = "description") @NotNull String description, @Json(name = "url") @NotNull String url, @Json(name = "icons") @NotNull List<String> icons, @Json(name = "name") @NotNull String name, @Json(name = "redirect") Redirect redirect, @Json(name = "verifyUrl") String verifyUrl) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(icons, "icons");
        Intrinsics.checkNotNullParameter(name, "name");
        return new AppMetaData(description, url, icons, name, redirect, verifyUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppMetaData)) {
            return false;
        }
        AppMetaData appMetaData = (AppMetaData) other;
        return Intrinsics.areEqual(this.description, appMetaData.description) && Intrinsics.areEqual(this.url, appMetaData.url) && Intrinsics.areEqual(this.icons, appMetaData.icons) && Intrinsics.areEqual(this.name, appMetaData.name) && Intrinsics.areEqual(this.redirect, appMetaData.redirect) && Intrinsics.areEqual(this.verifyUrl, appMetaData.verifyUrl);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final List<String> getIcons() {
        return this.icons;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final Redirect getRedirect() {
        return this.redirect;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final String getVerifyUrl() {
        return this.verifyUrl;
    }

    public int hashCode() {
        int iHashCode = ((((((this.description.hashCode() * 31) + this.url.hashCode()) * 31) + this.icons.hashCode()) * 31) + this.name.hashCode()) * 31;
        Redirect redirect = this.redirect;
        int iHashCode2 = (iHashCode + (redirect == null ? 0 : redirect.hashCode())) * 31;
        String str = this.verifyUrl;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AppMetaData(description=" + this.description + ", url=" + this.url + ", icons=" + this.icons + ", name=" + this.name + ", redirect=" + this.redirect + ", verifyUrl=" + this.verifyUrl + ")";
    }

    public /* synthetic */ AppMetaData(String str, String str2, List list, String str3, Redirect redirect, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? "" : str2, list, str3, (i10 & 16) != 0 ? null : redirect, (i10 & 32) != 0 ? null : str4);
    }
}
