package com.reown.android.internal.common.explorer.data.model;

import android.net.Uri;
import com.tapjoy.TapjoyConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B±\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\t\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\t\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0007HÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u000fHÆ\u0003J\t\u0010B\u001a\u00020\u0011HÆ\u0003J\u0011\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\tHÆ\u0003J\t\u0010D\u001a\u00020\u0015HÆ\u0003J\t\u0010E\u001a\u00020\u0017HÆ\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00190\tHÆ\u0003J\t\u0010G\u001a\u00020\u001bHÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003JÕ\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\t2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u0003HÆ\u0001J\u0013\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010M\u001a\u00020NHÖ\u0001J\t\u0010O\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\t¢\u0006\b\n\u0000\u001a\u0004\b4\u0010&R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010 ¨\u0006P"}, d2 = {"Lcom/reown/android/internal/common/explorer/data/model/Listing;", "", "id", "", "name", "description", "homepage", "Landroid/net/Uri;", "chains", "", "versions", "sdks", "appType", "imageId", "imageUrl", "Lcom/reown/android/internal/common/explorer/data/model/ImageUrl;", TapjoyConstants.TJC_APP_PLACEMENT, "Lcom/reown/android/internal/common/explorer/data/model/App;", "injected", "Lcom/reown/android/internal/common/explorer/data/model/Injected;", "mobile", "Lcom/reown/android/internal/common/explorer/data/model/Mobile;", "desktop", "Lcom/reown/android/internal/common/explorer/data/model/Desktop;", "supportedStandards", "Lcom/reown/android/internal/common/explorer/data/model/SupportedStandard;", "metadata", "Lcom/reown/android/internal/common/explorer/data/model/Metadata;", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/explorer/data/model/ImageUrl;Lcom/reown/android/internal/common/explorer/data/model/App;Ljava/util/List;Lcom/reown/android/internal/common/explorer/data/model/Mobile;Lcom/reown/android/internal/common/explorer/data/model/Desktop;Ljava/util/List;Lcom/reown/android/internal/common/explorer/data/model/Metadata;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getDescription", "getHomepage", "()Landroid/net/Uri;", "getChains", "()Ljava/util/List;", "getVersions", "getSdks", "getAppType", "getImageId", "getImageUrl", "()Lcom/reown/android/internal/common/explorer/data/model/ImageUrl;", "getApp", "()Lcom/reown/android/internal/common/explorer/data/model/App;", "getInjected", "getMobile", "()Lcom/reown/android/internal/common/explorer/data/model/Mobile;", "getDesktop", "()Lcom/reown/android/internal/common/explorer/data/model/Desktop;", "getSupportedStandards", "getMetadata", "()Lcom/reown/android/internal/common/explorer/data/model/Metadata;", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Listing {

    @NotNull
    private final App app;

    @NotNull
    private final String appType;

    @NotNull
    private final List<String> chains;
    private final String description;

    @NotNull
    private final Desktop desktop;

    @NotNull
    private final Uri homepage;

    @NotNull
    private final String id;

    @NotNull
    private final String imageId;

    @NotNull
    private final ImageUrl imageUrl;
    private final List<Injected> injected;

    @NotNull
    private final Metadata metadata;

    @NotNull
    private final Mobile mobile;

    @NotNull
    private final String name;

    @NotNull
    private final List<String> sdks;

    @NotNull
    private final List<SupportedStandard> supportedStandards;

    @NotNull
    private final String updatedAt;

    @NotNull
    private final List<String> versions;

    public Listing(@NotNull String id2, @NotNull String name, String str, @NotNull Uri homepage, @NotNull List<String> chains, @NotNull List<String> versions, @NotNull List<String> sdks, @NotNull String appType, @NotNull String imageId, @NotNull ImageUrl imageUrl, @NotNull App app2, List<Injected> list, @NotNull Mobile mobile, @NotNull Desktop desktop, @NotNull List<SupportedStandard> supportedStandards, @NotNull Metadata metadata, @NotNull String updatedAt) {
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
    public static /* synthetic */ Listing copy$default(Listing listing, String str, String str2, String str3, Uri uri, List list, List list2, List list3, String str4, String str5, ImageUrl imageUrl, App app2, List list4, Mobile mobile, Desktop desktop, List list5, Metadata metadata, String str6, int i10, Object obj) {
        String str7;
        Metadata metadata2;
        String str8;
        Listing listing2;
        List list6;
        String str9;
        String str10;
        Uri uri2;
        List list7;
        List list8;
        List list9;
        String str11;
        String str12;
        ImageUrl imageUrl2;
        App app3;
        List list10;
        Mobile mobile2;
        Desktop desktop2;
        String str13 = (i10 & 1) != 0 ? listing.id : str;
        String str14 = (i10 & 2) != 0 ? listing.name : str2;
        String str15 = (i10 & 4) != 0 ? listing.description : str3;
        Uri uri3 = (i10 & 8) != 0 ? listing.homepage : uri;
        List list11 = (i10 & 16) != 0 ? listing.chains : list;
        List list12 = (i10 & 32) != 0 ? listing.versions : list2;
        List list13 = (i10 & 64) != 0 ? listing.sdks : list3;
        String str16 = (i10 & 128) != 0 ? listing.appType : str4;
        String str17 = (i10 & 256) != 0 ? listing.imageId : str5;
        ImageUrl imageUrl3 = (i10 & 512) != 0 ? listing.imageUrl : imageUrl;
        App app4 = (i10 & 1024) != 0 ? listing.app : app2;
        List list14 = (i10 & 2048) != 0 ? listing.injected : list4;
        Mobile mobile3 = (i10 & 4096) != 0 ? listing.mobile : mobile;
        Desktop desktop3 = (i10 & 8192) != 0 ? listing.desktop : desktop;
        String str18 = str13;
        List list15 = (i10 & 16384) != 0 ? listing.supportedStandards : list5;
        Metadata metadata3 = (i10 & 32768) != 0 ? listing.metadata : metadata;
        if ((i10 & 65536) != 0) {
            metadata2 = metadata3;
            str7 = listing.updatedAt;
            list6 = list15;
            str9 = str14;
            str10 = str15;
            uri2 = uri3;
            list7 = list11;
            list8 = list12;
            list9 = list13;
            str11 = str16;
            str12 = str17;
            imageUrl2 = imageUrl3;
            app3 = app4;
            list10 = list14;
            mobile2 = mobile3;
            desktop2 = desktop3;
            str8 = str18;
            listing2 = listing;
        } else {
            str7 = str6;
            metadata2 = metadata3;
            str8 = str18;
            listing2 = listing;
            list6 = list15;
            str9 = str14;
            str10 = str15;
            uri2 = uri3;
            list7 = list11;
            list8 = list12;
            list9 = list13;
            str11 = str16;
            str12 = str17;
            imageUrl2 = imageUrl3;
            app3 = app4;
            list10 = list14;
            mobile2 = mobile3;
            desktop2 = desktop3;
        }
        return listing2.copy(str8, str9, str10, uri2, list7, list8, list9, str11, str12, imageUrl2, app3, list10, mobile2, desktop2, list6, metadata2, str7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ImageUrl getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final App getApp() {
        return this.app;
    }

    public final List<Injected> component12() {
        return this.injected;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Mobile getMobile() {
        return this.mobile;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Desktop getDesktop() {
        return this.desktop;
    }

    @NotNull
    public final List<SupportedStandard> component15() {
        return this.supportedStandards;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Metadata getMetadata() {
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
    public final Uri getHomepage() {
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
    public final Listing copy(@NotNull String id2, @NotNull String name, String description, @NotNull Uri homepage, @NotNull List<String> chains, @NotNull List<String> versions, @NotNull List<String> sdks, @NotNull String appType, @NotNull String imageId, @NotNull ImageUrl imageUrl, @NotNull App app2, List<Injected> injected, @NotNull Mobile mobile, @NotNull Desktop desktop, @NotNull List<SupportedStandard> supportedStandards, @NotNull Metadata metadata, @NotNull String updatedAt) {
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
        return new Listing(id2, name, description, homepage, chains, versions, sdks, appType, imageId, imageUrl, app2, injected, mobile, desktop, supportedStandards, metadata, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Listing)) {
            return false;
        }
        Listing listing = (Listing) other;
        return Intrinsics.areEqual(this.id, listing.id) && Intrinsics.areEqual(this.name, listing.name) && Intrinsics.areEqual(this.description, listing.description) && Intrinsics.areEqual(this.homepage, listing.homepage) && Intrinsics.areEqual(this.chains, listing.chains) && Intrinsics.areEqual(this.versions, listing.versions) && Intrinsics.areEqual(this.sdks, listing.sdks) && Intrinsics.areEqual(this.appType, listing.appType) && Intrinsics.areEqual(this.imageId, listing.imageId) && Intrinsics.areEqual(this.imageUrl, listing.imageUrl) && Intrinsics.areEqual(this.app, listing.app) && Intrinsics.areEqual(this.injected, listing.injected) && Intrinsics.areEqual(this.mobile, listing.mobile) && Intrinsics.areEqual(this.desktop, listing.desktop) && Intrinsics.areEqual(this.supportedStandards, listing.supportedStandards) && Intrinsics.areEqual(this.metadata, listing.metadata) && Intrinsics.areEqual(this.updatedAt, listing.updatedAt);
    }

    @NotNull
    public final App getApp() {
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
    public final Desktop getDesktop() {
        return this.desktop;
    }

    @NotNull
    public final Uri getHomepage() {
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

    public final List<Injected> getInjected() {
        return this.injected;
    }

    @NotNull
    public final Metadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final Mobile getMobile() {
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
    public final List<SupportedStandard> getSupportedStandards() {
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
        List<Injected> list = this.injected;
        return ((((((((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.mobile.hashCode()) * 31) + this.desktop.hashCode()) * 31) + this.supportedStandards.hashCode()) * 31) + this.metadata.hashCode()) * 31) + this.updatedAt.hashCode();
    }

    @NotNull
    public String toString() {
        return "Listing(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", homepage=" + this.homepage + ", chains=" + this.chains + ", versions=" + this.versions + ", sdks=" + this.sdks + ", appType=" + this.appType + ", imageId=" + this.imageId + ", imageUrl=" + this.imageUrl + ", app=" + this.app + ", injected=" + this.injected + ", mobile=" + this.mobile + ", desktop=" + this.desktop + ", supportedStandards=" + this.supportedStandards + ", metadata=" + this.metadata + ", updatedAt=" + this.updatedAt + ")";
    }
}
