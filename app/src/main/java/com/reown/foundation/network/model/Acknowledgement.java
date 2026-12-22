package com.reown.foundation.network.model;

import a2.k;
import androidx.compose.animation.f;
import com.reown.foundation.network.model.RelayDTO;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.reown.foundation.network.model.RelayDTO$Subscription$Result$Acknowledgement, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0011\u001a\u00020\u00102\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000f¨\u0006$"}, d2 = {"com/reown/foundation/network/model/RelayDTO$Subscription$Result$Acknowledgement", "Lcom/reown/foundation/network/model/RelayDTO$Subscription;", "", "id", "", "jsonrpc", "", "result", "<init>", "(JLjava/lang/String;Z)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Z", "Lcom/reown/foundation/network/model/RelayDTO$Subscription$Result$Acknowledgement;", "copy", "(JLjava/lang/String;Z)Lcom/reown/foundation/network/model/RelayDTO$Subscription$Result$Acknowledgement;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "Z", "getResult", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Acknowledgement extends RelayDTO.Subscription {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final long id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final String jsonrpc;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public final boolean result;

    public /* synthetic */ Acknowledgement(long j10, String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, (i10 & 2) != 0 ? "2.0" : str, z10);
    }

    public static /* synthetic */ Acknowledgement copy$default(Acknowledgement acknowledgement, long j10, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = acknowledgement.id;
        }
        if ((i10 & 2) != 0) {
            str = acknowledgement.jsonrpc;
        }
        if ((i10 & 4) != 0) {
            z10 = acknowledgement.result;
        }
        return acknowledgement.copy(j10, str, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getJsonrpc() {
        return this.jsonrpc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getResult() {
        return this.result;
    }

    @NotNull
    public final Acknowledgement copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "result") boolean result) {
        Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
        return new Acknowledgement(id2, jsonrpc, result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Acknowledgement)) {
            return false;
        }
        Acknowledgement acknowledgement = (Acknowledgement) other;
        return this.id == acknowledgement.id && Intrinsics.areEqual(this.jsonrpc, acknowledgement.jsonrpc) && this.result == acknowledgement.result;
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

    public final boolean getResult() {
        return this.result;
    }

    public int hashCode() {
        return (((k.a(this.id) * 31) + this.jsonrpc.hashCode()) * 31) + f.a(this.result);
    }

    @NotNull
    public String toString() {
        return "Acknowledgement(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", result=" + this.result + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Acknowledgement(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "result") boolean z10) {
        super(null);
        Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
        this.id = j10;
        this.jsonrpc = jsonrpc;
        this.result = z10;
    }
}
