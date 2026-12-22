package com.reown.foundation.network.model;

import a2.k;
import com.reown.foundation.network.model.RelayDTO;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.reown.foundation.network.model.RelayDTO$Subscription$Result$JsonRpcError, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0011\u001a\u00020\u00102\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u000f¨\u0006%"}, d2 = {"com/reown/foundation/network/model/RelayDTO$Subscription$Result$JsonRpcError", "Lcom/reown/foundation/network/model/RelayDTO$Subscription;", "", "jsonrpc", "Lcom/reown/foundation/network/model/RelayDTO$Error;", "error", "", "id", "<init>", "(Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Error;J)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/reown/foundation/network/model/RelayDTO$Error;", "component3", "()J", "Lcom/reown/foundation/network/model/RelayDTO$Subscription$Result$JsonRpcError;", "copy", "(Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Error;J)Lcom/reown/foundation/network/model/RelayDTO$Subscription$Result$JsonRpcError;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getJsonrpc", "b", "Lcom/reown/foundation/network/model/RelayDTO$Error;", "getError", "c", "J", "getId", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class JsonRpcError extends RelayDTO.Subscription {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final String jsonrpc;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final RelayDTO.Error error;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public final long id;

    public /* synthetic */ JsonRpcError(String str, RelayDTO.Error error, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "2.0" : str, error, j10);
    }

    public static /* synthetic */ JsonRpcError copy$default(JsonRpcError jsonRpcError, String str, RelayDTO.Error error, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = jsonRpcError.jsonrpc;
        }
        if ((i10 & 2) != 0) {
            error = jsonRpcError.error;
        }
        if ((i10 & 4) != 0) {
            j10 = jsonRpcError.id;
        }
        return jsonRpcError.copy(str, error, j10);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getJsonrpc() {
        return this.jsonrpc;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RelayDTO.Error getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    public final JsonRpcError copy(@Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "error") @NotNull RelayDTO.Error error, @Json(name = "id") long id2) {
        Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
        Intrinsics.checkNotNullParameter(error, "error");
        return new JsonRpcError(jsonrpc, error, id2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JsonRpcError)) {
            return false;
        }
        JsonRpcError jsonRpcError = (JsonRpcError) other;
        return Intrinsics.areEqual(this.jsonrpc, jsonRpcError.jsonrpc) && Intrinsics.areEqual(this.error, jsonRpcError.error) && this.id == jsonRpcError.id;
    }

    @NotNull
    public final RelayDTO.Error getError() {
        return this.error;
    }

    @Override // com.reown.foundation.network.model.RelayDTO
    public long getId() {
        return this.id;
    }

    @Override // com.reown.foundation.network.model.RelayDTO
    @NotNull
    public String getJsonrpc() {
        return this.jsonrpc;
    }

    public int hashCode() {
        return (((this.jsonrpc.hashCode() * 31) + this.error.hashCode()) * 31) + k.a(this.id);
    }

    @NotNull
    public String toString() {
        return "JsonRpcError(jsonrpc=" + this.jsonrpc + ", error=" + this.error + ", id=" + this.id + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonRpcError(@Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "error") @NotNull RelayDTO.Error error, @Json(name = "id") long j10) {
        super(null);
        Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
        Intrinsics.checkNotNullParameter(error, "error");
        this.jsonrpc = jsonrpc;
        this.error = error;
        this.id = j10;
    }
}
