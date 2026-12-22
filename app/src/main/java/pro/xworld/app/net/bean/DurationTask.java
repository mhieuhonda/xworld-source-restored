package pro.xworld.app.net.bean;

import com.facebook.internal.ServerProtocol;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0016J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J<\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u001bJ\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lpro/xworld/app/net/bean/DurationTask;", "", "durationTaskId", "", "duration", "curDuration", ServerProtocol.DIALOG_PARAM_STATE, "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;I)V", "getDurationTaskId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDuration", "getCurDuration", "getState", "()I", "setState", "(I)V", "equals", "", "other", "hashCode", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;I)Lpro/xworld/app/net/bean/DurationTask;", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DurationTask {

    @SerializedName("cur_duration")
    private final Integer curDuration;

    @SerializedName("duration")
    private final Integer duration;

    @SerializedName("duration_task_id")
    private final Integer durationTaskId;

    @SerializedName(ServerProtocol.DIALOG_PARAM_STATE)
    private int state;

    public DurationTask(Integer num, Integer num2, Integer num3, int i10) {
        this.durationTaskId = num;
        this.duration = num2;
        this.curDuration = num3;
        this.state = i10;
    }

    public static /* synthetic */ DurationTask copy$default(DurationTask durationTask, Integer num, Integer num2, Integer num3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = durationTask.durationTaskId;
        }
        if ((i11 & 2) != 0) {
            num2 = durationTask.duration;
        }
        if ((i11 & 4) != 0) {
            num3 = durationTask.curDuration;
        }
        if ((i11 & 8) != 0) {
            i10 = durationTask.state;
        }
        return durationTask.copy(num, num2, num3, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getDurationTaskId() {
        return this.durationTaskId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getCurDuration() {
        return this.curDuration;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getState() {
        return this.state;
    }

    @NotNull
    public final DurationTask copy(Integer durationTaskId, Integer duration, Integer curDuration, int state) {
        return new DurationTask(durationTaskId, duration, curDuration, state);
    }

    public boolean equals(Object other) {
        if (!(other instanceof DurationTask)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        DurationTask durationTask = (DurationTask) other;
        return Intrinsics.areEqual(this.durationTaskId, durationTask.durationTaskId) && Intrinsics.areEqual(this.duration, durationTask.duration) && Intrinsics.areEqual(this.curDuration, durationTask.curDuration) && this.state == durationTask.state;
    }

    public final Integer getCurDuration() {
        return this.curDuration;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final Integer getDurationTaskId() {
        return this.durationTaskId;
    }

    public final int getState() {
        return this.state;
    }

    public int hashCode() {
        Integer num = this.durationTaskId;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        Integer num2 = this.duration;
        int iIntValue2 = (iIntValue + (num2 != null ? num2.intValue() : 0)) * 31;
        Integer num3 = this.curDuration;
        return ((iIntValue2 + (num3 != null ? num3.intValue() : 0)) * 31) + this.state;
    }

    public final void setState(int i10) {
        this.state = i10;
    }

    @NotNull
    public String toString() {
        return "DurationTask(durationTaskId=" + this.durationTaskId + ", duration=" + this.duration + ", curDuration=" + this.curDuration + ", state=" + this.state + ')';
    }
}
