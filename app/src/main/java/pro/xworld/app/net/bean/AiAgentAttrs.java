package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lpro/xworld/app/net/bean/AiAgentAttrs;", "", "cpl", "bgNHolders", "Lpro/xworld/app/net/bean/BgNHolders;", "<init>", "(Ljava/lang/Object;Lpro/xworld/app/net/bean/BgNHolders;)V", "getCpl", "()Ljava/lang/Object;", "getBgNHolders", "()Lpro/xworld/app/net/bean/BgNHolders;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AiAgentAttrs {

    @SerializedName("bgNholders")
    private final BgNHolders bgNHolders;

    @SerializedName("cpl")
    private final Object cpl;

    public AiAgentAttrs(Object obj, BgNHolders bgNHolders) {
        this.cpl = obj;
        this.bgNHolders = bgNHolders;
    }

    public static /* synthetic */ AiAgentAttrs copy$default(AiAgentAttrs aiAgentAttrs, Object obj, BgNHolders bgNHolders, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = aiAgentAttrs.cpl;
        }
        if ((i10 & 2) != 0) {
            bgNHolders = aiAgentAttrs.bgNHolders;
        }
        return aiAgentAttrs.copy(obj, bgNHolders);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getCpl() {
        return this.cpl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BgNHolders getBgNHolders() {
        return this.bgNHolders;
    }

    @NotNull
    public final AiAgentAttrs copy(Object cpl, BgNHolders bgNHolders) {
        return new AiAgentAttrs(cpl, bgNHolders);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiAgentAttrs)) {
            return false;
        }
        AiAgentAttrs aiAgentAttrs = (AiAgentAttrs) other;
        return Intrinsics.areEqual(this.cpl, aiAgentAttrs.cpl) && Intrinsics.areEqual(this.bgNHolders, aiAgentAttrs.bgNHolders);
    }

    public final BgNHolders getBgNHolders() {
        return this.bgNHolders;
    }

    public final Object getCpl() {
        return this.cpl;
    }

    public int hashCode() {
        Object obj = this.cpl;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        BgNHolders bgNHolders = this.bgNHolders;
        return iHashCode + (bgNHolders != null ? bgNHolders.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AiAgentAttrs(cpl=" + this.cpl + ", bgNHolders=" + this.bgNHolders + ')';
    }
}
