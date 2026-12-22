package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/reown/sign/engine/model/tvf/Contract;", "", "Lcom/reown/sign/engine/model/tvf/Parameter;", "parameter", "", "type", "<init>", "(Lcom/reown/sign/engine/model/tvf/Parameter;Ljava/lang/String;)V", "component1", "()Lcom/reown/sign/engine/model/tvf/Parameter;", "component2", "()Ljava/lang/String;", "copy", "(Lcom/reown/sign/engine/model/tvf/Parameter;Ljava/lang/String;)Lcom/reown/sign/engine/model/tvf/Contract;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/reown/sign/engine/model/tvf/Parameter;", "getParameter", "b", "Ljava/lang/String;", "getType", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Contract {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final Parameter parameter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final String type;

    public Contract(Parameter parameter, String str) {
        this.parameter = parameter;
        this.type = str;
    }

    public static /* synthetic */ Contract copy$default(Contract contract, Parameter parameter, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            parameter = contract.parameter;
        }
        if ((i10 & 2) != 0) {
            str = contract.type;
        }
        return contract.copy(parameter, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Parameter getParameter() {
        return this.parameter;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final Contract copy(Parameter parameter, String type) {
        return new Contract(parameter, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Contract)) {
            return false;
        }
        Contract contract = (Contract) other;
        return Intrinsics.areEqual(this.parameter, contract.parameter) && Intrinsics.areEqual(this.type, contract.type);
    }

    public final Parameter getParameter() {
        return this.parameter;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        Parameter parameter = this.parameter;
        int iHashCode = (parameter == null ? 0 : parameter.hashCode()) * 31;
        String str = this.type;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Contract(parameter=" + this.parameter + ", type=" + this.type + ")";
    }
}
