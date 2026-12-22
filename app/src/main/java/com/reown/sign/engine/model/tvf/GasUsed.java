package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.reown.sign.engine.model.tvf.SignAndExecute$GasUsed, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\t¨\u0006 "}, d2 = {"com/reown/sign/engine/model/tvf/SignAndExecute$GasUsed", "", "", "computation_cost", "storage_cost", "storage_rebate", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "component1", "()Ljava/lang/Long;", "component2", "component3", "Lcom/reown/sign/engine/model/tvf/SignAndExecute$GasUsed;", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/reown/sign/engine/model/tvf/SignAndExecute$GasUsed;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Long;", "getComputation_cost", "b", "getStorage_cost", "c", "getStorage_rebate", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GasUsed {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final Long computation_cost;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final Long storage_cost;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public final Long storage_rebate;

    public GasUsed(Long l10, Long l11, Long l12) {
        this.computation_cost = l10;
        this.storage_cost = l11;
        this.storage_rebate = l12;
    }

    public static /* synthetic */ GasUsed copy$default(GasUsed gasUsed, Long l10, Long l11, Long l12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = gasUsed.computation_cost;
        }
        if ((i10 & 2) != 0) {
            l11 = gasUsed.storage_cost;
        }
        if ((i10 & 4) != 0) {
            l12 = gasUsed.storage_rebate;
        }
        return gasUsed.copy(l10, l11, l12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getComputation_cost() {
        return this.computation_cost;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getStorage_cost() {
        return this.storage_cost;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getStorage_rebate() {
        return this.storage_rebate;
    }

    @NotNull
    public final GasUsed copy(Long computation_cost, Long storage_cost, Long storage_rebate) {
        return new GasUsed(computation_cost, storage_cost, storage_rebate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GasUsed)) {
            return false;
        }
        GasUsed gasUsed = (GasUsed) other;
        return Intrinsics.areEqual(this.computation_cost, gasUsed.computation_cost) && Intrinsics.areEqual(this.storage_cost, gasUsed.storage_cost) && Intrinsics.areEqual(this.storage_rebate, gasUsed.storage_rebate);
    }

    public final Long getComputation_cost() {
        return this.computation_cost;
    }

    public final Long getStorage_cost() {
        return this.storage_cost;
    }

    public final Long getStorage_rebate() {
        return this.storage_rebate;
    }

    public int hashCode() {
        Long l10 = this.computation_cost;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Long l11 = this.storage_cost;
        int iHashCode2 = (iHashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.storage_rebate;
        return iHashCode2 + (l12 != null ? l12.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GasUsed(computation_cost=" + this.computation_cost + ", storage_cost=" + this.storage_cost + ", storage_rebate=" + this.storage_rebate + ")";
    }
}
