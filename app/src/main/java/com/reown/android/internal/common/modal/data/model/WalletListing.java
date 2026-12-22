package com.reown.android.internal.common.modal.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/reown/android/internal/common/modal/data/model/WalletListing;", "", "page", "", "totalCount", "wallets", "", "Lcom/reown/android/internal/common/modal/data/model/Wallet;", "<init>", "(IILjava/util/List;)V", "getPage", "()I", "getTotalCount", "getWallets", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WalletListing {
    private final int page;
    private final int totalCount;

    @NotNull
    private final List<Wallet> wallets;

    public WalletListing(int i10, int i11, @NotNull List<Wallet> wallets) {
        Intrinsics.checkNotNullParameter(wallets, "wallets");
        this.page = i10;
        this.totalCount = i11;
        this.wallets = wallets;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WalletListing copy$default(WalletListing walletListing, int i10, int i11, List list, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = walletListing.page;
        }
        if ((i12 & 2) != 0) {
            i11 = walletListing.totalCount;
        }
        if ((i12 & 4) != 0) {
            list = walletListing.wallets;
        }
        return walletListing.copy(i10, i11, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPage() {
        return this.page;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotalCount() {
        return this.totalCount;
    }

    @NotNull
    public final List<Wallet> component3() {
        return this.wallets;
    }

    @NotNull
    public final WalletListing copy(int page, int totalCount, @NotNull List<Wallet> wallets) {
        Intrinsics.checkNotNullParameter(wallets, "wallets");
        return new WalletListing(page, totalCount, wallets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletListing)) {
            return false;
        }
        WalletListing walletListing = (WalletListing) other;
        return this.page == walletListing.page && this.totalCount == walletListing.totalCount && Intrinsics.areEqual(this.wallets, walletListing.wallets);
    }

    public final int getPage() {
        return this.page;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    @NotNull
    public final List<Wallet> getWallets() {
        return this.wallets;
    }

    public int hashCode() {
        return (((this.page * 31) + this.totalCount) * 31) + this.wallets.hashCode();
    }

    @NotNull
    public String toString() {
        return "WalletListing(page=" + this.page + ", totalCount=" + this.totalCount + ", wallets=" + this.wallets + ")";
    }
}
