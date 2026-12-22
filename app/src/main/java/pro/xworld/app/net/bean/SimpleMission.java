package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lpro/xworld/app/net/bean/SimpleMission;", "", "id", "", "mainMissionId", "cplData", "Lpro/xworld/app/net/bean/CplData;", "<init>", "(IILpro/xworld/app/net/bean/CplData;)V", "getId", "()I", "getMainMissionId", "getCplData", "()Lpro/xworld/app/net/bean/CplData;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SimpleMission {

    @SerializedName("cpl_data")
    private final CplData cplData;

    @SerializedName("id")
    private final int id;

    @SerializedName("main_mission_id")
    private final int mainMissionId;

    public SimpleMission(int i10, int i11, CplData cplData) {
        this.id = i10;
        this.mainMissionId = i11;
        this.cplData = cplData;
    }

    public static /* synthetic */ SimpleMission copy$default(SimpleMission simpleMission, int i10, int i11, CplData cplData, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = simpleMission.id;
        }
        if ((i12 & 2) != 0) {
            i11 = simpleMission.mainMissionId;
        }
        if ((i12 & 4) != 0) {
            cplData = simpleMission.cplData;
        }
        return simpleMission.copy(i10, i11, cplData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMainMissionId() {
        return this.mainMissionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CplData getCplData() {
        return this.cplData;
    }

    @NotNull
    public final SimpleMission copy(int id2, int mainMissionId, CplData cplData) {
        return new SimpleMission(id2, mainMissionId, cplData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleMission)) {
            return false;
        }
        SimpleMission simpleMission = (SimpleMission) other;
        return this.id == simpleMission.id && this.mainMissionId == simpleMission.mainMissionId && Intrinsics.areEqual(this.cplData, simpleMission.cplData);
    }

    public final CplData getCplData() {
        return this.cplData;
    }

    public final int getId() {
        return this.id;
    }

    public final int getMainMissionId() {
        return this.mainMissionId;
    }

    public int hashCode() {
        int i10 = ((this.id * 31) + this.mainMissionId) * 31;
        CplData cplData = this.cplData;
        return i10 + (cplData == null ? 0 : cplData.hashCode());
    }

    @NotNull
    public String toString() {
        return "SimpleMission(id=" + this.id + ", mainMissionId=" + this.mainMissionId + ", cplData=" + this.cplData + ')';
    }
}
