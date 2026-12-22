package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r7.e;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ&\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lpro/xworld/app/net/bean/ReportMiniGame;", "", e.DEFAULT_BUILD_METHOD, "", "reachDailyMax", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getBuild", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getReachDailyMax", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Boolean;)Lpro/xworld/app/net/bean/ReportMiniGame;", "equals", "other", "hashCode", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ReportMiniGame {

    @SerializedName(e.DEFAULT_BUILD_METHOD)
    private final Integer build;

    @SerializedName("reach_daily_max")
    private final Boolean reachDailyMax;

    public ReportMiniGame(Integer num, Boolean bool) {
        this.build = num;
        this.reachDailyMax = bool;
    }

    public static /* synthetic */ ReportMiniGame copy$default(ReportMiniGame reportMiniGame, Integer num, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = reportMiniGame.build;
        }
        if ((i10 & 2) != 0) {
            bool = reportMiniGame.reachDailyMax;
        }
        return reportMiniGame.copy(num, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getBuild() {
        return this.build;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getReachDailyMax() {
        return this.reachDailyMax;
    }

    @NotNull
    public final ReportMiniGame copy(Integer build, Boolean reachDailyMax) {
        return new ReportMiniGame(build, reachDailyMax);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportMiniGame)) {
            return false;
        }
        ReportMiniGame reportMiniGame = (ReportMiniGame) other;
        return Intrinsics.areEqual(this.build, reportMiniGame.build) && Intrinsics.areEqual(this.reachDailyMax, reportMiniGame.reachDailyMax);
    }

    public final Integer getBuild() {
        return this.build;
    }

    public final Boolean getReachDailyMax() {
        return this.reachDailyMax;
    }

    public int hashCode() {
        Integer num = this.build;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.reachDailyMax;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReportMiniGame(build=" + this.build + ", reachDailyMax=" + this.reachDailyMax + ')';
    }
}
