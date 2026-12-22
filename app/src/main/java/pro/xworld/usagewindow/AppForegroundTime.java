package pro.xworld.usagewindow;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lpro/xworld/usagewindow/AppForegroundTime;", "", "date", "", "foregroundTime", "", "reportedMins", "", "", "<init>", "(Ljava/lang/String;JLjava/util/Set;)V", "getDate", "()Ljava/lang/String;", "getForegroundTime", "()J", "getReportedMins", "()Ljava/util/Set;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AppForegroundTime {

    @SerializedName("date")
    @NotNull
    private final String date;

    @SerializedName("foreground_time")
    private final long foregroundTime;

    @SerializedName("reported_mins")
    private final Set<Integer> reportedMins;

    public AppForegroundTime(@NotNull String date, long j10, Set<Integer> set) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.date = date;
        this.foregroundTime = j10;
        this.reportedMins = set;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppForegroundTime copy$default(AppForegroundTime appForegroundTime, String str, long j10, Set set, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = appForegroundTime.date;
        }
        if ((i10 & 2) != 0) {
            j10 = appForegroundTime.foregroundTime;
        }
        if ((i10 & 4) != 0) {
            set = appForegroundTime.reportedMins;
        }
        return appForegroundTime.copy(str, j10, set);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getForegroundTime() {
        return this.foregroundTime;
    }

    public final Set<Integer> component3() {
        return this.reportedMins;
    }

    @NotNull
    public final AppForegroundTime copy(@NotNull String date, long foregroundTime, Set<Integer> reportedMins) {
        Intrinsics.checkNotNullParameter(date, "date");
        return new AppForegroundTime(date, foregroundTime, reportedMins);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppForegroundTime)) {
            return false;
        }
        AppForegroundTime appForegroundTime = (AppForegroundTime) other;
        return Intrinsics.areEqual(this.date, appForegroundTime.date) && this.foregroundTime == appForegroundTime.foregroundTime && Intrinsics.areEqual(this.reportedMins, appForegroundTime.reportedMins);
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    public final long getForegroundTime() {
        return this.foregroundTime;
    }

    public final Set<Integer> getReportedMins() {
        return this.reportedMins;
    }

    public int hashCode() {
        int iHashCode = ((this.date.hashCode() * 31) + a2.k.a(this.foregroundTime)) * 31;
        Set<Integer> set = this.reportedMins;
        return iHashCode + (set == null ? 0 : set.hashCode());
    }

    @NotNull
    public String toString() {
        return "AppForegroundTime(date=" + this.date + ", foregroundTime=" + this.foregroundTime + ", reportedMins=" + this.reportedMins + ')';
    }
}
