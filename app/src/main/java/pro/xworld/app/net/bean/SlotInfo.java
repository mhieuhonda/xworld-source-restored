package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lpro/xworld/app/net/bean/SlotInfo;", "", "aiagentId", "", "<init>", "(Ljava/lang/Integer;)V", "getAiagentId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lpro/xworld/app/net/bean/SlotInfo;", "equals", "", "other", "hashCode", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SlotInfo {

    @SerializedName("aiagent_id")
    private final Integer aiagentId;

    public SlotInfo(Integer num) {
        this.aiagentId = num;
    }

    public static /* synthetic */ SlotInfo copy$default(SlotInfo slotInfo, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = slotInfo.aiagentId;
        }
        return slotInfo.copy(num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getAiagentId() {
        return this.aiagentId;
    }

    @NotNull
    public final SlotInfo copy(Integer aiagentId) {
        return new SlotInfo(aiagentId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SlotInfo) && Intrinsics.areEqual(this.aiagentId, ((SlotInfo) other).aiagentId);
    }

    public final Integer getAiagentId() {
        return this.aiagentId;
    }

    public int hashCode() {
        Integer num = this.aiagentId;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    @NotNull
    public String toString() {
        return "SlotInfo(aiagentId=" + this.aiagentId + ')';
    }
}
