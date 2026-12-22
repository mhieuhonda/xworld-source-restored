package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ&\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lpro/xworld/app/net/bean/TimeLimit;", "", "freeWithdraw", "", "remainSecs", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Long;)V", "getFreeWithdraw", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getRemainSecs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Long;)Lpro/xworld/app/net/bean/TimeLimit;", "equals", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TimeLimit {

    @SerializedName("free_withdraw")
    private final Boolean freeWithdraw;

    @SerializedName("remain_secs")
    private final Long remainSecs;

    public TimeLimit(Boolean bool, Long l10) {
        this.freeWithdraw = bool;
        this.remainSecs = l10;
    }

    public static /* synthetic */ TimeLimit copy$default(TimeLimit timeLimit, Boolean bool, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = timeLimit.freeWithdraw;
        }
        if ((i10 & 2) != 0) {
            l10 = timeLimit.remainSecs;
        }
        return timeLimit.copy(bool, l10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getFreeWithdraw() {
        return this.freeWithdraw;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getRemainSecs() {
        return this.remainSecs;
    }

    @NotNull
    public final TimeLimit copy(Boolean freeWithdraw, Long remainSecs) {
        return new TimeLimit(freeWithdraw, remainSecs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeLimit)) {
            return false;
        }
        TimeLimit timeLimit = (TimeLimit) other;
        return Intrinsics.areEqual(this.freeWithdraw, timeLimit.freeWithdraw) && Intrinsics.areEqual(this.remainSecs, timeLimit.remainSecs);
    }

    public final Boolean getFreeWithdraw() {
        return this.freeWithdraw;
    }

    public final Long getRemainSecs() {
        return this.remainSecs;
    }

    public int hashCode() {
        Boolean bool = this.freeWithdraw;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l10 = this.remainSecs;
        return iHashCode + (l10 != null ? l10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TimeLimit(freeWithdraw=" + this.freeWithdraw + ", remainSecs=" + this.remainSecs + ')';
    }
}
