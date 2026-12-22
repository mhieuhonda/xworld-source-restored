package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lpro/xworld/app/net/bean/ProductInfo;", "", "appList", "", "Lpro/xworld/app/net/bean/ProductData;", "products", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getAppList", "()Ljava/util/List;", "getProducts", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductInfo {

    @SerializedName("applist")
    private final List<ProductData> appList;

    @SerializedName("products")
    private final List<ProductData> products;

    public ProductInfo(List<ProductData> list, List<ProductData> list2) {
        this.appList = list;
        this.products = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductInfo copy$default(ProductInfo productInfo, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = productInfo.appList;
        }
        if ((i10 & 2) != 0) {
            list2 = productInfo.products;
        }
        return productInfo.copy(list, list2);
    }

    public final List<ProductData> component1() {
        return this.appList;
    }

    public final List<ProductData> component2() {
        return this.products;
    }

    @NotNull
    public final ProductInfo copy(List<ProductData> appList, List<ProductData> products) {
        return new ProductInfo(appList, products);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductInfo)) {
            return false;
        }
        ProductInfo productInfo = (ProductInfo) other;
        return Intrinsics.areEqual(this.appList, productInfo.appList) && Intrinsics.areEqual(this.products, productInfo.products);
    }

    public final List<ProductData> getAppList() {
        return this.appList;
    }

    public final List<ProductData> getProducts() {
        return this.products;
    }

    public int hashCode() {
        List<ProductData> list = this.appList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<ProductData> list2 = this.products;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductInfo(appList=" + this.appList + ", products=" + this.products + ')';
    }
}
