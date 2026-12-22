package com.reown.android.internal.common.modal.data.model;

import androidx.compose.animation.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/reown/android/internal/common/modal/data/model/WalletAppData;", "", "id", "", "appPackage", "isInstalled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getAppPackage", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WalletAppData {
    private final String appPackage;

    @NotNull
    private final String id;
    private final boolean isInstalled;

    public WalletAppData(@NotNull String id2, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.id = id2;
        this.appPackage = str;
        this.isInstalled = z10;
    }

    public static /* synthetic */ WalletAppData copy$default(WalletAppData walletAppData, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = walletAppData.id;
        }
        if ((i10 & 2) != 0) {
            str2 = walletAppData.appPackage;
        }
        if ((i10 & 4) != 0) {
            z10 = walletAppData.isInstalled;
        }
        return walletAppData.copy(str, str2, z10);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppPackage() {
        return this.appPackage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsInstalled() {
        return this.isInstalled;
    }

    @NotNull
    public final WalletAppData copy(@NotNull String id2, String appPackage, boolean isInstalled) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return new WalletAppData(id2, appPackage, isInstalled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletAppData)) {
            return false;
        }
        WalletAppData walletAppData = (WalletAppData) other;
        return Intrinsics.areEqual(this.id, walletAppData.id) && Intrinsics.areEqual(this.appPackage, walletAppData.appPackage) && this.isInstalled == walletAppData.isInstalled;
    }

    public final String getAppPackage() {
        return this.appPackage;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.appPackage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + f.a(this.isInstalled);
    }

    public final boolean isInstalled() {
        return this.isInstalled;
    }

    @NotNull
    public String toString() {
        return "WalletAppData(id=" + this.id + ", appPackage=" + this.appPackage + ", isInstalled=" + this.isInstalled + ")";
    }
}
