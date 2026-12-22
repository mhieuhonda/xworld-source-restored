package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lpro/xworld/app/net/bean/DayMission;", "", "recommendMission", "Lpro/xworld/app/net/bean/ShowMission;", "appMission", "<init>", "(Lpro/xworld/app/net/bean/ShowMission;Lpro/xworld/app/net/bean/ShowMission;)V", "getRecommendMission", "()Lpro/xworld/app/net/bean/ShowMission;", "getAppMission", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DayMission {

    @SerializedName("android_show_top_1")
    private final ShowMission appMission;

    @SerializedName("android_show_top_0")
    private final ShowMission recommendMission;

    public DayMission(ShowMission showMission, ShowMission showMission2) {
        this.recommendMission = showMission;
        this.appMission = showMission2;
    }

    public static /* synthetic */ DayMission copy$default(DayMission dayMission, ShowMission showMission, ShowMission showMission2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            showMission = dayMission.recommendMission;
        }
        if ((i10 & 2) != 0) {
            showMission2 = dayMission.appMission;
        }
        return dayMission.copy(showMission, showMission2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ShowMission getRecommendMission() {
        return this.recommendMission;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ShowMission getAppMission() {
        return this.appMission;
    }

    @NotNull
    public final DayMission copy(ShowMission recommendMission, ShowMission appMission) {
        return new DayMission(recommendMission, appMission);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DayMission)) {
            return false;
        }
        DayMission dayMission = (DayMission) other;
        return Intrinsics.areEqual(this.recommendMission, dayMission.recommendMission) && Intrinsics.areEqual(this.appMission, dayMission.appMission);
    }

    public final ShowMission getAppMission() {
        return this.appMission;
    }

    public final ShowMission getRecommendMission() {
        return this.recommendMission;
    }

    public int hashCode() {
        ShowMission showMission = this.recommendMission;
        int iHashCode = (showMission == null ? 0 : showMission.hashCode()) * 31;
        ShowMission showMission2 = this.appMission;
        return iHashCode + (showMission2 != null ? showMission2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DayMission(recommendMission=" + this.recommendMission + ", appMission=" + this.appMission + ')';
    }
}
