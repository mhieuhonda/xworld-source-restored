package uniffi.yttrium;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 BI\u0012\u001e\u0010\u0002\u001a\u001a\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0018\u00010\u0006¢\u0006\u0002\u0010\u000bJ!\u0010\u0016\u001a\u001a\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0018\u00010\u0006HÆ\u0003JS\u0010\u0019\u001a\u00020\u00002 \b\u0002\u0010\u0002\u001a\u001a\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\u0014\b\u0002\u0010\n\u001a\u000e\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001R2\u0010\u0002\u001a\u001a\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R&\u0010\n\u001a\u000e\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013¨\u0006!"}, d2 = {"Luniffi/yttrium/GetAssetsFilters;", "", "assetFilter", "", "", "Luniffi/yttrium/U64;", "", "Luniffi/yttrium/AddressOrNative;", "assetTypeFilter", "Luniffi/yttrium/AssetType;", "chainFilter", "(Ljava/util/Map;Ljava/util/List;Ljava/util/List;)V", "getAssetFilter", "()Ljava/util/Map;", "setAssetFilter", "(Ljava/util/Map;)V", "getAssetTypeFilter", "()Ljava/util/List;", "setAssetTypeFilter", "(Ljava/util/List;)V", "getChainFilter", "setChainFilter", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class GetAssetsFilters {
    private Map<String, ? extends List<? extends AddressOrNative>> assetFilter;
    private List<? extends AssetType> assetTypeFilter;
    private List<String> chainFilter;

    public GetAssetsFilters(Map<String, ? extends List<? extends AddressOrNative>> map, List<? extends AssetType> list, List<String> list2) {
        this.assetFilter = map;
        this.assetTypeFilter = list;
        this.chainFilter = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetAssetsFilters copy$default(GetAssetsFilters getAssetsFilters, Map map, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = getAssetsFilters.assetFilter;
        }
        if ((i10 & 2) != 0) {
            list = getAssetsFilters.assetTypeFilter;
        }
        if ((i10 & 4) != 0) {
            list2 = getAssetsFilters.chainFilter;
        }
        return getAssetsFilters.copy(map, list, list2);
    }

    public final Map<String, List<AddressOrNative>> component1() {
        return this.assetFilter;
    }

    public final List<AssetType> component2() {
        return this.assetTypeFilter;
    }

    public final List<String> component3() {
        return this.chainFilter;
    }

    @NotNull
    public final GetAssetsFilters copy(Map<String, ? extends List<? extends AddressOrNative>> assetFilter, List<? extends AssetType> assetTypeFilter, List<String> chainFilter) {
        return new GetAssetsFilters(assetFilter, assetTypeFilter, chainFilter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetAssetsFilters)) {
            return false;
        }
        GetAssetsFilters getAssetsFilters = (GetAssetsFilters) other;
        return Intrinsics.areEqual(this.assetFilter, getAssetsFilters.assetFilter) && Intrinsics.areEqual(this.assetTypeFilter, getAssetsFilters.assetTypeFilter) && Intrinsics.areEqual(this.chainFilter, getAssetsFilters.chainFilter);
    }

    public final Map<String, List<AddressOrNative>> getAssetFilter() {
        return this.assetFilter;
    }

    public final List<AssetType> getAssetTypeFilter() {
        return this.assetTypeFilter;
    }

    public final List<String> getChainFilter() {
        return this.chainFilter;
    }

    public int hashCode() {
        Map<String, ? extends List<? extends AddressOrNative>> map = this.assetFilter;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        List<? extends AssetType> list = this.assetTypeFilter;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.chainFilter;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setAssetFilter(Map<String, ? extends List<? extends AddressOrNative>> map) {
        this.assetFilter = map;
    }

    public final void setAssetTypeFilter(List<? extends AssetType> list) {
        this.assetTypeFilter = list;
    }

    public final void setChainFilter(List<String> list) {
        this.chainFilter = list;
    }

    @NotNull
    public String toString() {
        return "GetAssetsFilters(assetFilter=" + this.assetFilter + ", assetTypeFilter=" + this.assetTypeFilter + ", chainFilter=" + this.chainFilter + ")";
    }
}
