package pro.xworld.app.net.bean;

import a2.k;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lpro/xworld/app/net/bean/CplRemainInfo;", "", "remainBuild", "", "remainTaskCnt", "completeTaskCnt", "productId", "", "<init>", "(IIIJ)V", "getRemainBuild", "()I", "getRemainTaskCnt", "getCompleteTaskCnt", "getProductId", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CplRemainInfo {

    @SerializedName("complete_task_cnt")
    private final int completeTaskCnt;

    @SerializedName("product_id")
    private final long productId;

    @SerializedName("remain_build")
    private final int remainBuild;

    @SerializedName("remain_task_cnt")
    private final int remainTaskCnt;

    public CplRemainInfo() {
        this(0, 0, 0, 0L, 15, null);
    }

    public static /* synthetic */ CplRemainInfo copy$default(CplRemainInfo cplRemainInfo, int i10, int i11, int i12, long j10, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = cplRemainInfo.remainBuild;
        }
        if ((i13 & 2) != 0) {
            i11 = cplRemainInfo.remainTaskCnt;
        }
        if ((i13 & 4) != 0) {
            i12 = cplRemainInfo.completeTaskCnt;
        }
        if ((i13 & 8) != 0) {
            j10 = cplRemainInfo.productId;
        }
        int i14 = i12;
        return cplRemainInfo.copy(i10, i11, i14, j10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRemainBuild() {
        return this.remainBuild;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRemainTaskCnt() {
        return this.remainTaskCnt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCompleteTaskCnt() {
        return this.completeTaskCnt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getProductId() {
        return this.productId;
    }

    @NotNull
    public final CplRemainInfo copy(int remainBuild, int remainTaskCnt, int completeTaskCnt, long productId) {
        return new CplRemainInfo(remainBuild, remainTaskCnt, completeTaskCnt, productId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CplRemainInfo)) {
            return false;
        }
        CplRemainInfo cplRemainInfo = (CplRemainInfo) other;
        return this.remainBuild == cplRemainInfo.remainBuild && this.remainTaskCnt == cplRemainInfo.remainTaskCnt && this.completeTaskCnt == cplRemainInfo.completeTaskCnt && this.productId == cplRemainInfo.productId;
    }

    public final int getCompleteTaskCnt() {
        return this.completeTaskCnt;
    }

    public final long getProductId() {
        return this.productId;
    }

    public final int getRemainBuild() {
        return this.remainBuild;
    }

    public final int getRemainTaskCnt() {
        return this.remainTaskCnt;
    }

    public int hashCode() {
        return (((((this.remainBuild * 31) + this.remainTaskCnt) * 31) + this.completeTaskCnt) * 31) + k.a(this.productId);
    }

    @NotNull
    public String toString() {
        return "CplRemainInfo(remainBuild=" + this.remainBuild + ", remainTaskCnt=" + this.remainTaskCnt + ", completeTaskCnt=" + this.completeTaskCnt + ", productId=" + this.productId + ')';
    }

    public CplRemainInfo(int i10, int i11, int i12, long j10) {
        this.remainBuild = i10;
        this.remainTaskCnt = i11;
        this.completeTaskCnt = i12;
        this.productId = j10;
    }

    public /* synthetic */ CplRemainInfo(int i10, int i11, int i12, long j10, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i10, (i13 & 2) != 0 ? 0 : i11, (i13 & 4) != 0 ? 0 : i12, (i13 & 8) != 0 ? 0L : j10);
    }
}
