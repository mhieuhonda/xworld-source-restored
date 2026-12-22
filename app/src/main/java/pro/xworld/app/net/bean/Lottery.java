package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ&\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lpro/xworld/app/net/bean/Lottery;", "", "endTime", "", "awardUsdt", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Double;)V", "getEndTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAwardUsdt", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Double;)Lpro/xworld/app/net/bean/Lottery;", "equals", "", "other", "hashCode", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Lottery {

    @SerializedName("award_usdt")
    private final Double awardUsdt;

    @SerializedName("end_time")
    private final Integer endTime;

    public Lottery(Integer num, Double d10) {
        this.endTime = num;
        this.awardUsdt = d10;
    }

    public static /* synthetic */ Lottery copy$default(Lottery lottery, Integer num, Double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = lottery.endTime;
        }
        if ((i10 & 2) != 0) {
            d10 = lottery.awardUsdt;
        }
        return lottery.copy(num, d10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getAwardUsdt() {
        return this.awardUsdt;
    }

    @NotNull
    public final Lottery copy(Integer endTime, Double awardUsdt) {
        return new Lottery(endTime, awardUsdt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Lottery)) {
            return false;
        }
        Lottery lottery = (Lottery) other;
        return Intrinsics.areEqual(this.endTime, lottery.endTime) && Intrinsics.areEqual((Object) this.awardUsdt, (Object) lottery.awardUsdt);
    }

    public final Double getAwardUsdt() {
        return this.awardUsdt;
    }

    public final Integer getEndTime() {
        return this.endTime;
    }

    public int hashCode() {
        Integer num = this.endTime;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Double d10 = this.awardUsdt;
        return iHashCode + (d10 != null ? d10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Lottery(endTime=" + this.endTime + ", awardUsdt=" + this.awardUsdt + ')';
    }
}
