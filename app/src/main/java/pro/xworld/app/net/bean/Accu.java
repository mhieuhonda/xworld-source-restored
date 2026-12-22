package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lpro/xworld/app/net/bean/Accu;", "", "nftExtraContributeTimes", "", "<init>", "(F)V", "getNftExtraContributeTimes", "()F", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Accu {

    @SerializedName("nft_extra_contribute_times")
    private final float nftExtraContributeTimes;

    public Accu(float f10) {
        this.nftExtraContributeTimes = f10;
    }

    public static /* synthetic */ Accu copy$default(Accu accu, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = accu.nftExtraContributeTimes;
        }
        return accu.copy(f10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getNftExtraContributeTimes() {
        return this.nftExtraContributeTimes;
    }

    @NotNull
    public final Accu copy(float nftExtraContributeTimes) {
        return new Accu(nftExtraContributeTimes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Accu) && Float.compare(this.nftExtraContributeTimes, ((Accu) other).nftExtraContributeTimes) == 0;
    }

    public final float getNftExtraContributeTimes() {
        return this.nftExtraContributeTimes;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.nftExtraContributeTimes);
    }

    @NotNull
    public String toString() {
        return "Accu(nftExtraContributeTimes=" + this.nftExtraContributeTimes + ')';
    }
}
