package com.reown.android.pairing.model;

import a2.k;
import com.reown.android.internal.common.model.type.JsonRpcClientSync;
import com.reown.android.pairing.model.PairingParams;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v9.a;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/reown/android/pairing/model/PairingRpc;", "Lcom/reown/android/internal/common/model/type/JsonRpcClientSync;", "Lcom/reown/android/pairing/model/PairingParams;", "<init>", "()V", "PairingDelete", "PairingPing", "Lcom/reown/android/pairing/model/PairingRpc$PairingDelete;", "Lcom/reown/android/pairing/model/PairingRpc$PairingPing;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PairingRpc implements JsonRpcClientSync<PairingParams> {

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/reown/android/pairing/model/PairingRpc$PairingDelete;", "Lcom/reown/android/pairing/model/PairingRpc;", "id", "", "jsonrpc", "", "method", "params", "Lcom/reown/android/pairing/model/PairingParams$DeleteParams;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/android/pairing/model/PairingParams$DeleteParams;)V", "getId", "()J", "getJsonrpc", "()Ljava/lang/String;", "getMethod", "getParams", "()Lcom/reown/android/pairing/model/PairingParams$DeleteParams;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PairingDelete extends PairingRpc {
        private final long id;

        @NotNull
        private final String jsonrpc;

        @NotNull
        private final String method;

        @NotNull
        private final PairingParams.DeleteParams params;

        public /* synthetic */ PairingDelete(long j10, String str, String str2, PairingParams.DeleteParams deleteParams, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? a.generateId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? PairingJsonRpcMethod.WC_PAIRING_DELETE : str2, deleteParams);
        }

        public static /* synthetic */ PairingDelete copy$default(PairingDelete pairingDelete, long j10, String str, String str2, PairingParams.DeleteParams deleteParams, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = pairingDelete.id;
            }
            long j11 = j10;
            if ((i10 & 2) != 0) {
                str = pairingDelete.jsonrpc;
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                str2 = pairingDelete.method;
            }
            String str4 = str2;
            if ((i10 & 8) != 0) {
                deleteParams = pairingDelete.params;
            }
            return pairingDelete.copy(j11, str3, str4, deleteParams);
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
        public final PairingParams.DeleteParams getParams() {
            return this.params;
        }

        @NotNull
        public final PairingDelete copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull PairingParams.DeleteParams params) {
            Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            return new PairingDelete(id2, jsonrpc, method, params);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PairingDelete)) {
                return false;
            }
            PairingDelete pairingDelete = (PairingDelete) other;
            return this.id == pairingDelete.id && Intrinsics.areEqual(this.jsonrpc, pairingDelete.jsonrpc) && Intrinsics.areEqual(this.method, pairingDelete.method) && Intrinsics.areEqual(this.params, pairingDelete.params);
        }

        @Override // com.reown.android.internal.common.model.type.JsonRpcClientSync
        public long getId() {
            return this.id;
        }

        @Override // com.reown.android.internal.common.model.type.JsonRpcClientSync
        @NotNull
        public String getJsonrpc() {
            return this.jsonrpc;
        }

        @Override // com.reown.android.internal.common.model.type.JsonRpcClientSync
        @NotNull
        public String getMethod() {
            return this.method;
        }

        public int hashCode() {
            return (((((k.a(this.id) * 31) + this.jsonrpc.hashCode()) * 31) + this.method.hashCode()) * 31) + this.params.hashCode();
        }

        @NotNull
        public String toString() {
            return "PairingDelete(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
        }

        @Override // com.reown.android.internal.common.model.type.JsonRpcClientSync
        @NotNull
        public PairingParams.DeleteParams getParams() {
            return this.params;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PairingDelete(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull PairingParams.DeleteParams params) {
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

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/reown/android/pairing/model/PairingRpc$PairingPing;", "Lcom/reown/android/pairing/model/PairingRpc;", "id", "", "jsonrpc", "", "method", "params", "Lcom/reown/android/pairing/model/PairingParams$PingParams;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/android/pairing/model/PairingParams$PingParams;)V", "getId", "()J", "getJsonrpc", "()Ljava/lang/String;", "getMethod", "getParams", "()Lcom/reown/android/pairing/model/PairingParams$PingParams;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PairingPing extends PairingRpc {
        private final long id;

        @NotNull
        private final String jsonrpc;

        @NotNull
        private final String method;

        @NotNull
        private final PairingParams.PingParams params;

        public /* synthetic */ PairingPing(long j10, String str, String str2, PairingParams.PingParams pingParams, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? a.generateId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? PairingJsonRpcMethod.WC_PAIRING_PING : str2, pingParams);
        }

        public static /* synthetic */ PairingPing copy$default(PairingPing pairingPing, long j10, String str, String str2, PairingParams.PingParams pingParams, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = pairingPing.id;
            }
            long j11 = j10;
            if ((i10 & 2) != 0) {
                str = pairingPing.jsonrpc;
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                str2 = pairingPing.method;
            }
            String str4 = str2;
            if ((i10 & 8) != 0) {
                pingParams = pairingPing.params;
            }
            return pairingPing.copy(j11, str3, str4, pingParams);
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
        public final PairingParams.PingParams getParams() {
            return this.params;
        }

        @NotNull
        public final PairingPing copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull PairingParams.PingParams params) {
            Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            return new PairingPing(id2, jsonrpc, method, params);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PairingPing)) {
                return false;
            }
            PairingPing pairingPing = (PairingPing) other;
            return this.id == pairingPing.id && Intrinsics.areEqual(this.jsonrpc, pairingPing.jsonrpc) && Intrinsics.areEqual(this.method, pairingPing.method) && Intrinsics.areEqual(this.params, pairingPing.params);
        }

        @Override // com.reown.android.internal.common.model.type.JsonRpcClientSync
        public long getId() {
            return this.id;
        }

        @Override // com.reown.android.internal.common.model.type.JsonRpcClientSync
        @NotNull
        public String getJsonrpc() {
            return this.jsonrpc;
        }

        @Override // com.reown.android.internal.common.model.type.JsonRpcClientSync
        @NotNull
        public String getMethod() {
            return this.method;
        }

        public int hashCode() {
            return (((((k.a(this.id) * 31) + this.jsonrpc.hashCode()) * 31) + this.method.hashCode()) * 31) + this.params.hashCode();
        }

        @NotNull
        public String toString() {
            return "PairingPing(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
        }

        @Override // com.reown.android.internal.common.model.type.JsonRpcClientSync
        @NotNull
        public PairingParams.PingParams getParams() {
            return this.params;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PairingPing(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull PairingParams.PingParams params) {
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

    public /* synthetic */ PairingRpc(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PairingRpc() {
    }
}
