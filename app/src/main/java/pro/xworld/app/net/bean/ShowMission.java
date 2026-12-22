package pro.xworld.app.net.bean;

import com.facebook.internal.ServerProtocol;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lpro/xworld/app/net/bean/ShowMission;", "", "maxProgressValue", "", "progress", ServerProtocol.DIALOG_PARAM_STATE, "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getMaxProgressValue", "()Ljava/lang/String;", "getProgress", "getState", "()I", "getName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ShowMission {

    @SerializedName("max_progress_value")
    private final String maxProgressValue;

    @SerializedName("name")
    private final String name;

    @SerializedName("progress")
    private final String progress;

    @SerializedName(ServerProtocol.DIALOG_PARAM_STATE)
    private final int state;

    public ShowMission(String str, String str2, int i10, String str3) {
        this.maxProgressValue = str;
        this.progress = str2;
        this.state = i10;
        this.name = str3;
    }

    public static /* synthetic */ ShowMission copy$default(ShowMission showMission, String str, String str2, int i10, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = showMission.maxProgressValue;
        }
        if ((i11 & 2) != 0) {
            str2 = showMission.progress;
        }
        if ((i11 & 4) != 0) {
            i10 = showMission.state;
        }
        if ((i11 & 8) != 0) {
            str3 = showMission.name;
        }
        return showMission.copy(str, str2, i10, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMaxProgressValue() {
        return this.maxProgressValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final ShowMission copy(String maxProgressValue, String progress, int state, String name) {
        return new ShowMission(maxProgressValue, progress, state, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowMission)) {
            return false;
        }
        ShowMission showMission = (ShowMission) other;
        return Intrinsics.areEqual(this.maxProgressValue, showMission.maxProgressValue) && Intrinsics.areEqual(this.progress, showMission.progress) && this.state == showMission.state && Intrinsics.areEqual(this.name, showMission.name);
    }

    public final String getMaxProgressValue() {
        return this.maxProgressValue;
    }

    public final String getName() {
        return this.name;
    }

    public final String getProgress() {
        return this.progress;
    }

    public final int getState() {
        return this.state;
    }

    public int hashCode() {
        String str = this.maxProgressValue;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.progress;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.state) * 31;
        String str3 = this.name;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShowMission(maxProgressValue=" + this.maxProgressValue + ", progress=" + this.progress + ", state=" + this.state + ", name=" + this.name + ')';
    }
}
