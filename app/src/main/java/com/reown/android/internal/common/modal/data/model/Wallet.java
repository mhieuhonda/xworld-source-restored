package com.reown.android.internal.common.modal.data.model;

import androidx.compose.animation.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\rHÆ\u0003Ju\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u00101\u001a\u00020\r2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001aR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011R\u001a\u0010\u001d\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001a\"\u0004\b!\u0010\u001fR\u0011\u0010\"\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001aR\u0011\u0010$\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b%\u0010\u001a¨\u00066"}, d2 = {"Lcom/reown/android/internal/common/modal/data/model/Wallet;", "", "id", "", "name", "homePage", "imageUrl", "order", "mobileLink", "playStore", "webAppLink", "linkMode", "isRecommended", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getName", "getHomePage", "getImageUrl", "getOrder", "getMobileLink", "getPlayStore", "getWebAppLink", "getLinkMode", "()Z", "appPackage", "getAppPackage", "isRecent", "setRecent", "(Z)V", "isWalletInstalled", "setWalletInstalled", "hasMobileWallet", "getHasMobileWallet", "hasWebApp", "getHasWebApp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Wallet {
    private final String appPackage;

    @NotNull
    private final String homePage;

    @NotNull
    private final String id;

    @NotNull
    private final String imageUrl;
    private boolean isRecent;
    private final boolean isRecommended;
    private boolean isWalletInstalled;
    private final String linkMode;
    private final String mobileLink;

    @NotNull
    private final String name;

    @NotNull
    private final String order;
    private final String playStore;
    private final String webAppLink;

    public Wallet(@NotNull String id2, @NotNull String name, @NotNull String homePage, @NotNull String imageUrl, @NotNull String order, String str, String str2, String str3, String str4, boolean z10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(homePage, "homePage");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(order, "order");
        this.id = id2;
        this.name = name;
        this.homePage = homePage;
        this.imageUrl = imageUrl;
        this.order = order;
        this.mobileLink = str;
        this.playStore = str2;
        this.webAppLink = str3;
        this.linkMode = str4;
        this.isRecommended = z10;
        this.appPackage = str2 != null ? WalletKt.extractPackage(str2) : null;
    }

    public static /* synthetic */ Wallet copy$default(Wallet wallet, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = wallet.id;
        }
        if ((i10 & 2) != 0) {
            str2 = wallet.name;
        }
        if ((i10 & 4) != 0) {
            str3 = wallet.homePage;
        }
        if ((i10 & 8) != 0) {
            str4 = wallet.imageUrl;
        }
        if ((i10 & 16) != 0) {
            str5 = wallet.order;
        }
        if ((i10 & 32) != 0) {
            str6 = wallet.mobileLink;
        }
        if ((i10 & 64) != 0) {
            str7 = wallet.playStore;
        }
        if ((i10 & 128) != 0) {
            str8 = wallet.webAppLink;
        }
        if ((i10 & 256) != 0) {
            str9 = wallet.linkMode;
        }
        if ((i10 & 512) != 0) {
            z10 = wallet.isRecommended;
        }
        String str10 = str9;
        boolean z11 = z10;
        String str11 = str7;
        String str12 = str8;
        String str13 = str5;
        String str14 = str6;
        return wallet.copy(str, str2, str3, str4, str13, str14, str11, str12, str10, z11);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsRecommended() {
        return this.isRecommended;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHomePage() {
        return this.homePage;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMobileLink() {
        return this.mobileLink;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPlayStore() {
        return this.playStore;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getWebAppLink() {
        return this.webAppLink;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLinkMode() {
        return this.linkMode;
    }

    @NotNull
    public final Wallet copy(@NotNull String id2, @NotNull String name, @NotNull String homePage, @NotNull String imageUrl, @NotNull String order, String mobileLink, String playStore, String webAppLink, String linkMode, boolean isRecommended) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(homePage, "homePage");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(order, "order");
        return new Wallet(id2, name, homePage, imageUrl, order, mobileLink, playStore, webAppLink, linkMode, isRecommended);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Wallet)) {
            return false;
        }
        Wallet wallet = (Wallet) other;
        return Intrinsics.areEqual(this.id, wallet.id) && Intrinsics.areEqual(this.name, wallet.name) && Intrinsics.areEqual(this.homePage, wallet.homePage) && Intrinsics.areEqual(this.imageUrl, wallet.imageUrl) && Intrinsics.areEqual(this.order, wallet.order) && Intrinsics.areEqual(this.mobileLink, wallet.mobileLink) && Intrinsics.areEqual(this.playStore, wallet.playStore) && Intrinsics.areEqual(this.webAppLink, wallet.webAppLink) && Intrinsics.areEqual(this.linkMode, wallet.linkMode) && this.isRecommended == wallet.isRecommended;
    }

    public final String getAppPackage() {
        return this.appPackage;
    }

    public final boolean getHasMobileWallet() {
        return this.mobileLink != null;
    }

    public final boolean getHasWebApp() {
        return this.webAppLink != null;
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
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getLinkMode() {
        return this.linkMode;
    }

    public final String getMobileLink() {
        return this.mobileLink;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getOrder() {
        return this.order;
    }

    public final String getPlayStore() {
        return this.playStore;
    }

    public final String getWebAppLink() {
        return this.webAppLink;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.homePage.hashCode()) * 31) + this.imageUrl.hashCode()) * 31) + this.order.hashCode()) * 31;
        String str = this.mobileLink;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.playStore;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.webAppLink;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.linkMode;
        return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + f.a(this.isRecommended);
    }

    /* JADX INFO: renamed from: isRecent, reason: from getter */
    public final boolean getIsRecent() {
        return this.isRecent;
    }

    public final boolean isRecommended() {
        return this.isRecommended;
    }

    /* JADX INFO: renamed from: isWalletInstalled, reason: from getter */
    public final boolean getIsWalletInstalled() {
        return this.isWalletInstalled;
    }

    public final void setRecent(boolean z10) {
        this.isRecent = z10;
    }

    public final void setWalletInstalled(boolean z10) {
        this.isWalletInstalled = z10;
    }

    @NotNull
    public String toString() {
        return "Wallet(id=" + this.id + ", name=" + this.name + ", homePage=" + this.homePage + ", imageUrl=" + this.imageUrl + ", order=" + this.order + ", mobileLink=" + this.mobileLink + ", playStore=" + this.playStore + ", webAppLink=" + this.webAppLink + ", linkMode=" + this.linkMode + ", isRecommended=" + this.isRecommended + ")";
    }

    public /* synthetic */ Wallet(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, (i10 & 512) != 0 ? false : z10);
    }
}
