package com.reown.foundation.network.model;

import a2.k;
import androidx.compose.animation.f;
import com.reown.android.push.notifications.PushMessagingService;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import com.vk.silentauth.SilentAuthInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.e;
import ru.ok.android.sdk.d;
import v9.a;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RelayDTO {

    public static abstract class ApproveSession extends RelayDTO {

        public static abstract class Result extends ApproveSession {
            public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000f¨\u0006#"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Result$Acknowledgement;", "Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Result;", "", "id", "", "jsonrpc", "", "result", "<init>", "(JLjava/lang/String;Z)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Z", "copy", "(JLjava/lang/String;Z)Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Result$Acknowledgement;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "Z", "getResult", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Acknowledgement extends Result {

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

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000f¨\u0006$"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Result$JsonRpcError;", "Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Result;", "", "jsonrpc", "Lcom/reown/foundation/network/model/RelayDTO$Error;", "error", "", "id", "<init>", "(Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Error;J)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/reown/foundation/network/model/RelayDTO$Error;", "component3", "()J", "copy", "(Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Error;J)Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Result$JsonRpcError;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getJsonrpc", "b", "Lcom/reown/foundation/network/model/RelayDTO$Error;", "getError", "c", "J", "getId", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class JsonRpcError extends Result {

                /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
                public final String jsonrpc;

                /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
                public final Error error;

                /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
                public final long id;

                public /* synthetic */ JsonRpcError(String str, Error error, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? "2.0" : str, error, j10);
                }

                public static /* synthetic */ JsonRpcError copy$default(JsonRpcError jsonRpcError, String str, Error error, long j10, int i10, Object obj) {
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
                public final Error getError() {
                    return this.error;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final long getId() {
                    return this.id;
                }

                @NotNull
                public final JsonRpcError copy(@Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "error") @NotNull Error error, @Json(name = "id") long id2) {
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
                public final Error getError() {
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
                public JsonRpcError(@Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "error") @NotNull Error error, @Json(name = "id") long j10) {
                    super(null);
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.jsonrpc = jsonrpc;
                    this.error = error;
                    this.id = j10;
                }
            }

            public Result() {
                super(null);
            }
        }

        public /* synthetic */ ApproveSession(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public ApproveSession() {
            super(null);
        }

        @JsonClass(generateAdapter = true)
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001(B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011¨\u0006)"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Request;", "Lcom/reown/foundation/network/model/RelayDTO$ApproveSession;", "", "id", "", "jsonrpc", "method", "Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Request$Params;", "params", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Request$Params;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Request$Params;", "copy", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Request$Params;)Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Request;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "getMethod", "d", "Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Request$Params;", "getParams", "Params", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Request extends ApproveSession {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            public final long id;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
            public final String jsonrpc;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
            public final String method;

            /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
            public final Params params;

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JB\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00052\b\b\u0003\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u0010R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0013¨\u0006+"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Request$Params;", "", "Lq8/e;", "pairingTopic", "sessionTopic", "", "sessionProposalResponse", "sessionSettlementRequest", "", "correlationId", "<init>", "(Lq8/e;Lq8/e;Ljava/lang/String;Ljava/lang/String;J)V", "component1", "()Lq8/e;", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "()J", "copy", "(Lq8/e;Lq8/e;Ljava/lang/String;Ljava/lang/String;J)Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Request$Params;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lq8/e;", "getPairingTopic", "b", "getSessionTopic", "c", "Ljava/lang/String;", "getSessionProposalResponse", "d", "getSessionSettlementRequest", "e", "J", "getCorrelationId", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Params {

                /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
                public final e pairingTopic;

                /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
                public final e sessionTopic;

                /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
                public final String sessionProposalResponse;

                /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
                public final String sessionSettlementRequest;

                /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
                public final long correlationId;

                public Params(@Json(name = "pairingTopic") @NotNull e pairingTopic, @Json(name = "sessionTopic") @NotNull e sessionTopic, @Json(name = "sessionProposalResponse") @NotNull String sessionProposalResponse, @Json(name = "sessionSettlementRequest") @NotNull String sessionSettlementRequest, @Json(name = "correlationId") long j10) {
                    Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
                    Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
                    Intrinsics.checkNotNullParameter(sessionProposalResponse, "sessionProposalResponse");
                    Intrinsics.checkNotNullParameter(sessionSettlementRequest, "sessionSettlementRequest");
                    this.pairingTopic = pairingTopic;
                    this.sessionTopic = sessionTopic;
                    this.sessionProposalResponse = sessionProposalResponse;
                    this.sessionSettlementRequest = sessionSettlementRequest;
                    this.correlationId = j10;
                }

                public static /* synthetic */ Params copy$default(Params params, e eVar, e eVar2, String str, String str2, long j10, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        eVar = params.pairingTopic;
                    }
                    if ((i10 & 2) != 0) {
                        eVar2 = params.sessionTopic;
                    }
                    if ((i10 & 4) != 0) {
                        str = params.sessionProposalResponse;
                    }
                    if ((i10 & 8) != 0) {
                        str2 = params.sessionSettlementRequest;
                    }
                    if ((i10 & 16) != 0) {
                        j10 = params.correlationId;
                    }
                    long j11 = j10;
                    return params.copy(eVar, eVar2, str, str2, j11);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final e getPairingTopic() {
                    return this.pairingTopic;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final e getSessionTopic() {
                    return this.sessionTopic;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getSessionProposalResponse() {
                    return this.sessionProposalResponse;
                }

                @NotNull
                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getSessionSettlementRequest() {
                    return this.sessionSettlementRequest;
                }

                /* JADX INFO: renamed from: component5, reason: from getter */
                public final long getCorrelationId() {
                    return this.correlationId;
                }

                @NotNull
                public final Params copy(@Json(name = "pairingTopic") @NotNull e pairingTopic, @Json(name = "sessionTopic") @NotNull e sessionTopic, @Json(name = "sessionProposalResponse") @NotNull String sessionProposalResponse, @Json(name = "sessionSettlementRequest") @NotNull String sessionSettlementRequest, @Json(name = "correlationId") long correlationId) {
                    Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
                    Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
                    Intrinsics.checkNotNullParameter(sessionProposalResponse, "sessionProposalResponse");
                    Intrinsics.checkNotNullParameter(sessionSettlementRequest, "sessionSettlementRequest");
                    return new Params(pairingTopic, sessionTopic, sessionProposalResponse, sessionSettlementRequest, correlationId);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Params)) {
                        return false;
                    }
                    Params params = (Params) other;
                    return Intrinsics.areEqual(this.pairingTopic, params.pairingTopic) && Intrinsics.areEqual(this.sessionTopic, params.sessionTopic) && Intrinsics.areEqual(this.sessionProposalResponse, params.sessionProposalResponse) && Intrinsics.areEqual(this.sessionSettlementRequest, params.sessionSettlementRequest) && this.correlationId == params.correlationId;
                }

                public final long getCorrelationId() {
                    return this.correlationId;
                }

                @NotNull
                public final e getPairingTopic() {
                    return this.pairingTopic;
                }

                @NotNull
                public final String getSessionProposalResponse() {
                    return this.sessionProposalResponse;
                }

                @NotNull
                public final String getSessionSettlementRequest() {
                    return this.sessionSettlementRequest;
                }

                @NotNull
                public final e getSessionTopic() {
                    return this.sessionTopic;
                }

                public int hashCode() {
                    return (((((((this.pairingTopic.hashCode() * 31) + this.sessionTopic.hashCode()) * 31) + this.sessionProposalResponse.hashCode()) * 31) + this.sessionSettlementRequest.hashCode()) * 31) + k.a(this.correlationId);
                }

                @NotNull
                public String toString() {
                    return "Params(pairingTopic=" + this.pairingTopic + ", sessionTopic=" + this.sessionTopic + ", sessionProposalResponse=" + this.sessionProposalResponse + ", sessionSettlementRequest=" + this.sessionSettlementRequest + ", correlationId=" + this.correlationId + ")";
                }
            }

            public /* synthetic */ Request(long j10, String str, String str2, Params params, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? a.generateClientToServerId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? "wc_approveSession" : str2, params);
            }

            public static /* synthetic */ Request copy$default(Request request, long j10, String str, String str2, Params params, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = request.id;
                }
                long j11 = j10;
                if ((i10 & 2) != 0) {
                    str = request.jsonrpc;
                }
                String str3 = str;
                if ((i10 & 4) != 0) {
                    str2 = request.method;
                }
                String str4 = str2;
                if ((i10 & 8) != 0) {
                    params = request.params;
                }
                return request.copy(j11, str3, str4, params);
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

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getMethod() {
                return this.method;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Params getParams() {
                return this.params;
            }

            @NotNull
            public final Request copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull Params params) {
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                return new Request(id2, jsonrpc, method, params);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Request)) {
                    return false;
                }
                Request request = (Request) other;
                return this.id == request.id && Intrinsics.areEqual(this.jsonrpc, request.jsonrpc) && Intrinsics.areEqual(this.method, request.method) && Intrinsics.areEqual(this.params, request.params);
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

            @NotNull
            public final String getMethod() {
                return this.method;
            }

            @NotNull
            public final Params getParams() {
                return this.params;
            }

            public int hashCode() {
                return (((((k.a(this.id) * 31) + this.jsonrpc.hashCode()) * 31) + this.method.hashCode()) * 31) + this.params.hashCode();
            }

            @NotNull
            public String toString() {
                return "Request(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Request(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull Params params) {
                super(null);
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                this.id = j10;
                this.jsonrpc = jsonrpc;
                this.method = method;
                this.params = params;
            }
        }
    }

    public static abstract class BatchSubscribe extends RelayDTO {

        public static abstract class Result extends BatchSubscribe {
            public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000f¨\u0006$"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Result$Acknowledgement;", "Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Result;", "", "id", "", "jsonrpc", "", "result", "<init>", "(JLjava/lang/String;Ljava/util/List;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Ljava/util/List;", "copy", "(JLjava/lang/String;Ljava/util/List;)Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Result$Acknowledgement;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "Ljava/util/List;", "getResult", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Acknowledgement extends Result {

                /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
                public final long id;

                /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
                public final String jsonrpc;

                /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
                public final List result;

                public /* synthetic */ Acknowledgement(long j10, String str, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j10, (i10 & 2) != 0 ? "2.0" : str, list);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ Acknowledgement copy$default(Acknowledgement acknowledgement, long j10, String str, List list, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        j10 = acknowledgement.id;
                    }
                    if ((i10 & 2) != 0) {
                        str = acknowledgement.jsonrpc;
                    }
                    if ((i10 & 4) != 0) {
                        list = acknowledgement.result;
                    }
                    return acknowledgement.copy(j10, str, list);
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

                @NotNull
                public final List<String> component3() {
                    return this.result;
                }

                @NotNull
                public final Acknowledgement copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "result") @NotNull List<String> result) {
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    Intrinsics.checkNotNullParameter(result, "result");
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
                    return this.id == acknowledgement.id && Intrinsics.areEqual(this.jsonrpc, acknowledgement.jsonrpc) && Intrinsics.areEqual(this.result, acknowledgement.result);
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

                @NotNull
                public final List<String> getResult() {
                    return this.result;
                }

                public int hashCode() {
                    return (((k.a(this.id) * 31) + this.jsonrpc.hashCode()) * 31) + this.result.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Acknowledgement(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", result=" + this.result + ")";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Acknowledgement(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "result") @NotNull List<String> result) {
                    super(null);
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    Intrinsics.checkNotNullParameter(result, "result");
                    this.id = j10;
                    this.jsonrpc = jsonrpc;
                    this.result = result;
                }
            }

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000f¨\u0006$"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Result$JsonRpcError;", "Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Result;", "", "jsonrpc", "Lcom/reown/foundation/network/model/RelayDTO$Error;", "error", "", "id", "<init>", "(Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Error;J)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/reown/foundation/network/model/RelayDTO$Error;", "component3", "()J", "copy", "(Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Error;J)Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Result$JsonRpcError;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getJsonrpc", "b", "Lcom/reown/foundation/network/model/RelayDTO$Error;", "getError", "c", "J", "getId", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class JsonRpcError extends Result {

                /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
                public final String jsonrpc;

                /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
                public final Error error;

                /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
                public final long id;

                public /* synthetic */ JsonRpcError(String str, Error error, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? "2.0" : str, error, j10);
                }

                public static /* synthetic */ JsonRpcError copy$default(JsonRpcError jsonRpcError, String str, Error error, long j10, int i10, Object obj) {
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
                public final Error getError() {
                    return this.error;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final long getId() {
                    return this.id;
                }

                @NotNull
                public final JsonRpcError copy(@Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "error") @NotNull Error error, @Json(name = "id") long id2) {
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
                public final Error getError() {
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
                public JsonRpcError(@Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "error") @NotNull Error error, @Json(name = "id") long j10) {
                    super(null);
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.jsonrpc = jsonrpc;
                    this.error = error;
                    this.id = j10;
                }
            }

            public Result() {
                super(null);
            }
        }

        public /* synthetic */ BatchSubscribe(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public BatchSubscribe() {
            super(null);
        }

        @JsonClass(generateAdapter = true)
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001(B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011¨\u0006)"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Request;", "Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe;", "", "id", "", "jsonrpc", "method", "Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Request$Params;", "params", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Request$Params;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Request$Params;", "copy", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Request$Params;)Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Request;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "getMethod", "d", "Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Request$Params;", "getParams", "Params", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Request extends BatchSubscribe {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            public final long id;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
            public final String jsonrpc;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
            public final String method;

            /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
            public final Params params;

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Request$Params;", "", "", "", "topics", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Request$Params;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getTopics", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Params {

                /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
                public final List topics;

                public Params(@Json(name = "topics") @NotNull List<String> topics) {
                    Intrinsics.checkNotNullParameter(topics, "topics");
                    this.topics = topics;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ Params copy$default(Params params, List list, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        list = params.topics;
                    }
                    return params.copy(list);
                }

                @NotNull
                public final List<String> component1() {
                    return this.topics;
                }

                @NotNull
                public final Params copy(@Json(name = "topics") @NotNull List<String> topics) {
                    Intrinsics.checkNotNullParameter(topics, "topics");
                    return new Params(topics);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Params) && Intrinsics.areEqual(this.topics, ((Params) other).topics);
                }

                @NotNull
                public final List<String> getTopics() {
                    return this.topics;
                }

                public int hashCode() {
                    return this.topics.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Params(topics=" + this.topics + ")";
                }
            }

            public /* synthetic */ Request(long j10, String str, String str2, Params params, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? a.generateClientToServerId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? "irn_batchSubscribe" : str2, params);
            }

            public static /* synthetic */ Request copy$default(Request request, long j10, String str, String str2, Params params, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = request.id;
                }
                long j11 = j10;
                if ((i10 & 2) != 0) {
                    str = request.jsonrpc;
                }
                String str3 = str;
                if ((i10 & 4) != 0) {
                    str2 = request.method;
                }
                String str4 = str2;
                if ((i10 & 8) != 0) {
                    params = request.params;
                }
                return request.copy(j11, str3, str4, params);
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

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getMethod() {
                return this.method;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Params getParams() {
                return this.params;
            }

            @NotNull
            public final Request copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull Params params) {
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                return new Request(id2, jsonrpc, method, params);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Request)) {
                    return false;
                }
                Request request = (Request) other;
                return this.id == request.id && Intrinsics.areEqual(this.jsonrpc, request.jsonrpc) && Intrinsics.areEqual(this.method, request.method) && Intrinsics.areEqual(this.params, request.params);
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

            @NotNull
            public final String getMethod() {
                return this.method;
            }

            @NotNull
            public final Params getParams() {
                return this.params;
            }

            public int hashCode() {
                return (((((k.a(this.id) * 31) + this.jsonrpc.hashCode()) * 31) + this.method.hashCode()) * 31) + this.params.hashCode();
            }

            @NotNull
            public String toString() {
                return "Request(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Request(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull Params params) {
                super(null);
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                this.id = j10;
                this.jsonrpc = jsonrpc;
                this.method = method;
                this.params = params;
            }
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$Error;", "", "", d.PARAM_CODE, "", "message", "<init>", "(JLjava/lang/String;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "copy", "(JLjava/lang/String;)Lcom/reown/foundation/network/model/RelayDTO$Error;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getCode", "b", "Ljava/lang/String;", "getMessage", "c", "getErrorMessage", "errorMessage", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Error {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        public final long code;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        public final String message;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public final String errorMessage;

        public Error(@Json(name = d.PARAM_CODE) long j10, @Json(name = "message") @NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.code = j10;
            this.message = message;
            this.errorMessage = "Error code: " + j10 + "; Error message: " + message;
        }

        public static /* synthetic */ Error copy$default(Error error, long j10, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = error.code;
            }
            if ((i10 & 2) != 0) {
                str = error.message;
            }
            return error.copy(j10, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getCode() {
            return this.code;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final Error copy(@Json(name = d.PARAM_CODE) long code, @Json(name = "message") @NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new Error(code, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return this.code == error.code && Intrinsics.areEqual(this.message, error.message);
        }

        public final long getCode() {
            return this.code;
        }

        @NotNull
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return (k.a(this.code) * 31) + this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(code=" + this.code + ", message=" + this.message + ")";
        }
    }

    public static abstract class ProposeSession extends RelayDTO {

        public static abstract class Result extends ProposeSession {
            public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000f¨\u0006#"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Result$Acknowledgement;", "Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Result;", "", "id", "", "jsonrpc", "", "result", "<init>", "(JLjava/lang/String;Z)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Z", "copy", "(JLjava/lang/String;Z)Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Result$Acknowledgement;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "Z", "getResult", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Acknowledgement extends Result {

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

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000f¨\u0006$"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Result$JsonRpcError;", "Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Result;", "", "jsonrpc", "Lcom/reown/foundation/network/model/RelayDTO$Error;", "error", "", "id", "<init>", "(Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Error;J)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/reown/foundation/network/model/RelayDTO$Error;", "component3", "()J", "copy", "(Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Error;J)Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Result$JsonRpcError;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getJsonrpc", "b", "Lcom/reown/foundation/network/model/RelayDTO$Error;", "getError", "c", "J", "getId", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class JsonRpcError extends Result {

                /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
                public final String jsonrpc;

                /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
                public final Error error;

                /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
                public final long id;

                public /* synthetic */ JsonRpcError(String str, Error error, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? "2.0" : str, error, j10);
                }

                public static /* synthetic */ JsonRpcError copy$default(JsonRpcError jsonRpcError, String str, Error error, long j10, int i10, Object obj) {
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
                public final Error getError() {
                    return this.error;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final long getId() {
                    return this.id;
                }

                @NotNull
                public final JsonRpcError copy(@Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "error") @NotNull Error error, @Json(name = "id") long id2) {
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
                public final Error getError() {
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
                public JsonRpcError(@Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "error") @NotNull Error error, @Json(name = "id") long j10) {
                    super(null);
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.jsonrpc = jsonrpc;
                    this.error = error;
                    this.id = j10;
                }
            }

            public Result() {
                super(null);
            }
        }

        public /* synthetic */ ProposeSession(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public ProposeSession() {
            super(null);
        }

        @JsonClass(generateAdapter = true)
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001(B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011¨\u0006)"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Request;", "Lcom/reown/foundation/network/model/RelayDTO$ProposeSession;", "", "id", "", "jsonrpc", "method", "Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Request$Params;", "params", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Request$Params;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Request$Params;", "copy", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Request$Params;)Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Request;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "getMethod", "d", "Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Request$Params;", "getParams", "Params", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Request extends ProposeSession {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            public final long id;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
            public final String jsonrpc;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
            public final String method;

            /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
            public final Params params;

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J:\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011¨\u0006'"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Request$Params;", "", "Lq8/e;", "pairingTopic", "", "sessionProposal", "attestation", "", "correlationId", "<init>", "(Lq8/e;Ljava/lang/String;Ljava/lang/String;J)V", "component1", "()Lq8/e;", "component2", "()Ljava/lang/String;", "component3", "component4", "()J", "copy", "(Lq8/e;Ljava/lang/String;Ljava/lang/String;J)Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Request$Params;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lq8/e;", "getPairingTopic", "b", "Ljava/lang/String;", "getSessionProposal", "c", "getAttestation", "d", "J", "getCorrelationId", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Params {

                /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
                public final e pairingTopic;

                /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
                public final String sessionProposal;

                /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
                public final String attestation;

                /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
                public final long correlationId;

                public Params(@Json(name = "pairingTopic") @NotNull e pairingTopic, @Json(name = "sessionProposal") @NotNull String sessionProposal, @Json(name = "attestation") String str, @Json(name = "correlationId") long j10) {
                    Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
                    Intrinsics.checkNotNullParameter(sessionProposal, "sessionProposal");
                    this.pairingTopic = pairingTopic;
                    this.sessionProposal = sessionProposal;
                    this.attestation = str;
                    this.correlationId = j10;
                }

                public static /* synthetic */ Params copy$default(Params params, e eVar, String str, String str2, long j10, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        eVar = params.pairingTopic;
                    }
                    if ((i10 & 2) != 0) {
                        str = params.sessionProposal;
                    }
                    if ((i10 & 4) != 0) {
                        str2 = params.attestation;
                    }
                    if ((i10 & 8) != 0) {
                        j10 = params.correlationId;
                    }
                    String str3 = str2;
                    return params.copy(eVar, str, str3, j10);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final e getPairingTopic() {
                    return this.pairingTopic;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getSessionProposal() {
                    return this.sessionProposal;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getAttestation() {
                    return this.attestation;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final long getCorrelationId() {
                    return this.correlationId;
                }

                @NotNull
                public final Params copy(@Json(name = "pairingTopic") @NotNull e pairingTopic, @Json(name = "sessionProposal") @NotNull String sessionProposal, @Json(name = "attestation") String attestation, @Json(name = "correlationId") long correlationId) {
                    Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
                    Intrinsics.checkNotNullParameter(sessionProposal, "sessionProposal");
                    return new Params(pairingTopic, sessionProposal, attestation, correlationId);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Params)) {
                        return false;
                    }
                    Params params = (Params) other;
                    return Intrinsics.areEqual(this.pairingTopic, params.pairingTopic) && Intrinsics.areEqual(this.sessionProposal, params.sessionProposal) && Intrinsics.areEqual(this.attestation, params.attestation) && this.correlationId == params.correlationId;
                }

                public final String getAttestation() {
                    return this.attestation;
                }

                public final long getCorrelationId() {
                    return this.correlationId;
                }

                @NotNull
                public final e getPairingTopic() {
                    return this.pairingTopic;
                }

                @NotNull
                public final String getSessionProposal() {
                    return this.sessionProposal;
                }

                public int hashCode() {
                    int iHashCode = ((this.pairingTopic.hashCode() * 31) + this.sessionProposal.hashCode()) * 31;
                    String str = this.attestation;
                    return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + k.a(this.correlationId);
                }

                @NotNull
                public String toString() {
                    return "Params(pairingTopic=" + this.pairingTopic + ", sessionProposal=" + this.sessionProposal + ", attestation=" + this.attestation + ", correlationId=" + this.correlationId + ")";
                }
            }

            public /* synthetic */ Request(long j10, String str, String str2, Params params, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? a.generateClientToServerId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? "wc_proposeSession" : str2, params);
            }

            public static /* synthetic */ Request copy$default(Request request, long j10, String str, String str2, Params params, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = request.id;
                }
                long j11 = j10;
                if ((i10 & 2) != 0) {
                    str = request.jsonrpc;
                }
                String str3 = str;
                if ((i10 & 4) != 0) {
                    str2 = request.method;
                }
                String str4 = str2;
                if ((i10 & 8) != 0) {
                    params = request.params;
                }
                return request.copy(j11, str3, str4, params);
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

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getMethod() {
                return this.method;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Params getParams() {
                return this.params;
            }

            @NotNull
            public final Request copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull Params params) {
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                return new Request(id2, jsonrpc, method, params);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Request)) {
                    return false;
                }
                Request request = (Request) other;
                return this.id == request.id && Intrinsics.areEqual(this.jsonrpc, request.jsonrpc) && Intrinsics.areEqual(this.method, request.method) && Intrinsics.areEqual(this.params, request.params);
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

            @NotNull
            public final String getMethod() {
                return this.method;
            }

            @NotNull
            public final Params getParams() {
                return this.params;
            }

            public int hashCode() {
                return (((((k.a(this.id) * 31) + this.jsonrpc.hashCode()) * 31) + this.method.hashCode()) * 31) + this.params.hashCode();
            }

            @NotNull
            public String toString() {
                return "Request(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Request(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull Params params) {
                super(null);
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                this.id = j10;
                this.jsonrpc = jsonrpc;
                this.method = method;
                this.params = params;
            }
        }
    }

    public static abstract class Publish extends RelayDTO {

        public static abstract class Result extends Publish {
            public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000f¨\u0006#"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$Publish$Result$Acknowledgement;", "Lcom/reown/foundation/network/model/RelayDTO$Publish$Result;", "", "id", "", "jsonrpc", "", "result", "<init>", "(JLjava/lang/String;Z)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Z", "copy", "(JLjava/lang/String;Z)Lcom/reown/foundation/network/model/RelayDTO$Publish$Result$Acknowledgement;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "Z", "getResult", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Acknowledgement extends Result {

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

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000f¨\u0006$"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$Publish$Result$JsonRpcError;", "Lcom/reown/foundation/network/model/RelayDTO$Publish$Result;", "", "jsonrpc", "Lcom/reown/foundation/network/model/RelayDTO$Error;", "error", "", "id", "<init>", "(Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Error;J)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/reown/foundation/network/model/RelayDTO$Error;", "component3", "()J", "copy", "(Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Error;J)Lcom/reown/foundation/network/model/RelayDTO$Publish$Result$JsonRpcError;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getJsonrpc", "b", "Lcom/reown/foundation/network/model/RelayDTO$Error;", "getError", "c", "J", "getId", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class JsonRpcError extends Result {

                /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
                public final String jsonrpc;

                /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
                public final Error error;

                /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
                public final long id;

                public /* synthetic */ JsonRpcError(String str, Error error, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? "2.0" : str, error, j10);
                }

                public static /* synthetic */ JsonRpcError copy$default(JsonRpcError jsonRpcError, String str, Error error, long j10, int i10, Object obj) {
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
                public final Error getError() {
                    return this.error;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final long getId() {
                    return this.id;
                }

                @NotNull
                public final JsonRpcError copy(@Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "error") @NotNull Error error, @Json(name = "id") long id2) {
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
                public final Error getError() {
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
                public JsonRpcError(@Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "error") @NotNull Error error, @Json(name = "id") long j10) {
                    super(null);
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.jsonrpc = jsonrpc;
                    this.error = error;
                    this.id = j10;
                }
            }

            public Result() {
                super(null);
            }
        }

        public /* synthetic */ Publish(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Publish() {
            super(null);
        }

        @JsonClass(generateAdapter = true)
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001(B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011¨\u0006)"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$Publish$Request;", "Lcom/reown/foundation/network/model/RelayDTO$Publish;", "", "id", "", "jsonrpc", "method", "Lcom/reown/foundation/network/model/RelayDTO$Publish$Request$Params;", "params", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Publish$Request$Params;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/reown/foundation/network/model/RelayDTO$Publish$Request$Params;", "copy", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Publish$Request$Params;)Lcom/reown/foundation/network/model/RelayDTO$Publish$Request;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "getMethod", "d", "Lcom/reown/foundation/network/model/RelayDTO$Publish$Request$Params;", "getParams", "Params", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Request extends Publish {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            public final long id;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
            public final String jsonrpc;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
            public final String method;

            /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
            public final Params params;

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b:\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0001\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0001\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e\u0012\u0010\b\u0001\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b#\u0010\u0018J\u0018\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b$\u0010\"J\u0018\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b%\u0010\"J\u0092\u0001\u0010&\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\u0010\b\u0003\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0010\b\u0003\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e2\u0010\b\u0003\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b(\u0010\u0018J\u0010\u0010)\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b)\u0010\u001cJ\u001a\u0010+\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u001cR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\u001eR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010 R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010\"R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bB\u00101\u001a\u0004\bC\u0010\u0018R\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bD\u0010@\u001a\u0004\bE\u0010\"R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bF\u0010@\u001a\u0004\bG\u0010\"¨\u0006H"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$Publish$Request$Params;", "", "Lq8/e;", PushMessagingService.KEY_TOPIC, "", "message", "Lq8/f;", SilentAuthInfo.KEY_TTL, "", "tag", "", "prompt", "", "correlationId", "", "rpcMethods", "chainId", "txHashes", "contractAddresses", "<init>", "(Lq8/e;Ljava/lang/String;Lq8/f;ILjava/lang/Boolean;Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "component1", "()Lq8/e;", "component2", "()Ljava/lang/String;", "component3", "()Lq8/f;", "component4", "()I", "component5", "()Ljava/lang/Boolean;", "component6", "()Ljava/lang/Long;", "component7", "()Ljava/util/List;", "component8", "component9", "component10", "copy", "(Lq8/e;Ljava/lang/String;Lq8/f;ILjava/lang/Boolean;Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/reown/foundation/network/model/RelayDTO$Publish$Request$Params;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lq8/e;", "getTopic", "b", "Ljava/lang/String;", "getMessage", "c", "Lq8/f;", "getTtl", "d", "I", "getTag", "e", "Ljava/lang/Boolean;", "getPrompt", "f", "Ljava/lang/Long;", "getCorrelationId", "g", "Ljava/util/List;", "getRpcMethods", "h", "getChainId", "i", "getTxHashes", "j", "getContractAddresses", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Params {

                /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
                public final e topic;

                /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
                public final String message;

                /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
                public final q8.f ttl;

                /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
                public final int tag;

                /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
                public final Boolean prompt;

                /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
                public final Long correlationId;

                /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
                public final List rpcMethods;

                /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
                public final String chainId;

                /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
                public final List txHashes;

                /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
                public final List contractAddresses;

                public Params(@Json(name = PushMessagingService.KEY_TOPIC) @NotNull e topic, @Json(name = "message") @NotNull String message, @Json(name = SilentAuthInfo.KEY_TTL) @NotNull q8.f ttl, @Json(name = "tag") int i10, @Json(name = "prompt") Boolean bool, @Json(name = "correlationId") Long l10, @Json(name = "rpcMethods") List<String> list, @Json(name = "chainId") String str, @Json(name = "txHashes") List<String> list2, @Json(name = "contractAddresses") List<String> list3) {
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(ttl, "ttl");
                    this.topic = topic;
                    this.message = message;
                    this.ttl = ttl;
                    this.tag = i10;
                    this.prompt = bool;
                    this.correlationId = l10;
                    this.rpcMethods = list;
                    this.chainId = str;
                    this.txHashes = list2;
                    this.contractAddresses = list3;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ Params copy$default(Params params, e eVar, String str, q8.f fVar, int i10, Boolean bool, Long l10, List list, String str2, List list2, List list3, int i11, Object obj) {
                    if ((i11 & 1) != 0) {
                        eVar = params.topic;
                    }
                    if ((i11 & 2) != 0) {
                        str = params.message;
                    }
                    if ((i11 & 4) != 0) {
                        fVar = params.ttl;
                    }
                    if ((i11 & 8) != 0) {
                        i10 = params.tag;
                    }
                    if ((i11 & 16) != 0) {
                        bool = params.prompt;
                    }
                    if ((i11 & 32) != 0) {
                        l10 = params.correlationId;
                    }
                    if ((i11 & 64) != 0) {
                        list = params.rpcMethods;
                    }
                    if ((i11 & 128) != 0) {
                        str2 = params.chainId;
                    }
                    if ((i11 & 256) != 0) {
                        list2 = params.txHashes;
                    }
                    if ((i11 & 512) != 0) {
                        list3 = params.contractAddresses;
                    }
                    List list4 = list2;
                    List list5 = list3;
                    List list6 = list;
                    String str3 = str2;
                    Boolean bool2 = bool;
                    Long l11 = l10;
                    return params.copy(eVar, str, fVar, i10, bool2, l11, list6, str3, list4, list5);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final e getTopic() {
                    return this.topic;
                }

                public final List<String> component10() {
                    return this.contractAddresses;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final q8.f getTtl() {
                    return this.ttl;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final int getTag() {
                    return this.tag;
                }

                /* JADX INFO: renamed from: component5, reason: from getter */
                public final Boolean getPrompt() {
                    return this.prompt;
                }

                /* JADX INFO: renamed from: component6, reason: from getter */
                public final Long getCorrelationId() {
                    return this.correlationId;
                }

                public final List<String> component7() {
                    return this.rpcMethods;
                }

                /* JADX INFO: renamed from: component8, reason: from getter */
                public final String getChainId() {
                    return this.chainId;
                }

                public final List<String> component9() {
                    return this.txHashes;
                }

                @NotNull
                public final Params copy(@Json(name = PushMessagingService.KEY_TOPIC) @NotNull e topic, @Json(name = "message") @NotNull String message, @Json(name = SilentAuthInfo.KEY_TTL) @NotNull q8.f ttl, @Json(name = "tag") int tag, @Json(name = "prompt") Boolean prompt, @Json(name = "correlationId") Long correlationId, @Json(name = "rpcMethods") List<String> rpcMethods, @Json(name = "chainId") String chainId, @Json(name = "txHashes") List<String> txHashes, @Json(name = "contractAddresses") List<String> contractAddresses) {
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(ttl, "ttl");
                    return new Params(topic, message, ttl, tag, prompt, correlationId, rpcMethods, chainId, txHashes, contractAddresses);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Params)) {
                        return false;
                    }
                    Params params = (Params) other;
                    return Intrinsics.areEqual(this.topic, params.topic) && Intrinsics.areEqual(this.message, params.message) && Intrinsics.areEqual(this.ttl, params.ttl) && this.tag == params.tag && Intrinsics.areEqual(this.prompt, params.prompt) && Intrinsics.areEqual(this.correlationId, params.correlationId) && Intrinsics.areEqual(this.rpcMethods, params.rpcMethods) && Intrinsics.areEqual(this.chainId, params.chainId) && Intrinsics.areEqual(this.txHashes, params.txHashes) && Intrinsics.areEqual(this.contractAddresses, params.contractAddresses);
                }

                public final String getChainId() {
                    return this.chainId;
                }

                public final List<String> getContractAddresses() {
                    return this.contractAddresses;
                }

                public final Long getCorrelationId() {
                    return this.correlationId;
                }

                @NotNull
                public final String getMessage() {
                    return this.message;
                }

                public final Boolean getPrompt() {
                    return this.prompt;
                }

                public final List<String> getRpcMethods() {
                    return this.rpcMethods;
                }

                public final int getTag() {
                    return this.tag;
                }

                @NotNull
                public final e getTopic() {
                    return this.topic;
                }

                @NotNull
                public final q8.f getTtl() {
                    return this.ttl;
                }

                public final List<String> getTxHashes() {
                    return this.txHashes;
                }

                public int hashCode() {
                    int iHashCode = ((((((this.topic.hashCode() * 31) + this.message.hashCode()) * 31) + this.ttl.hashCode()) * 31) + this.tag) * 31;
                    Boolean bool = this.prompt;
                    int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
                    Long l10 = this.correlationId;
                    int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
                    List list = this.rpcMethods;
                    int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
                    String str = this.chainId;
                    int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
                    List list2 = this.txHashes;
                    int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
                    List list3 = this.contractAddresses;
                    return iHashCode6 + (list3 != null ? list3.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "Params(topic=" + this.topic + ", message=" + this.message + ", ttl=" + this.ttl + ", tag=" + this.tag + ", prompt=" + this.prompt + ", correlationId=" + this.correlationId + ", rpcMethods=" + this.rpcMethods + ", chainId=" + this.chainId + ", txHashes=" + this.txHashes + ", contractAddresses=" + this.contractAddresses + ")";
                }
            }

            public /* synthetic */ Request(long j10, String str, String str2, Params params, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? a.generateClientToServerId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? "irn_publish" : str2, params);
            }

            public static /* synthetic */ Request copy$default(Request request, long j10, String str, String str2, Params params, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = request.id;
                }
                long j11 = j10;
                if ((i10 & 2) != 0) {
                    str = request.jsonrpc;
                }
                String str3 = str;
                if ((i10 & 4) != 0) {
                    str2 = request.method;
                }
                String str4 = str2;
                if ((i10 & 8) != 0) {
                    params = request.params;
                }
                return request.copy(j11, str3, str4, params);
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

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getMethod() {
                return this.method;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Params getParams() {
                return this.params;
            }

            @NotNull
            public final Request copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull Params params) {
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                return new Request(id2, jsonrpc, method, params);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Request)) {
                    return false;
                }
                Request request = (Request) other;
                return this.id == request.id && Intrinsics.areEqual(this.jsonrpc, request.jsonrpc) && Intrinsics.areEqual(this.method, request.method) && Intrinsics.areEqual(this.params, request.params);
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

            @NotNull
            public final String getMethod() {
                return this.method;
            }

            @NotNull
            public final Params getParams() {
                return this.params;
            }

            public int hashCode() {
                return (((((k.a(this.id) * 31) + this.jsonrpc.hashCode()) * 31) + this.method.hashCode()) * 31) + this.params.hashCode();
            }

            @NotNull
            public String toString() {
                return "Request(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Request(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull Params params) {
                super(null);
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                this.id = j10;
                this.jsonrpc = jsonrpc;
                this.method = method;
                this.params = params;
            }
        }
    }

    public static abstract class Subscribe extends RelayDTO {

        public static abstract class Result extends Subscribe {
            public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000f¨\u0006$"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Result$Acknowledgement;", "Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Result;", "", "id", "", "jsonrpc", "Lq8/d;", "result", "<init>", "(JLjava/lang/String;Lq8/d;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Lq8/d;", "copy", "(JLjava/lang/String;Lq8/d;)Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Result$Acknowledgement;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "Lq8/d;", "getResult", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Acknowledgement extends Result {

                /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
                public final long id;

                /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
                public final String jsonrpc;

                /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
                public final q8.d result;

                public /* synthetic */ Acknowledgement(long j10, String str, q8.d dVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j10, (i10 & 2) != 0 ? "2.0" : str, dVar);
                }

                public static /* synthetic */ Acknowledgement copy$default(Acknowledgement acknowledgement, long j10, String str, q8.d dVar, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        j10 = acknowledgement.id;
                    }
                    if ((i10 & 2) != 0) {
                        str = acknowledgement.jsonrpc;
                    }
                    if ((i10 & 4) != 0) {
                        dVar = acknowledgement.result;
                    }
                    return acknowledgement.copy(j10, str, dVar);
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

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final q8.d getResult() {
                    return this.result;
                }

                @NotNull
                public final Acknowledgement copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "result") @NotNull q8.d result) {
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    Intrinsics.checkNotNullParameter(result, "result");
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
                    return this.id == acknowledgement.id && Intrinsics.areEqual(this.jsonrpc, acknowledgement.jsonrpc) && Intrinsics.areEqual(this.result, acknowledgement.result);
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

                @NotNull
                public final q8.d getResult() {
                    return this.result;
                }

                public int hashCode() {
                    return (((k.a(this.id) * 31) + this.jsonrpc.hashCode()) * 31) + this.result.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Acknowledgement(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", result=" + this.result + ")";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Acknowledgement(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "result") @NotNull q8.d result) {
                    super(null);
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    Intrinsics.checkNotNullParameter(result, "result");
                    this.id = j10;
                    this.jsonrpc = jsonrpc;
                    this.result = result;
                }
            }

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000f¨\u0006$"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Result$JsonRpcError;", "Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Result;", "", "jsonrpc", "Lcom/reown/foundation/network/model/RelayDTO$Error;", "error", "", "id", "<init>", "(Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Error;J)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/reown/foundation/network/model/RelayDTO$Error;", "component3", "()J", "copy", "(Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Error;J)Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Result$JsonRpcError;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getJsonrpc", "b", "Lcom/reown/foundation/network/model/RelayDTO$Error;", "getError", "c", "J", "getId", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class JsonRpcError extends Result {

                /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
                public final String jsonrpc;

                /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
                public final Error error;

                /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
                public final long id;

                public /* synthetic */ JsonRpcError(String str, Error error, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? "2.0" : str, error, j10);
                }

                public static /* synthetic */ JsonRpcError copy$default(JsonRpcError jsonRpcError, String str, Error error, long j10, int i10, Object obj) {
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
                public final Error getError() {
                    return this.error;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final long getId() {
                    return this.id;
                }

                @NotNull
                public final JsonRpcError copy(@Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "error") @NotNull Error error, @Json(name = "id") long id2) {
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
                public final Error getError() {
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
                public JsonRpcError(@Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "error") @NotNull Error error, @Json(name = "id") long j10) {
                    super(null);
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.jsonrpc = jsonrpc;
                    this.error = error;
                    this.id = j10;
                }
            }

            public Result() {
                super(null);
            }
        }

        public /* synthetic */ Subscribe(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Subscribe() {
            super(null);
        }

        @JsonClass(generateAdapter = true)
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001(B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011¨\u0006)"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Request;", "Lcom/reown/foundation/network/model/RelayDTO$Subscribe;", "", "id", "", "jsonrpc", "method", "Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Request$Params;", "params", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Request$Params;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Request$Params;", "copy", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Request$Params;)Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Request;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "getMethod", "d", "Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Request$Params;", "getParams", "Params", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Request extends Subscribe {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            public final long id;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
            public final String jsonrpc;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
            public final String method;

            /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
            public final Params params;

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Request$Params;", "", "Lq8/e;", PushMessagingService.KEY_TOPIC, "<init>", "(Lq8/e;)V", "component1", "()Lq8/e;", "copy", "(Lq8/e;)Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Request$Params;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lq8/e;", "getTopic", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Params {

                /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
                public final e topic;

                public Params(@Json(name = PushMessagingService.KEY_TOPIC) @NotNull e topic) {
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    this.topic = topic;
                }

                public static /* synthetic */ Params copy$default(Params params, e eVar, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        eVar = params.topic;
                    }
                    return params.copy(eVar);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final e getTopic() {
                    return this.topic;
                }

                @NotNull
                public final Params copy(@Json(name = PushMessagingService.KEY_TOPIC) @NotNull e topic) {
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    return new Params(topic);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Params) && Intrinsics.areEqual(this.topic, ((Params) other).topic);
                }

                @NotNull
                public final e getTopic() {
                    return this.topic;
                }

                public int hashCode() {
                    return this.topic.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Params(topic=" + this.topic + ")";
                }
            }

            public /* synthetic */ Request(long j10, String str, String str2, Params params, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? a.generateClientToServerId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? "irn_subscribe" : str2, params);
            }

            public static /* synthetic */ Request copy$default(Request request, long j10, String str, String str2, Params params, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = request.id;
                }
                long j11 = j10;
                if ((i10 & 2) != 0) {
                    str = request.jsonrpc;
                }
                String str3 = str;
                if ((i10 & 4) != 0) {
                    str2 = request.method;
                }
                String str4 = str2;
                if ((i10 & 8) != 0) {
                    params = request.params;
                }
                return request.copy(j11, str3, str4, params);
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

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getMethod() {
                return this.method;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Params getParams() {
                return this.params;
            }

            @NotNull
            public final Request copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull Params params) {
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                return new Request(id2, jsonrpc, method, params);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Request)) {
                    return false;
                }
                Request request = (Request) other;
                return this.id == request.id && Intrinsics.areEqual(this.jsonrpc, request.jsonrpc) && Intrinsics.areEqual(this.method, request.method) && Intrinsics.areEqual(this.params, request.params);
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

            @NotNull
            public final String getMethod() {
                return this.method;
            }

            @NotNull
            public final Params getParams() {
                return this.params;
            }

            public int hashCode() {
                return (((((k.a(this.id) * 31) + this.jsonrpc.hashCode()) * 31) + this.method.hashCode()) * 31) + this.params.hashCode();
            }

            @NotNull
            public String toString() {
                return "Request(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Request(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull Params params) {
                super(null);
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                this.id = j10;
                this.jsonrpc = jsonrpc;
                this.method = method;
                this.params = params;
            }
        }
    }

    public static abstract class Subscription extends RelayDTO {
        public /* synthetic */ Subscription(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Subscription() {
            super(null);
        }

        @JsonClass(generateAdapter = true)
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001(B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011¨\u0006)"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$Subscription$Request;", "Lcom/reown/foundation/network/model/RelayDTO$Subscription;", "", "id", "", "jsonrpc", "method", "Lcom/reown/foundation/network/model/RelayDTO$Subscription$Request$Params;", "params", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Subscription$Request$Params;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/reown/foundation/network/model/RelayDTO$Subscription$Request$Params;", "copy", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Subscription$Request$Params;)Lcom/reown/foundation/network/model/RelayDTO$Subscription$Request;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "getMethod", "d", "Lcom/reown/foundation/network/model/RelayDTO$Subscription$Request$Params;", "getParams", "Params", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Request extends Subscription {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            public final long id;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
            public final String jsonrpc;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
            public final String method;

            /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
            public final Params params;

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001eB\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$Subscription$Request$Params;", "", "Lq8/d;", "subscriptionId", "Lcom/reown/foundation/network/model/RelayDTO$Subscription$Request$Params$SubscriptionData;", "subscriptionData", "<init>", "(Lq8/d;Lcom/reown/foundation/network/model/RelayDTO$Subscription$Request$Params$SubscriptionData;)V", "component1", "()Lq8/d;", "component2", "()Lcom/reown/foundation/network/model/RelayDTO$Subscription$Request$Params$SubscriptionData;", "copy", "(Lq8/d;Lcom/reown/foundation/network/model/RelayDTO$Subscription$Request$Params$SubscriptionData;)Lcom/reown/foundation/network/model/RelayDTO$Subscription$Request$Params;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lq8/d;", "getSubscriptionId", "b", "Lcom/reown/foundation/network/model/RelayDTO$Subscription$Request$Params$SubscriptionData;", "getSubscriptionData", "SubscriptionData", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Params {

                /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
                public final q8.d subscriptionId;

                /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
                public final SubscriptionData subscriptionData;

                @JsonClass(generateAdapter = true)
                @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JD\u0010\u0016\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u0019\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0015J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010\u0010R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0015¨\u0006,"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$Subscription$Request$Params$SubscriptionData;", "", "Lq8/e;", PushMessagingService.KEY_TOPIC, "", "message", "", "publishedAt", "attestation", "", "tag", "<init>", "(Lq8/e;Ljava/lang/String;JLjava/lang/String;I)V", "component1", "()Lq8/e;", "component2", "()Ljava/lang/String;", "component3", "()J", "component4", "component5", "()I", "copy", "(Lq8/e;Ljava/lang/String;JLjava/lang/String;I)Lcom/reown/foundation/network/model/RelayDTO$Subscription$Request$Params$SubscriptionData;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lq8/e;", "getTopic", "b", "Ljava/lang/String;", "getMessage", "c", "J", "getPublishedAt", "d", "getAttestation", "e", "I", "getTag", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class SubscriptionData {

                    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
                    public final e topic;

                    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
                    public final String message;

                    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
                    public final long publishedAt;

                    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
                    public final String attestation;

                    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
                    public final int tag;

                    public SubscriptionData(@Json(name = PushMessagingService.KEY_TOPIC) @NotNull e topic, @Json(name = "message") @NotNull String message, @Json(name = "publishedAt") long j10, @Json(name = "attestation") String str, @Json(name = "tag") int i10) {
                        Intrinsics.checkNotNullParameter(topic, "topic");
                        Intrinsics.checkNotNullParameter(message, "message");
                        this.topic = topic;
                        this.message = message;
                        this.publishedAt = j10;
                        this.attestation = str;
                        this.tag = i10;
                    }

                    public static /* synthetic */ SubscriptionData copy$default(SubscriptionData subscriptionData, e eVar, String str, long j10, String str2, int i10, int i11, Object obj) {
                        if ((i11 & 1) != 0) {
                            eVar = subscriptionData.topic;
                        }
                        if ((i11 & 2) != 0) {
                            str = subscriptionData.message;
                        }
                        if ((i11 & 4) != 0) {
                            j10 = subscriptionData.publishedAt;
                        }
                        if ((i11 & 8) != 0) {
                            str2 = subscriptionData.attestation;
                        }
                        if ((i11 & 16) != 0) {
                            i10 = subscriptionData.tag;
                        }
                        long j11 = j10;
                        return subscriptionData.copy(eVar, str, j11, str2, i10);
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final e getTopic() {
                        return this.topic;
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final String getMessage() {
                        return this.message;
                    }

                    /* JADX INFO: renamed from: component3, reason: from getter */
                    public final long getPublishedAt() {
                        return this.publishedAt;
                    }

                    /* JADX INFO: renamed from: component4, reason: from getter */
                    public final String getAttestation() {
                        return this.attestation;
                    }

                    /* JADX INFO: renamed from: component5, reason: from getter */
                    public final int getTag() {
                        return this.tag;
                    }

                    @NotNull
                    public final SubscriptionData copy(@Json(name = PushMessagingService.KEY_TOPIC) @NotNull e topic, @Json(name = "message") @NotNull String message, @Json(name = "publishedAt") long publishedAt, @Json(name = "attestation") String attestation, @Json(name = "tag") int tag) {
                        Intrinsics.checkNotNullParameter(topic, "topic");
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new SubscriptionData(topic, message, publishedAt, attestation, tag);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof SubscriptionData)) {
                            return false;
                        }
                        SubscriptionData subscriptionData = (SubscriptionData) other;
                        return Intrinsics.areEqual(this.topic, subscriptionData.topic) && Intrinsics.areEqual(this.message, subscriptionData.message) && this.publishedAt == subscriptionData.publishedAt && Intrinsics.areEqual(this.attestation, subscriptionData.attestation) && this.tag == subscriptionData.tag;
                    }

                    public final String getAttestation() {
                        return this.attestation;
                    }

                    @NotNull
                    public final String getMessage() {
                        return this.message;
                    }

                    public final long getPublishedAt() {
                        return this.publishedAt;
                    }

                    public final int getTag() {
                        return this.tag;
                    }

                    @NotNull
                    public final e getTopic() {
                        return this.topic;
                    }

                    public int hashCode() {
                        int iHashCode = ((((this.topic.hashCode() * 31) + this.message.hashCode()) * 31) + k.a(this.publishedAt)) * 31;
                        String str = this.attestation;
                        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.tag;
                    }

                    @NotNull
                    public String toString() {
                        return "SubscriptionData(topic=" + this.topic + ", message=" + this.message + ", publishedAt=" + this.publishedAt + ", attestation=" + this.attestation + ", tag=" + this.tag + ")";
                    }
                }

                public Params(@Json(name = "id") @NotNull q8.d subscriptionId, @Json(name = "data") @NotNull SubscriptionData subscriptionData) {
                    Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
                    Intrinsics.checkNotNullParameter(subscriptionData, "subscriptionData");
                    this.subscriptionId = subscriptionId;
                    this.subscriptionData = subscriptionData;
                }

                public static /* synthetic */ Params copy$default(Params params, q8.d dVar, SubscriptionData subscriptionData, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        dVar = params.subscriptionId;
                    }
                    if ((i10 & 2) != 0) {
                        subscriptionData = params.subscriptionData;
                    }
                    return params.copy(dVar, subscriptionData);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final q8.d getSubscriptionId() {
                    return this.subscriptionId;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final SubscriptionData getSubscriptionData() {
                    return this.subscriptionData;
                }

                @NotNull
                public final Params copy(@Json(name = "id") @NotNull q8.d subscriptionId, @Json(name = "data") @NotNull SubscriptionData subscriptionData) {
                    Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
                    Intrinsics.checkNotNullParameter(subscriptionData, "subscriptionData");
                    return new Params(subscriptionId, subscriptionData);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Params)) {
                        return false;
                    }
                    Params params = (Params) other;
                    return Intrinsics.areEqual(this.subscriptionId, params.subscriptionId) && Intrinsics.areEqual(this.subscriptionData, params.subscriptionData);
                }

                @NotNull
                public final SubscriptionData getSubscriptionData() {
                    return this.subscriptionData;
                }

                @NotNull
                public final q8.d getSubscriptionId() {
                    return this.subscriptionId;
                }

                public int hashCode() {
                    return (this.subscriptionId.hashCode() * 31) + this.subscriptionData.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Params(subscriptionId=" + this.subscriptionId + ", subscriptionData=" + this.subscriptionData + ")";
                }
            }

            public /* synthetic */ Request(long j10, String str, String str2, Params params, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? a.generateClientToServerId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? "irn_subscription" : str2, params);
            }

            public static /* synthetic */ Request copy$default(Request request, long j10, String str, String str2, Params params, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = request.id;
                }
                long j11 = j10;
                if ((i10 & 2) != 0) {
                    str = request.jsonrpc;
                }
                String str3 = str;
                if ((i10 & 4) != 0) {
                    str2 = request.method;
                }
                String str4 = str2;
                if ((i10 & 8) != 0) {
                    params = request.params;
                }
                return request.copy(j11, str3, str4, params);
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

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getMethod() {
                return this.method;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Params getParams() {
                return this.params;
            }

            @NotNull
            public final Request copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull Params params) {
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                return new Request(id2, jsonrpc, method, params);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Request)) {
                    return false;
                }
                Request request = (Request) other;
                return this.id == request.id && Intrinsics.areEqual(this.jsonrpc, request.jsonrpc) && Intrinsics.areEqual(this.method, request.method) && Intrinsics.areEqual(this.params, request.params);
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

            @NotNull
            public final String getMethod() {
                return this.method;
            }

            @NotNull
            public final Params getParams() {
                return this.params;
            }

            public int hashCode() {
                return (((((k.a(this.id) * 31) + this.jsonrpc.hashCode()) * 31) + this.method.hashCode()) * 31) + this.params.hashCode();
            }

            @NotNull
            public String toString() {
                return "Request(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Request(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull Params params) {
                super(null);
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                this.id = j10;
                this.jsonrpc = jsonrpc;
                this.method = method;
                this.params = params;
            }
        }
    }

    public static abstract class Unsubscribe extends RelayDTO {

        public static abstract class Result extends Unsubscribe {
            public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000f¨\u0006#"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Result$Acknowledgement;", "Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Result;", "", "id", "", "jsonrpc", "", "result", "<init>", "(JLjava/lang/String;Z)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Z", "copy", "(JLjava/lang/String;Z)Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Result$Acknowledgement;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "Z", "getResult", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Acknowledgement extends Result {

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

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000f¨\u0006$"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Result$JsonRpcError;", "Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Result;", "", "jsonrpc", "Lcom/reown/foundation/network/model/RelayDTO$Error;", "error", "", "id", "<init>", "(Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Error;J)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/reown/foundation/network/model/RelayDTO$Error;", "component3", "()J", "copy", "(Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Error;J)Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Result$JsonRpcError;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getJsonrpc", "b", "Lcom/reown/foundation/network/model/RelayDTO$Error;", "getError", "c", "J", "getId", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class JsonRpcError extends Result {

                /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
                public final String jsonrpc;

                /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
                public final Error error;

                /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
                public final long id;

                public /* synthetic */ JsonRpcError(String str, Error error, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i10 & 1) != 0 ? "2.0" : str, error, j10);
                }

                public static /* synthetic */ JsonRpcError copy$default(JsonRpcError jsonRpcError, String str, Error error, long j10, int i10, Object obj) {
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
                public final Error getError() {
                    return this.error;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final long getId() {
                    return this.id;
                }

                @NotNull
                public final JsonRpcError copy(@Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "error") @NotNull Error error, @Json(name = "id") long id2) {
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
                public final Error getError() {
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
                public JsonRpcError(@Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "error") @NotNull Error error, @Json(name = "id") long j10) {
                    super(null);
                    Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.jsonrpc = jsonrpc;
                    this.error = error;
                    this.id = j10;
                }
            }

            public Result() {
                super(null);
            }
        }

        public /* synthetic */ Unsubscribe(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Unsubscribe() {
            super(null);
        }

        @JsonClass(generateAdapter = true)
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001(B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011¨\u0006)"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Request;", "Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe;", "", "id", "", "jsonrpc", "method", "Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Request$Params;", "params", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Request$Params;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Request$Params;", "copy", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Request$Params;)Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Request;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "getMethod", "d", "Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Request$Params;", "getParams", "Params", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Request extends Unsubscribe {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            public final long id;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
            public final String jsonrpc;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
            public final String method;

            /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
            public final Params params;

            @JsonClass(generateAdapter = true)
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Request$Params;", "", "Lq8/e;", PushMessagingService.KEY_TOPIC, "Lq8/d;", "subscriptionId", "<init>", "(Lq8/e;Lq8/d;)V", "component1", "()Lq8/e;", "component2", "()Lq8/d;", "copy", "(Lq8/e;Lq8/d;)Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Request$Params;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lq8/e;", "getTopic", "b", "Lq8/d;", "getSubscriptionId", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Params {

                /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
                public final e topic;

                /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
                public final q8.d subscriptionId;

                public Params(@Json(name = PushMessagingService.KEY_TOPIC) @NotNull e topic, @Json(name = "id") @NotNull q8.d subscriptionId) {
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
                    this.topic = topic;
                    this.subscriptionId = subscriptionId;
                }

                public static /* synthetic */ Params copy$default(Params params, e eVar, q8.d dVar, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        eVar = params.topic;
                    }
                    if ((i10 & 2) != 0) {
                        dVar = params.subscriptionId;
                    }
                    return params.copy(eVar, dVar);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final e getTopic() {
                    return this.topic;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final q8.d getSubscriptionId() {
                    return this.subscriptionId;
                }

                @NotNull
                public final Params copy(@Json(name = PushMessagingService.KEY_TOPIC) @NotNull e topic, @Json(name = "id") @NotNull q8.d subscriptionId) {
                    Intrinsics.checkNotNullParameter(topic, "topic");
                    Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
                    return new Params(topic, subscriptionId);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Params)) {
                        return false;
                    }
                    Params params = (Params) other;
                    return Intrinsics.areEqual(this.topic, params.topic) && Intrinsics.areEqual(this.subscriptionId, params.subscriptionId);
                }

                @NotNull
                public final q8.d getSubscriptionId() {
                    return this.subscriptionId;
                }

                @NotNull
                public final e getTopic() {
                    return this.topic;
                }

                public int hashCode() {
                    return (this.topic.hashCode() * 31) + this.subscriptionId.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Params(topic=" + this.topic + ", subscriptionId=" + this.subscriptionId + ")";
                }
            }

            public /* synthetic */ Request(long j10, String str, String str2, Params params, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? a.generateClientToServerId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? "irn_unsubscribe" : str2, params);
            }

            public static /* synthetic */ Request copy$default(Request request, long j10, String str, String str2, Params params, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = request.id;
                }
                long j11 = j10;
                if ((i10 & 2) != 0) {
                    str = request.jsonrpc;
                }
                String str3 = str;
                if ((i10 & 4) != 0) {
                    str2 = request.method;
                }
                String str4 = str2;
                if ((i10 & 8) != 0) {
                    params = request.params;
                }
                return request.copy(j11, str3, str4, params);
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

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getMethod() {
                return this.method;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Params getParams() {
                return this.params;
            }

            @NotNull
            public final Request copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull Params params) {
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                return new Request(id2, jsonrpc, method, params);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Request)) {
                    return false;
                }
                Request request = (Request) other;
                return this.id == request.id && Intrinsics.areEqual(this.jsonrpc, request.jsonrpc) && Intrinsics.areEqual(this.method, request.method) && Intrinsics.areEqual(this.params, request.params);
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

            @NotNull
            public final String getMethod() {
                return this.method;
            }

            @NotNull
            public final Params getParams() {
                return this.params;
            }

            public int hashCode() {
                return (((((k.a(this.id) * 31) + this.jsonrpc.hashCode()) * 31) + this.method.hashCode()) * 31) + this.params.hashCode();
            }

            @NotNull
            public String toString() {
                return "Request(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Request(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull Params params) {
                super(null);
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                this.id = j10;
                this.jsonrpc = jsonrpc;
                this.method = method;
                this.params = params;
            }
        }
    }

    public /* synthetic */ RelayDTO(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract long getId();

    @NotNull
    public abstract String getJsonrpc();

    public RelayDTO() {
    }
}
