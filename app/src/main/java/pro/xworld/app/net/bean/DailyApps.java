package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lpro/xworld/app/net/bean/DailyApps;", "", "lottery", "Lpro/xworld/app/net/bean/Lottery;", "rcmdApps", "", "Lpro/xworld/app/net/bean/CPLTask;", "<init>", "(Lpro/xworld/app/net/bean/Lottery;Ljava/util/List;)V", "getLottery", "()Lpro/xworld/app/net/bean/Lottery;", "getRcmdApps", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DailyApps {

    @SerializedName("lottery")
    private final Lottery lottery;

    @SerializedName("rcmd_apps")
    private final List<CPLTask> rcmdApps;

    public DailyApps(Lottery lottery, List<CPLTask> list) {
        this.lottery = lottery;
        this.rcmdApps = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DailyApps copy$default(DailyApps dailyApps, Lottery lottery, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lottery = dailyApps.lottery;
        }
        if ((i10 & 2) != 0) {
            list = dailyApps.rcmdApps;
        }
        return dailyApps.copy(lottery, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Lottery getLottery() {
        return this.lottery;
    }

    public final List<CPLTask> component2() {
        return this.rcmdApps;
    }

    @NotNull
    public final DailyApps copy(Lottery lottery, List<CPLTask> rcmdApps) {
        return new DailyApps(lottery, rcmdApps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyApps)) {
            return false;
        }
        DailyApps dailyApps = (DailyApps) other;
        return Intrinsics.areEqual(this.lottery, dailyApps.lottery) && Intrinsics.areEqual(this.rcmdApps, dailyApps.rcmdApps);
    }

    public final Lottery getLottery() {
        return this.lottery;
    }

    public final List<CPLTask> getRcmdApps() {
        return this.rcmdApps;
    }

    public int hashCode() {
        Lottery lottery = this.lottery;
        int iHashCode = (lottery == null ? 0 : lottery.hashCode()) * 31;
        List<CPLTask> list = this.rcmdApps;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DailyApps(lottery=" + this.lottery + ", rcmdApps=" + this.rcmdApps + ')';
    }
}
