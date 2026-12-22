package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J8\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lpro/xworld/app/net/bean/StakeInfo;", "", "totalBuild", "", "productList", "", "Lpro/xworld/app/net/bean/StakeProduct;", "innerType", "", "<init>", "(Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;)V", "getTotalBuild", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getProductList", "()Ljava/util/List;", "getInnerType", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;)Lpro/xworld/app/net/bean/StakeInfo;", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class StakeInfo {

    @SerializedName("inner_type")
    private final String innerType;

    @SerializedName("product_ranking")
    private final List<StakeProduct> productList;

    @SerializedName("total_build")
    private final Long totalBuild;

    public StakeInfo(Long l10, List<StakeProduct> list, String str) {
        this.totalBuild = l10;
        this.productList = list;
        this.innerType = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StakeInfo copy$default(StakeInfo stakeInfo, Long l10, List list, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = stakeInfo.totalBuild;
        }
        if ((i10 & 2) != 0) {
            list = stakeInfo.productList;
        }
        if ((i10 & 4) != 0) {
            str = stakeInfo.innerType;
        }
        return stakeInfo.copy(l10, list, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getTotalBuild() {
        return this.totalBuild;
    }

    public final List<StakeProduct> component2() {
        return this.productList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInnerType() {
        return this.innerType;
    }

    @NotNull
    public final StakeInfo copy(Long totalBuild, List<StakeProduct> productList, String innerType) {
        return new StakeInfo(totalBuild, productList, innerType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StakeInfo)) {
            return false;
        }
        StakeInfo stakeInfo = (StakeInfo) other;
        return Intrinsics.areEqual(this.totalBuild, stakeInfo.totalBuild) && Intrinsics.areEqual(this.productList, stakeInfo.productList) && Intrinsics.areEqual(this.innerType, stakeInfo.innerType);
    }

    public final String getInnerType() {
        return this.innerType;
    }

    public final List<StakeProduct> getProductList() {
        return this.productList;
    }

    public final Long getTotalBuild() {
        return this.totalBuild;
    }

    public int hashCode() {
        Long l10 = this.totalBuild;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        List<StakeProduct> list = this.productList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.innerType;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StakeInfo(totalBuild=" + this.totalBuild + ", productList=" + this.productList + ", innerType=" + this.innerType + ')';
    }
}
