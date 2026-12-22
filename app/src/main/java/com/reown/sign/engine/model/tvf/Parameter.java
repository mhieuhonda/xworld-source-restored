package com.reown.sign.engine.model.tvf;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/reown/sign/engine/model/tvf/Parameter;", "", "", "type_url", "Lcom/reown/sign/engine/model/tvf/ContractValue;", "value", "<init>", "(Ljava/lang/String;Lcom/reown/sign/engine/model/tvf/ContractValue;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/reown/sign/engine/model/tvf/ContractValue;", "copy", "(Ljava/lang/String;Lcom/reown/sign/engine/model/tvf/ContractValue;)Lcom/reown/sign/engine/model/tvf/Parameter;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getType_url", "b", "Lcom/reown/sign/engine/model/tvf/ContractValue;", "getValue", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Parameter {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final String type_url;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final ContractValue value;

    public Parameter(String str, @Json(name = "value") ContractValue contractValue) {
        this.type_url = str;
        this.value = contractValue;
    }

    public static /* synthetic */ Parameter copy$default(Parameter parameter, String str, ContractValue contractValue, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = parameter.type_url;
        }
        if ((i10 & 2) != 0) {
            contractValue = parameter.value;
        }
        return parameter.copy(str, contractValue);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType_url() {
        return this.type_url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContractValue getValue() {
        return this.value;
    }

    @NotNull
    public final Parameter copy(String type_url, @Json(name = "value") ContractValue value) {
        return new Parameter(type_url, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Parameter)) {
            return false;
        }
        Parameter parameter = (Parameter) other;
        return Intrinsics.areEqual(this.type_url, parameter.type_url) && Intrinsics.areEqual(this.value, parameter.value);
    }

    public final String getType_url() {
        return this.type_url;
    }

    public final ContractValue getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.type_url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ContractValue contractValue = this.value;
        return iHashCode + (contractValue != null ? contractValue.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Parameter(type_url=" + this.type_url + ", value=" + this.value + ")";
    }
}
