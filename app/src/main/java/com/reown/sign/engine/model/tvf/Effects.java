package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.reown.sign.engine.model.tvf.SignAndExecute$Effects, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000b¨\u0006\u001f"}, d2 = {"com/reown/sign/engine/model/tvf/SignAndExecute$Effects", "", "Lcom/reown/sign/engine/model/tvf/SignAndExecute$Status;", "status", "Lcom/reown/sign/engine/model/tvf/SignAndExecute$GasUsed;", "gas_used", "<init>", "(Lcom/reown/sign/engine/model/tvf/SignAndExecute$Status;Lcom/reown/sign/engine/model/tvf/SignAndExecute$GasUsed;)V", "component1", "()Lcom/reown/sign/engine/model/tvf/SignAndExecute$Status;", "component2", "()Lcom/reown/sign/engine/model/tvf/SignAndExecute$GasUsed;", "Lcom/reown/sign/engine/model/tvf/SignAndExecute$Effects;", "copy", "(Lcom/reown/sign/engine/model/tvf/SignAndExecute$Status;Lcom/reown/sign/engine/model/tvf/SignAndExecute$GasUsed;)Lcom/reown/sign/engine/model/tvf/SignAndExecute$Effects;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/reown/sign/engine/model/tvf/SignAndExecute$Status;", "getStatus", "b", "Lcom/reown/sign/engine/model/tvf/SignAndExecute$GasUsed;", "getGas_used", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Effects {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final Status status;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final GasUsed gas_used;

    public Effects(Status status, GasUsed gasUsed) {
        this.status = status;
        this.gas_used = gasUsed;
    }

    public static /* synthetic */ Effects copy$default(Effects effects, Status status, GasUsed gasUsed, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            status = effects.status;
        }
        if ((i10 & 2) != 0) {
            gasUsed = effects.gas_used;
        }
        return effects.copy(status, gasUsed);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GasUsed getGas_used() {
        return this.gas_used;
    }

    @NotNull
    public final Effects copy(Status status, GasUsed gas_used) {
        return new Effects(status, gas_used);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Effects)) {
            return false;
        }
        Effects effects = (Effects) other;
        return Intrinsics.areEqual(this.status, effects.status) && Intrinsics.areEqual(this.gas_used, effects.gas_used);
    }

    public final GasUsed getGas_used() {
        return this.gas_used;
    }

    public final Status getStatus() {
        return this.status;
    }

    public int hashCode() {
        Status status = this.status;
        int iHashCode = (status == null ? 0 : status.hashCode()) * 31;
        GasUsed gasUsed = this.gas_used;
        return iHashCode + (gasUsed != null ? gasUsed.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Effects(status=" + this.status + ", gas_used=" + this.gas_used + ")";
    }
}
