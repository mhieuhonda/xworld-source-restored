package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lpro/xworld/app/net/bean/MiningInfo;", "", "status", "", "petNftId", "", "aiAgentId", "remainSecs", "<init>", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;)V", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPetNftId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAiAgentId", "getRemainSecs", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;)Lpro/xworld/app/net/bean/MiningInfo;", "equals", "", "other", "hashCode", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MiningInfo {

    @SerializedName("aiagent_id")
    private final Integer aiAgentId;

    @SerializedName("pet_nft_id")
    private final Long petNftId;

    @SerializedName("remain_secs")
    private final Long remainSecs;

    @SerializedName("status")
    private final Integer status;

    public MiningInfo(Integer num, Long l10, Integer num2, Long l11) {
        this.status = num;
        this.petNftId = l10;
        this.aiAgentId = num2;
        this.remainSecs = l11;
    }

    public static /* synthetic */ MiningInfo copy$default(MiningInfo miningInfo, Integer num, Long l10, Integer num2, Long l11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = miningInfo.status;
        }
        if ((i10 & 2) != 0) {
            l10 = miningInfo.petNftId;
        }
        if ((i10 & 4) != 0) {
            num2 = miningInfo.aiAgentId;
        }
        if ((i10 & 8) != 0) {
            l11 = miningInfo.remainSecs;
        }
        return miningInfo.copy(num, l10, num2, l11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getPetNftId() {
        return this.petNftId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getAiAgentId() {
        return this.aiAgentId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getRemainSecs() {
        return this.remainSecs;
    }

    @NotNull
    public final MiningInfo copy(Integer status, Long petNftId, Integer aiAgentId, Long remainSecs) {
        return new MiningInfo(status, petNftId, aiAgentId, remainSecs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MiningInfo)) {
            return false;
        }
        MiningInfo miningInfo = (MiningInfo) other;
        return Intrinsics.areEqual(this.status, miningInfo.status) && Intrinsics.areEqual(this.petNftId, miningInfo.petNftId) && Intrinsics.areEqual(this.aiAgentId, miningInfo.aiAgentId) && Intrinsics.areEqual(this.remainSecs, miningInfo.remainSecs);
    }

    public final Integer getAiAgentId() {
        return this.aiAgentId;
    }

    public final Long getPetNftId() {
        return this.petNftId;
    }

    public final Long getRemainSecs() {
        return this.remainSecs;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public int hashCode() {
        Integer num = this.status;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l10 = this.petNftId;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Integer num2 = this.aiAgentId;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l11 = this.remainSecs;
        return iHashCode3 + (l11 != null ? l11.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MiningInfo(status=" + this.status + ", petNftId=" + this.petNftId + ", aiAgentId=" + this.aiAgentId + ", remainSecs=" + this.remainSecs + ')';
    }
}
