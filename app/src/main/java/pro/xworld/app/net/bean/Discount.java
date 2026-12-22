package pro.xworld.app.net.bean;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lpro/xworld/app/net/bean/Discount;", "", FirebaseAnalytics.Param.DISCOUNT, "Lpro/xworld/app/net/bean/DiscountInfo;", "<init>", "(Lpro/xworld/app/net/bean/DiscountInfo;)V", "getDiscount", "()Lpro/xworld/app/net/bean/DiscountInfo;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Discount {

    @SerializedName(FirebaseAnalytics.Param.DISCOUNT)
    private final DiscountInfo discount;

    public Discount(DiscountInfo discountInfo) {
        this.discount = discountInfo;
    }

    public static /* synthetic */ Discount copy$default(Discount discount, DiscountInfo discountInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            discountInfo = discount.discount;
        }
        return discount.copy(discountInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DiscountInfo getDiscount() {
        return this.discount;
    }

    @NotNull
    public final Discount copy(DiscountInfo discount) {
        return new Discount(discount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Discount) && Intrinsics.areEqual(this.discount, ((Discount) other).discount);
    }

    public final DiscountInfo getDiscount() {
        return this.discount;
    }

    public int hashCode() {
        DiscountInfo discountInfo = this.discount;
        if (discountInfo == null) {
            return 0;
        }
        return discountInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "Discount(discount=" + this.discount + ')';
    }
}
