package com.reown.android.internal.common.explorer.data.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/reown/android/internal/common/explorer/data/model/DappListings;", "", "listings", "", "Lcom/reown/android/internal/common/explorer/data/model/Listing;", "count", "", "total", "<init>", "(Ljava/util/List;II)V", "getListings", "()Ljava/util/List;", "getCount", "()I", "getTotal", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DappListings {
    private final int count;

    @NotNull
    private final List<Listing> listings;
    private final int total;

    public DappListings(@NotNull List<Listing> listings, int i10, int i11) {
        Intrinsics.checkNotNullParameter(listings, "listings");
        this.listings = listings;
        this.count = i10;
        this.total = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DappListings copy$default(DappListings dappListings, List list, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            list = dappListings.listings;
        }
        if ((i12 & 2) != 0) {
            i10 = dappListings.count;
        }
        if ((i12 & 4) != 0) {
            i11 = dappListings.total;
        }
        return dappListings.copy(list, i10, i11);
    }

    @NotNull
    public final List<Listing> component1() {
        return this.listings;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    @NotNull
    public final DappListings copy(@NotNull List<Listing> listings, int count, int total) {
        Intrinsics.checkNotNullParameter(listings, "listings");
        return new DappListings(listings, count, total);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DappListings)) {
            return false;
        }
        DappListings dappListings = (DappListings) other;
        return Intrinsics.areEqual(this.listings, dappListings.listings) && this.count == dappListings.count && this.total == dappListings.total;
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<Listing> getListings() {
        return this.listings;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        return (((this.listings.hashCode() * 31) + this.count) * 31) + this.total;
    }

    @NotNull
    public String toString() {
        return "DappListings(listings=" + this.listings + ", count=" + this.count + ", total=" + this.total + ")";
    }
}
