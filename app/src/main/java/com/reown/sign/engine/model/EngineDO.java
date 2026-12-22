package com.reown.sign.engine.model;

import com.reown.android.internal.common.model.AppMetaData;
import com.reown.android.internal.common.model.Expiry;
import com.reown.android.internal.common.model.RelayProtocolOptions;
import com.reown.android.internal.common.model.Validation;
import com.reown.android.internal.common.model.type.EngineEvent;
import com.reown.android.internal.common.model.type.Sequence;
import com.reown.android.internal.common.signing.cacao.Cacao;
import com.squareup.moshi.JsonClass;
import java.net.URI;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class EngineDO {

    public static abstract class JsonRpcResponse extends EngineDO {

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f20900a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f20901b;

            public a(int i10, @NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.f20900a = i10;
                this.f20901b = message;
            }

            public static /* synthetic */ a copy$default(a aVar, int i10, String str, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    i10 = aVar.f20900a;
                }
                if ((i11 & 2) != 0) {
                    str = aVar.f20901b;
                }
                return aVar.copy(i10, str);
            }

            public final int component1() {
                return this.f20900a;
            }

            @NotNull
            public final String component2() {
                return this.f20901b;
            }

            @NotNull
            public final a copy(int i10, @NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new a(i10, message);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f20900a == aVar.f20900a && Intrinsics.areEqual(this.f20901b, aVar.f20901b);
            }

            public final int getCode() {
                return this.f20900a;
            }

            @NotNull
            public final String getMessage() {
                return this.f20901b;
            }

            public int hashCode() {
                return (this.f20900a * 31) + this.f20901b.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(code=" + this.f20900a + ", message=" + this.f20901b + ")";
            }
        }

        public /* synthetic */ JsonRpcResponse(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract long getId();

        @JsonClass(generateAdapter = true)
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000f¨\u0006$"}, d2 = {"Lcom/reown/sign/engine/model/EngineDO$JsonRpcResponse$JsonRpcError;", "Lcom/reown/sign/engine/model/EngineDO$JsonRpcResponse;", "", "id", "", "jsonrpc", "Lcom/reown/sign/engine/model/EngineDO$JsonRpcResponse$a;", "error", "<init>", "(JLjava/lang/String;Lcom/reown/sign/engine/model/EngineDO$JsonRpcResponse$a;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Lcom/reown/sign/engine/model/EngineDO$JsonRpcResponse$a;", "copy", "(JLjava/lang/String;Lcom/reown/sign/engine/model/EngineDO$JsonRpcResponse$a;)Lcom/reown/sign/engine/model/EngineDO$JsonRpcResponse$JsonRpcError;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "Lcom/reown/sign/engine/model/EngineDO$JsonRpcResponse$a;", "getError", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class JsonRpcError extends JsonRpcResponse {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            public final long id;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
            public final String jsonrpc;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
            public final a error;

            public /* synthetic */ JsonRpcError(long j10, String str, a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(j10, (i10 & 2) != 0 ? "2.0" : str, aVar);
            }

            public static /* synthetic */ JsonRpcError copy$default(JsonRpcError jsonRpcError, long j10, String str, a aVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = jsonRpcError.id;
                }
                if ((i10 & 2) != 0) {
                    str = jsonRpcError.jsonrpc;
                }
                if ((i10 & 4) != 0) {
                    aVar = jsonRpcError.error;
                }
                return jsonRpcError.copy(j10, str, aVar);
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
            public final a getError() {
                return this.error;
            }

            @NotNull
            public final JsonRpcError copy(long id2, @NotNull String jsonrpc, @NotNull a error) {
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(error, "error");
                return new JsonRpcError(id2, jsonrpc, error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof JsonRpcError)) {
                    return false;
                }
                JsonRpcError jsonRpcError = (JsonRpcError) other;
                return this.id == jsonRpcError.id && Intrinsics.areEqual(this.jsonrpc, jsonRpcError.jsonrpc) && Intrinsics.areEqual(this.error, jsonRpcError.error);
            }

            @NotNull
            public final a getError() {
                return this.error;
            }

            @Override // com.reown.sign.engine.model.EngineDO.JsonRpcResponse
            public long getId() {
                return this.id;
            }

            @NotNull
            public final String getJsonrpc() {
                return this.jsonrpc;
            }

            public int hashCode() {
                return (((a2.k.a(this.id) * 31) + this.jsonrpc.hashCode()) * 31) + this.error.hashCode();
            }

            @NotNull
            public String toString() {
                return "JsonRpcError(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", error=" + this.error + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public JsonRpcError(long j10, @NotNull String jsonrpc, @NotNull a error) {
                super(null);
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(error, "error");
                this.id = j10;
                this.jsonrpc = jsonrpc;
                this.error = error;
            }
        }

        @JsonClass(generateAdapter = true)
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\f¨\u0006!"}, d2 = {"Lcom/reown/sign/engine/model/EngineDO$JsonRpcResponse$JsonRpcResult;", "Lcom/reown/sign/engine/model/EngineDO$JsonRpcResponse;", "", "id", "", "jsonrpc", "result", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "copy", "(JLjava/lang/String;Ljava/lang/String;)Lcom/reown/sign/engine/model/EngineDO$JsonRpcResponse$JsonRpcResult;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "getResult", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class JsonRpcResult extends JsonRpcResponse {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            public final long id;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
            public final String jsonrpc;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
            public final String result;

            public /* synthetic */ JsonRpcResult(long j10, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(j10, (i10 & 2) != 0 ? "2.0" : str, str2);
            }

            public static /* synthetic */ JsonRpcResult copy$default(JsonRpcResult jsonRpcResult, long j10, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = jsonRpcResult.id;
                }
                if ((i10 & 2) != 0) {
                    str = jsonRpcResult.jsonrpc;
                }
                if ((i10 & 4) != 0) {
                    str2 = jsonRpcResult.result;
                }
                return jsonRpcResult.copy(j10, str, str2);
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
            public final String getResult() {
                return this.result;
            }

            @NotNull
            public final JsonRpcResult copy(long id2, @NotNull String jsonrpc, @NotNull String result) {
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(result, "result");
                return new JsonRpcResult(id2, jsonrpc, result);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof JsonRpcResult)) {
                    return false;
                }
                JsonRpcResult jsonRpcResult = (JsonRpcResult) other;
                return this.id == jsonRpcResult.id && Intrinsics.areEqual(this.jsonrpc, jsonRpcResult.jsonrpc) && Intrinsics.areEqual(this.result, jsonRpcResult.result);
            }

            @Override // com.reown.sign.engine.model.EngineDO.JsonRpcResponse
            public long getId() {
                return this.id;
            }

            @NotNull
            public final String getJsonrpc() {
                return this.jsonrpc;
            }

            @NotNull
            public final String getResult() {
                return this.result;
            }

            public int hashCode() {
                return (((a2.k.a(this.id) * 31) + this.jsonrpc.hashCode()) * 31) + this.result.hashCode();
            }

            @NotNull
            public String toString() {
                return "JsonRpcResult(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", result=" + this.result + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public JsonRpcResult(long j10, @NotNull String jsonrpc, @NotNull String result) {
                super(null);
                Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
                Intrinsics.checkNotNullParameter(result, "result");
                this.id = j10;
                this.jsonrpc = jsonrpc;
                this.result = result;
            }
        }

        public JsonRpcResponse() {
            super(null);
        }
    }

    public static final class a extends EngineDO {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f20903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f20905d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f20906e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f20907f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f20908g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f20909h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f20910i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final String f20911j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List f20912k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final List f20913l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final Long f20914m;

        public /* synthetic */ a(String str, List list, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list2, List list3, Long l10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, list, str2, str3, str4, str5, str6, str7, str8, str9, list2, list3, l10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a copy$default(a aVar, String str, List list, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list2, List list3, Long l10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = aVar.f20902a;
            }
            return aVar.copy(str, (i10 & 2) != 0 ? aVar.f20903b : list, (i10 & 4) != 0 ? aVar.f20904c : str2, (i10 & 8) != 0 ? aVar.f20905d : str3, (i10 & 16) != 0 ? aVar.f20906e : str4, (i10 & 32) != 0 ? aVar.f20907f : str5, (i10 & 64) != 0 ? aVar.f20908g : str6, (i10 & 128) != 0 ? aVar.f20909h : str7, (i10 & 256) != 0 ? aVar.f20910i : str8, (i10 & 512) != 0 ? aVar.f20911j : str9, (i10 & 1024) != 0 ? aVar.f20912k : list2, (i10 & 2048) != 0 ? aVar.f20913l : list3, (i10 & 4096) != 0 ? aVar.f20914m : l10);
        }

        public final String component1() {
            return this.f20902a;
        }

        public final String component10() {
            return this.f20911j;
        }

        public final List<String> component11() {
            return this.f20912k;
        }

        public final List<String> component12() {
            return this.f20913l;
        }

        public final Long component13() {
            return this.f20914m;
        }

        @NotNull
        public final List<String> component2() {
            return this.f20903b;
        }

        @NotNull
        public final String component3() {
            return this.f20904c;
        }

        @NotNull
        public final String component4() {
            return this.f20905d;
        }

        @NotNull
        public final String component5() {
            return this.f20906e;
        }

        public final String component6() {
            return this.f20907f;
        }

        public final String component7() {
            return this.f20908g;
        }

        public final String component8() {
            return this.f20909h;
        }

        public final String component9() {
            return this.f20910i;
        }

        @NotNull
        public final a copy(String str, @NotNull List<String> chains, @NotNull String domain, @NotNull String nonce, @NotNull String aud, String str2, String str3, String str4, String str5, String str6, List<String> list, List<String> list2, Long l10) {
            Intrinsics.checkNotNullParameter(chains, "chains");
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(aud, "aud");
            return new a(str, chains, domain, nonce, aud, str2, str3, str4, str5, str6, list, list2, l10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f20902a, aVar.f20902a) && Intrinsics.areEqual(this.f20903b, aVar.f20903b) && Intrinsics.areEqual(this.f20904c, aVar.f20904c) && Intrinsics.areEqual(this.f20905d, aVar.f20905d) && Intrinsics.areEqual(this.f20906e, aVar.f20906e) && Intrinsics.areEqual(this.f20907f, aVar.f20907f) && Intrinsics.areEqual(this.f20908g, aVar.f20908g) && Intrinsics.areEqual(this.f20909h, aVar.f20909h) && Intrinsics.areEqual(this.f20910i, aVar.f20910i) && Intrinsics.areEqual(this.f20911j, aVar.f20911j) && Intrinsics.areEqual(this.f20912k, aVar.f20912k) && Intrinsics.areEqual(this.f20913l, aVar.f20913l) && Intrinsics.areEqual(this.f20914m, aVar.f20914m);
        }

        @NotNull
        public final String getAud() {
            return this.f20906e;
        }

        @NotNull
        public final List<String> getChains() {
            return this.f20903b;
        }

        @NotNull
        public final String getDomain() {
            return this.f20904c;
        }

        public final String getExp() {
            return this.f20909h;
        }

        public final Long getExpiry() {
            return this.f20914m;
        }

        public final List<String> getMethods() {
            return this.f20913l;
        }

        public final String getNbf() {
            return this.f20908g;
        }

        @NotNull
        public final String getNonce() {
            return this.f20905d;
        }

        public final String getPairingTopic() {
            return this.f20902a;
        }

        public final String getRequestId() {
            return this.f20911j;
        }

        public final List<String> getResources() {
            return this.f20912k;
        }

        public final String getStatement() {
            return this.f20910i;
        }

        public final String getType() {
            return this.f20907f;
        }

        public int hashCode() {
            String str = this.f20902a;
            int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + this.f20903b.hashCode()) * 31) + this.f20904c.hashCode()) * 31) + this.f20905d.hashCode()) * 31) + this.f20906e.hashCode()) * 31;
            String str2 = this.f20907f;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f20908g;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f20909h;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.f20910i;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f20911j;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            List list = this.f20912k;
            int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
            List list2 = this.f20913l;
            int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
            Long l10 = this.f20914m;
            return iHashCode8 + (l10 != null ? l10.hashCode() : 0);
        }

        public final void setResources(List<String> list) {
            this.f20912k = list;
        }

        @NotNull
        public String toString() {
            return "Authenticate(pairingTopic=" + this.f20902a + ", chains=" + this.f20903b + ", domain=" + this.f20904c + ", nonce=" + this.f20905d + ", aud=" + this.f20906e + ", type=" + this.f20907f + ", nbf=" + this.f20908g + ", exp=" + this.f20909h + ", statement=" + this.f20910i + ", requestId=" + this.f20911j + ", resources=" + this.f20912k + ", methods=" + this.f20913l + ", expiry=" + this.f20914m + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, @NotNull List<String> chains, @NotNull String domain, @NotNull String nonce, @NotNull String aud, String str2, String str3, String str4, String str5, String str6, List<String> list, List<String> list2, Long l10) {
            super(null);
            Intrinsics.checkNotNullParameter(chains, "chains");
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(aud, "aud");
            this.f20902a = str;
            this.f20903b = chains;
            this.f20904c = domain;
            this.f20905d = nonce;
            this.f20906e = aud;
            this.f20907f = str2;
            this.f20908g = str3;
            this.f20909h = str4;
            this.f20910i = str5;
            this.f20911j = str6;
            this.f20912k = list;
            this.f20913l = list2;
            this.f20914m = l10;
        }
    }

    public static final class a0 extends EngineDO {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q8.e f20915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RelayProtocolOptions f20917c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f20918d;

        public /* synthetic */ a0(q8.e eVar, String str, RelayProtocolOptions relayProtocolOptions, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(eVar, str, relayProtocolOptions, str2);
        }

        @NotNull
        public final RelayProtocolOptions getRelay() {
            return this.f20917c;
        }

        @NotNull
        /* JADX INFO: renamed from: getSymKey-C2wS6ak, reason: not valid java name */
        public final String m4355getSymKeyC2wS6ak() {
            return this.f20916b;
        }

        @NotNull
        public final q8.e getTopic() {
            return this.f20915a;
        }

        @NotNull
        public final String getVersion() {
            return this.f20918d;
        }

        public /* synthetic */ a0(q8.e eVar, String str, RelayProtocolOptions relayProtocolOptions, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(eVar, str, relayProtocolOptions, (i10 & 8) != 0 ? "2" : str2, null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0(q8.e topic, String symKey, RelayProtocolOptions relay, String version) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(symKey, "symKey");
            Intrinsics.checkNotNullParameter(relay, "relay");
            Intrinsics.checkNotNullParameter(version, "version");
            this.f20915a = topic;
            this.f20916b = symKey;
            this.f20917c = relay;
            this.f20918d = version;
        }
    }

    public static final class b extends EngineDO {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20920b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20921c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String name, @NotNull String data, @NotNull String chainId) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            this.f20919a = name;
            this.f20920b = data;
            this.f20921c = chainId;
        }

        public static /* synthetic */ b copy$default(b bVar, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bVar.f20919a;
            }
            if ((i10 & 2) != 0) {
                str2 = bVar.f20920b;
            }
            if ((i10 & 4) != 0) {
                str3 = bVar.f20921c;
            }
            return bVar.copy(str, str2, str3);
        }

        @NotNull
        public final String component1() {
            return this.f20919a;
        }

        @NotNull
        public final String component2() {
            return this.f20920b;
        }

        @NotNull
        public final String component3() {
            return this.f20921c;
        }

        @NotNull
        public final b copy(@NotNull String name, @NotNull String data, @NotNull String chainId) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            return new b(name, data, chainId);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f20919a, bVar.f20919a) && Intrinsics.areEqual(this.f20920b, bVar.f20920b) && Intrinsics.areEqual(this.f20921c, bVar.f20921c);
        }

        @NotNull
        public final String getChainId() {
            return this.f20921c;
        }

        @NotNull
        public final String getData() {
            return this.f20920b;
        }

        @NotNull
        public final String getName() {
            return this.f20919a;
        }

        public int hashCode() {
            return (((this.f20919a.hashCode() * 31) + this.f20920b.hashCode()) * 31) + this.f20921c.hashCode();
        }

        @NotNull
        public String toString() {
            return "Event(name=" + this.f20919a + ", data=" + this.f20920b + ", chainId=" + this.f20921c + ")";
        }
    }

    public static final class c extends EngineDO implements EngineEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20923b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull String pairingTopic, @NotNull String proposerPublicKey) {
            super(null);
            Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
            Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
            this.f20922a = pairingTopic;
            this.f20923b = proposerPublicKey;
        }

        public static /* synthetic */ c copy$default(c cVar, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = cVar.f20922a;
            }
            if ((i10 & 2) != 0) {
                str2 = cVar.f20923b;
            }
            return cVar.copy(str, str2);
        }

        @NotNull
        public final String component1() {
            return this.f20922a;
        }

        @NotNull
        public final String component2() {
            return this.f20923b;
        }

        @NotNull
        public final c copy(@NotNull String pairingTopic, @NotNull String proposerPublicKey) {
            Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
            Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
            return new c(pairingTopic, proposerPublicKey);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.areEqual(this.f20922a, cVar.f20922a) && Intrinsics.areEqual(this.f20923b, cVar.f20923b);
        }

        @NotNull
        public final String getPairingTopic() {
            return this.f20922a;
        }

        @NotNull
        public final String getProposerPublicKey() {
            return this.f20923b;
        }

        public int hashCode() {
            return (this.f20922a.hashCode() * 31) + this.f20923b.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExpiredProposal(pairingTopic=" + this.f20922a + ", proposerPublicKey=" + this.f20923b + ")";
        }
    }

    public static final class d extends EngineDO implements EngineEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f20925b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull String topic, long j10) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            this.f20924a = topic;
            this.f20925b = j10;
        }

        public static /* synthetic */ d copy$default(d dVar, String str, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = dVar.f20924a;
            }
            if ((i10 & 2) != 0) {
                j10 = dVar.f20925b;
            }
            return dVar.copy(str, j10);
        }

        @NotNull
        public final String component1() {
            return this.f20924a;
        }

        public final long component2() {
            return this.f20925b;
        }

        @NotNull
        public final d copy(@NotNull String topic, long j10) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            return new d(topic, j10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.areEqual(this.f20924a, dVar.f20924a) && this.f20925b == dVar.f20925b;
        }

        public final long getId() {
            return this.f20925b;
        }

        @NotNull
        public final String getTopic() {
            return this.f20924a;
        }

        public int hashCode() {
            return (this.f20924a.hashCode() * 31) + a2.k.a(this.f20925b);
        }

        @NotNull
        public String toString() {
            return "ExpiredRequest(topic=" + this.f20924a + ", id=" + this.f20925b + ")";
        }
    }

    public static abstract class e extends EngineDO {

        public static final class a extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final List f20926a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final List f20927b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final List f20928c;

            public /* synthetic */ a(List list, List list2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : list, list2, list3);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ a copy$default(a aVar, List list, List list2, List list3, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    list = aVar.f20926a;
                }
                if ((i10 & 2) != 0) {
                    list2 = aVar.f20927b;
                }
                if ((i10 & 4) != 0) {
                    list3 = aVar.f20928c;
                }
                return aVar.copy(list, list2, list3);
            }

            public final List<String> component1() {
                return this.f20926a;
            }

            @NotNull
            public final List<String> component2() {
                return this.f20927b;
            }

            @NotNull
            public final List<String> component3() {
                return this.f20928c;
            }

            @NotNull
            public final a copy(List<String> list, @NotNull List<String> methods, @NotNull List<String> events) {
                Intrinsics.checkNotNullParameter(methods, "methods");
                Intrinsics.checkNotNullParameter(events, "events");
                return new a(list, methods, events);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.areEqual(this.f20926a, aVar.f20926a) && Intrinsics.areEqual(this.f20927b, aVar.f20927b) && Intrinsics.areEqual(this.f20928c, aVar.f20928c);
            }

            public final List<String> getChains() {
                return this.f20926a;
            }

            @NotNull
            public final List<String> getEvents() {
                return this.f20928c;
            }

            @NotNull
            public final List<String> getMethods() {
                return this.f20927b;
            }

            public int hashCode() {
                List list = this.f20926a;
                return ((((list == null ? 0 : list.hashCode()) * 31) + this.f20927b.hashCode()) * 31) + this.f20928c.hashCode();
            }

            @NotNull
            public String toString() {
                return "Proposal(chains=" + this.f20926a + ", methods=" + this.f20927b + ", events=" + this.f20928c + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list, @NotNull List<String> methods, @NotNull List<String> events) {
                super(null);
                Intrinsics.checkNotNullParameter(methods, "methods");
                Intrinsics.checkNotNullParameter(events, "events");
                this.f20926a = list;
                this.f20927b = methods;
                this.f20928c = events;
            }
        }

        public static final class b extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final List f20929a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final List f20930b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final List f20931c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final List f20932d;

            public /* synthetic */ b(List list, List list2, List list3, List list4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : list, list2, list3, list4);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ b copy$default(b bVar, List list, List list2, List list3, List list4, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    list = bVar.f20929a;
                }
                if ((i10 & 2) != 0) {
                    list2 = bVar.f20930b;
                }
                if ((i10 & 4) != 0) {
                    list3 = bVar.f20931c;
                }
                if ((i10 & 8) != 0) {
                    list4 = bVar.f20932d;
                }
                return bVar.copy(list, list2, list3, list4);
            }

            public final List<String> component1() {
                return this.f20929a;
            }

            @NotNull
            public final List<String> component2() {
                return this.f20930b;
            }

            @NotNull
            public final List<String> component3() {
                return this.f20931c;
            }

            @NotNull
            public final List<String> component4() {
                return this.f20932d;
            }

            @NotNull
            public final b copy(List<String> list, @NotNull List<String> accounts, @NotNull List<String> methods, @NotNull List<String> events) {
                Intrinsics.checkNotNullParameter(accounts, "accounts");
                Intrinsics.checkNotNullParameter(methods, "methods");
                Intrinsics.checkNotNullParameter(events, "events");
                return new b(list, accounts, methods, events);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f20929a, bVar.f20929a) && Intrinsics.areEqual(this.f20930b, bVar.f20930b) && Intrinsics.areEqual(this.f20931c, bVar.f20931c) && Intrinsics.areEqual(this.f20932d, bVar.f20932d);
            }

            @NotNull
            public final List<String> getAccounts() {
                return this.f20930b;
            }

            public final List<String> getChains() {
                return this.f20929a;
            }

            @NotNull
            public final List<String> getEvents() {
                return this.f20932d;
            }

            @NotNull
            public final List<String> getMethods() {
                return this.f20931c;
            }

            public int hashCode() {
                List list = this.f20929a;
                return ((((((list == null ? 0 : list.hashCode()) * 31) + this.f20930b.hashCode()) * 31) + this.f20931c.hashCode()) * 31) + this.f20932d.hashCode();
            }

            @NotNull
            public String toString() {
                return "Session(chains=" + this.f20929a + ", accounts=" + this.f20930b + ", methods=" + this.f20931c + ", events=" + this.f20932d + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(List<String> list, @NotNull List<String> accounts, @NotNull List<String> methods, @NotNull List<String> events) {
                super(null);
                Intrinsics.checkNotNullParameter(accounts, "accounts");
                Intrinsics.checkNotNullParameter(methods, "methods");
                Intrinsics.checkNotNullParameter(events, "events");
                this.f20929a = list;
                this.f20930b = accounts;
                this.f20931c = methods;
                this.f20932d = events;
            }
        }

        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public e() {
            super(null);
        }
    }

    public static final class f extends EngineDO implements EngineEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q8.e f20933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AppMetaData f20934b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull q8.e topic, AppMetaData appMetaData) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            this.f20933a = topic;
            this.f20934b = appMetaData;
        }

        public static /* synthetic */ f copy$default(f fVar, q8.e eVar, AppMetaData appMetaData, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                eVar = fVar.f20933a;
            }
            if ((i10 & 2) != 0) {
                appMetaData = fVar.f20934b;
            }
            return fVar.copy(eVar, appMetaData);
        }

        @NotNull
        public final q8.e component1() {
            return this.f20933a;
        }

        public final AppMetaData component2() {
            return this.f20934b;
        }

        @NotNull
        public final f copy(@NotNull q8.e topic, AppMetaData appMetaData) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            return new f(topic, appMetaData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.areEqual(this.f20933a, fVar.f20933a) && Intrinsics.areEqual(this.f20934b, fVar.f20934b);
        }

        public final AppMetaData getAppMetaData() {
            return this.f20934b;
        }

        @NotNull
        public final q8.e getTopic() {
            return this.f20933a;
        }

        public int hashCode() {
            int iHashCode = this.f20933a.hashCode() * 31;
            AppMetaData appMetaData = this.f20934b;
            return iHashCode + (appMetaData == null ? 0 : appMetaData.hashCode());
        }

        @NotNull
        public String toString() {
            return "PairingSettle(topic=" + this.f20933a + ", appMetaData=" + this.f20934b + ")";
        }
    }

    public static final class g extends EngineDO {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AppMetaData f20936b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull String publicKey, @NotNull AppMetaData metadata) {
            super(null);
            Intrinsics.checkNotNullParameter(publicKey, "publicKey");
            Intrinsics.checkNotNullParameter(metadata, "metadata");
            this.f20935a = publicKey;
            this.f20936b = metadata;
        }

        public static /* synthetic */ g copy$default(g gVar, String str, AppMetaData appMetaData, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = gVar.f20935a;
            }
            if ((i10 & 2) != 0) {
                appMetaData = gVar.f20936b;
            }
            return gVar.copy(str, appMetaData);
        }

        @NotNull
        public final String component1() {
            return this.f20935a;
        }

        @NotNull
        public final AppMetaData component2() {
            return this.f20936b;
        }

        @NotNull
        public final g copy(@NotNull String publicKey, @NotNull AppMetaData metadata) {
            Intrinsics.checkNotNullParameter(publicKey, "publicKey");
            Intrinsics.checkNotNullParameter(metadata, "metadata");
            return new g(publicKey, metadata);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Intrinsics.areEqual(this.f20935a, gVar.f20935a) && Intrinsics.areEqual(this.f20936b, gVar.f20936b);
        }

        @NotNull
        public final AppMetaData getMetadata() {
            return this.f20936b;
        }

        @NotNull
        public final String getPublicKey() {
            return this.f20935a;
        }

        public int hashCode() {
            return (this.f20935a.hashCode() * 31) + this.f20936b.hashCode();
        }

        @NotNull
        public String toString() {
            return "Participant(publicKey=" + this.f20935a + ", metadata=" + this.f20936b + ")";
        }
    }

    public static final class h extends EngineDO {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f20937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20938b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20939c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f20940d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f20941e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f20942f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f20943g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f20944h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f20945i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final String f20946j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List f20947k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final String f20948l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(@NotNull List<String> chains, @NotNull String domain, @NotNull String nonce, @NotNull String aud, String str, @NotNull String iat, String str2, String str3, String str4, String str5, List<String> list, @NotNull String version) {
            super(null);
            Intrinsics.checkNotNullParameter(chains, "chains");
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(aud, "aud");
            Intrinsics.checkNotNullParameter(iat, "iat");
            Intrinsics.checkNotNullParameter(version, "version");
            this.f20937a = chains;
            this.f20938b = domain;
            this.f20939c = nonce;
            this.f20940d = aud;
            this.f20941e = str;
            this.f20942f = iat;
            this.f20943g = str2;
            this.f20944h = str3;
            this.f20945i = str4;
            this.f20946j = str5;
            this.f20947k = list;
            this.f20948l = version;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ h copy$default(h hVar, List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list2, String str10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = hVar.f20937a;
            }
            if ((i10 & 2) != 0) {
                str = hVar.f20938b;
            }
            if ((i10 & 4) != 0) {
                str2 = hVar.f20939c;
            }
            if ((i10 & 8) != 0) {
                str3 = hVar.f20940d;
            }
            if ((i10 & 16) != 0) {
                str4 = hVar.f20941e;
            }
            if ((i10 & 32) != 0) {
                str5 = hVar.f20942f;
            }
            if ((i10 & 64) != 0) {
                str6 = hVar.f20943g;
            }
            if ((i10 & 128) != 0) {
                str7 = hVar.f20944h;
            }
            if ((i10 & 256) != 0) {
                str8 = hVar.f20945i;
            }
            if ((i10 & 512) != 0) {
                str9 = hVar.f20946j;
            }
            if ((i10 & 1024) != 0) {
                list2 = hVar.f20947k;
            }
            if ((i10 & 2048) != 0) {
                str10 = hVar.f20948l;
            }
            List list3 = list2;
            String str11 = str10;
            String str12 = str8;
            String str13 = str9;
            String str14 = str6;
            String str15 = str7;
            String str16 = str4;
            String str17 = str5;
            return hVar.copy(list, str, str2, str3, str16, str17, str14, str15, str12, str13, list3, str11);
        }

        @NotNull
        public final List<String> component1() {
            return this.f20937a;
        }

        public final String component10() {
            return this.f20946j;
        }

        public final List<String> component11() {
            return this.f20947k;
        }

        @NotNull
        public final String component12() {
            return this.f20948l;
        }

        @NotNull
        public final String component2() {
            return this.f20938b;
        }

        @NotNull
        public final String component3() {
            return this.f20939c;
        }

        @NotNull
        public final String component4() {
            return this.f20940d;
        }

        public final String component5() {
            return this.f20941e;
        }

        @NotNull
        public final String component6() {
            return this.f20942f;
        }

        public final String component7() {
            return this.f20943g;
        }

        public final String component8() {
            return this.f20944h;
        }

        public final String component9() {
            return this.f20945i;
        }

        @NotNull
        public final h copy(@NotNull List<String> chains, @NotNull String domain, @NotNull String nonce, @NotNull String aud, String str, @NotNull String iat, String str2, String str3, String str4, String str5, List<String> list, @NotNull String version) {
            Intrinsics.checkNotNullParameter(chains, "chains");
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(aud, "aud");
            Intrinsics.checkNotNullParameter(iat, "iat");
            Intrinsics.checkNotNullParameter(version, "version");
            return new h(chains, domain, nonce, aud, str, iat, str2, str3, str4, str5, list, version);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Intrinsics.areEqual(this.f20937a, hVar.f20937a) && Intrinsics.areEqual(this.f20938b, hVar.f20938b) && Intrinsics.areEqual(this.f20939c, hVar.f20939c) && Intrinsics.areEqual(this.f20940d, hVar.f20940d) && Intrinsics.areEqual(this.f20941e, hVar.f20941e) && Intrinsics.areEqual(this.f20942f, hVar.f20942f) && Intrinsics.areEqual(this.f20943g, hVar.f20943g) && Intrinsics.areEqual(this.f20944h, hVar.f20944h) && Intrinsics.areEqual(this.f20945i, hVar.f20945i) && Intrinsics.areEqual(this.f20946j, hVar.f20946j) && Intrinsics.areEqual(this.f20947k, hVar.f20947k) && Intrinsics.areEqual(this.f20948l, hVar.f20948l);
        }

        @NotNull
        public final String getAud() {
            return this.f20940d;
        }

        @NotNull
        public final List<String> getChains() {
            return this.f20937a;
        }

        @NotNull
        public final String getDomain() {
            return this.f20938b;
        }

        public final String getExp() {
            return this.f20944h;
        }

        @NotNull
        public final String getIat() {
            return this.f20942f;
        }

        public final String getNbf() {
            return this.f20943g;
        }

        @NotNull
        public final String getNonce() {
            return this.f20939c;
        }

        public final String getRequestId() {
            return this.f20946j;
        }

        public final List<String> getResources() {
            return this.f20947k;
        }

        public final String getStatement() {
            return this.f20945i;
        }

        public final String getType() {
            return this.f20941e;
        }

        @NotNull
        public final String getVersion() {
            return this.f20948l;
        }

        public int hashCode() {
            int iHashCode = ((((((this.f20937a.hashCode() * 31) + this.f20938b.hashCode()) * 31) + this.f20939c.hashCode()) * 31) + this.f20940d.hashCode()) * 31;
            String str = this.f20941e;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f20942f.hashCode()) * 31;
            String str2 = this.f20943g;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f20944h;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f20945i;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.f20946j;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            List list = this.f20947k;
            return ((iHashCode6 + (list != null ? list.hashCode() : 0)) * 31) + this.f20948l.hashCode();
        }

        public final void setResources(List<String> list) {
            this.f20947k = list;
        }

        @NotNull
        public String toString() {
            return "PayloadParams(chains=" + this.f20937a + ", domain=" + this.f20938b + ", nonce=" + this.f20939c + ", aud=" + this.f20940d + ", type=" + this.f20941e + ", iat=" + this.f20942f + ", nbf=" + this.f20943g + ", exp=" + this.f20944h + ", statement=" + this.f20945i + ", requestId=" + this.f20946j + ", resources=" + this.f20947k + ", version=" + this.f20948l + ")";
        }
    }

    public static final class i extends EngineDO {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20950b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20951c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f20952d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Expiry f20953e;

        public /* synthetic */ i(String str, String str2, String str3, String str4, Expiry expiry, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i10 & 16) != 0 ? null : expiry);
        }

        public static /* synthetic */ i copy$default(i iVar, String str, String str2, String str3, String str4, Expiry expiry, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = iVar.f20949a;
            }
            if ((i10 & 2) != 0) {
                str2 = iVar.f20950b;
            }
            if ((i10 & 4) != 0) {
                str3 = iVar.f20951c;
            }
            if ((i10 & 8) != 0) {
                str4 = iVar.f20952d;
            }
            if ((i10 & 16) != 0) {
                expiry = iVar.f20953e;
            }
            Expiry expiry2 = expiry;
            String str5 = str3;
            return iVar.copy(str, str2, str5, str4, expiry2);
        }

        @NotNull
        public final String component1() {
            return this.f20949a;
        }

        @NotNull
        public final String component2() {
            return this.f20950b;
        }

        @NotNull
        public final String component3() {
            return this.f20951c;
        }

        @NotNull
        public final String component4() {
            return this.f20952d;
        }

        public final Expiry component5() {
            return this.f20953e;
        }

        @NotNull
        public final i copy(@NotNull String topic, @NotNull String method, @NotNull String params, @NotNull String chainId, Expiry expiry) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            return new i(topic, method, params, chainId, expiry);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Intrinsics.areEqual(this.f20949a, iVar.f20949a) && Intrinsics.areEqual(this.f20950b, iVar.f20950b) && Intrinsics.areEqual(this.f20951c, iVar.f20951c) && Intrinsics.areEqual(this.f20952d, iVar.f20952d) && Intrinsics.areEqual(this.f20953e, iVar.f20953e);
        }

        @NotNull
        public final String getChainId() {
            return this.f20952d;
        }

        public final Expiry getExpiry() {
            return this.f20953e;
        }

        @NotNull
        public final String getMethod() {
            return this.f20950b;
        }

        @NotNull
        public final String getParams() {
            return this.f20951c;
        }

        @NotNull
        public final String getTopic() {
            return this.f20949a;
        }

        public int hashCode() {
            int iHashCode = ((((((this.f20949a.hashCode() * 31) + this.f20950b.hashCode()) * 31) + this.f20951c.hashCode()) * 31) + this.f20952d.hashCode()) * 31;
            Expiry expiry = this.f20953e;
            return iHashCode + (expiry == null ? 0 : expiry.hashCode());
        }

        @NotNull
        public String toString() {
            return "Request(topic=" + this.f20949a + ", method=" + this.f20950b + ", params=" + this.f20951c + ", chainId=" + this.f20952d + ", expiry=" + this.f20953e + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(@NotNull String topic, @NotNull String method, @NotNull String params, @NotNull String chainId, Expiry expiry) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            this.f20949a = topic;
            this.f20950b = method;
            this.f20951c = params;
            this.f20952d = chainId;
            this.f20953e = expiry;
        }
    }

    public static final class j extends EngineDO implements Sequence, EngineEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q8.e f20954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Expiry f20955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20956c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Map f20957d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Map f20958e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Map f20959f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AppMetaData f20960g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(@NotNull q8.e topic, @NotNull Expiry expiry, @NotNull String pairingTopic, @NotNull Map<String, e.a> requiredNamespaces, Map<String, e.a> map, @NotNull Map<String, e.b> namespaces, AppMetaData appMetaData) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(expiry, "expiry");
            Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
            Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            this.f20954a = topic;
            this.f20955b = expiry;
            this.f20956c = pairingTopic;
            this.f20957d = requiredNamespaces;
            this.f20958e = map;
            this.f20959f = namespaces;
            this.f20960g = appMetaData;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ j copy$default(j jVar, q8.e eVar, Expiry expiry, String str, Map map, Map map2, Map map3, AppMetaData appMetaData, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                eVar = jVar.f20954a;
            }
            if ((i10 & 2) != 0) {
                expiry = jVar.f20955b;
            }
            if ((i10 & 4) != 0) {
                str = jVar.f20956c;
            }
            if ((i10 & 8) != 0) {
                map = jVar.f20957d;
            }
            if ((i10 & 16) != 0) {
                map2 = jVar.f20958e;
            }
            if ((i10 & 32) != 0) {
                map3 = jVar.f20959f;
            }
            if ((i10 & 64) != 0) {
                appMetaData = jVar.f20960g;
            }
            Map map4 = map3;
            AppMetaData appMetaData2 = appMetaData;
            Map map5 = map2;
            String str2 = str;
            return jVar.copy(eVar, expiry, str2, map, map5, map4, appMetaData2);
        }

        @NotNull
        public final q8.e component1() {
            return this.f20954a;
        }

        @NotNull
        public final Expiry component2() {
            return this.f20955b;
        }

        @NotNull
        public final String component3() {
            return this.f20956c;
        }

        @NotNull
        public final Map<String, e.a> component4() {
            return this.f20957d;
        }

        public final Map<String, e.a> component5() {
            return this.f20958e;
        }

        @NotNull
        public final Map<String, e.b> component6() {
            return this.f20959f;
        }

        public final AppMetaData component7() {
            return this.f20960g;
        }

        @NotNull
        public final j copy(@NotNull q8.e topic, @NotNull Expiry expiry, @NotNull String pairingTopic, @NotNull Map<String, e.a> requiredNamespaces, Map<String, e.a> map, @NotNull Map<String, e.b> namespaces, AppMetaData appMetaData) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(expiry, "expiry");
            Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
            Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            return new j(topic, expiry, pairingTopic, requiredNamespaces, map, namespaces, appMetaData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Intrinsics.areEqual(this.f20954a, jVar.f20954a) && Intrinsics.areEqual(this.f20955b, jVar.f20955b) && Intrinsics.areEqual(this.f20956c, jVar.f20956c) && Intrinsics.areEqual(this.f20957d, jVar.f20957d) && Intrinsics.areEqual(this.f20958e, jVar.f20958e) && Intrinsics.areEqual(this.f20959f, jVar.f20959f) && Intrinsics.areEqual(this.f20960g, jVar.f20960g);
        }

        @Override // com.reown.android.internal.common.model.type.Sequence
        @NotNull
        public Expiry getExpiry() {
            return this.f20955b;
        }

        @NotNull
        public final Map<String, e.b> getNamespaces() {
            return this.f20959f;
        }

        public final Map<String, e.a> getOptionalNamespaces() {
            return this.f20958e;
        }

        @NotNull
        public final String getPairingTopic() {
            return this.f20956c;
        }

        public final AppMetaData getPeerAppMetaData() {
            return this.f20960g;
        }

        @NotNull
        public final Map<String, e.a> getRequiredNamespaces() {
            return this.f20957d;
        }

        @Override // com.reown.android.internal.common.model.type.Sequence
        @NotNull
        public q8.e getTopic() {
            return this.f20954a;
        }

        public int hashCode() {
            int iHashCode = ((((((this.f20954a.hashCode() * 31) + this.f20955b.hashCode()) * 31) + this.f20956c.hashCode()) * 31) + this.f20957d.hashCode()) * 31;
            Map map = this.f20958e;
            int iHashCode2 = (((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.f20959f.hashCode()) * 31;
            AppMetaData appMetaData = this.f20960g;
            return iHashCode2 + (appMetaData != null ? appMetaData.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Session(topic=" + this.f20954a + ", expiry=" + this.f20955b + ", pairingTopic=" + this.f20956c + ", requiredNamespaces=" + this.f20957d + ", optionalNamespaces=" + this.f20958e + ", namespaces=" + this.f20959f + ", peerAppMetaData=" + this.f20960g + ")";
        }
    }

    public static final class k extends EngineDO implements EngineEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AppMetaData f20962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f20963c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Map f20964d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(@NotNull String topic, AppMetaData appMetaData, @NotNull List<String> accounts, @NotNull Map<String, e.b> namespaces) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(accounts, "accounts");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            this.f20961a = topic;
            this.f20962b = appMetaData;
            this.f20963c = accounts;
            this.f20964d = namespaces;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ k copy$default(k kVar, String str, AppMetaData appMetaData, List list, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = kVar.f20961a;
            }
            if ((i10 & 2) != 0) {
                appMetaData = kVar.f20962b;
            }
            if ((i10 & 4) != 0) {
                list = kVar.f20963c;
            }
            if ((i10 & 8) != 0) {
                map = kVar.f20964d;
            }
            return kVar.copy(str, appMetaData, list, map);
        }

        @NotNull
        public final String component1() {
            return this.f20961a;
        }

        public final AppMetaData component2() {
            return this.f20962b;
        }

        @NotNull
        public final List<String> component3() {
            return this.f20963c;
        }

        @NotNull
        public final Map<String, e.b> component4() {
            return this.f20964d;
        }

        @NotNull
        public final k copy(@NotNull String topic, AppMetaData appMetaData, @NotNull List<String> accounts, @NotNull Map<String, e.b> namespaces) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(accounts, "accounts");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            return new k(topic, appMetaData, accounts, namespaces);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return Intrinsics.areEqual(this.f20961a, kVar.f20961a) && Intrinsics.areEqual(this.f20962b, kVar.f20962b) && Intrinsics.areEqual(this.f20963c, kVar.f20963c) && Intrinsics.areEqual(this.f20964d, kVar.f20964d);
        }

        @NotNull
        public final List<String> getAccounts() {
            return this.f20963c;
        }

        @NotNull
        public final Map<String, e.b> getNamespaces() {
            return this.f20964d;
        }

        public final AppMetaData getPeerAppMetaData() {
            return this.f20962b;
        }

        @NotNull
        public final String getTopic() {
            return this.f20961a;
        }

        public int hashCode() {
            int iHashCode = this.f20961a.hashCode() * 31;
            AppMetaData appMetaData = this.f20962b;
            return ((((iHashCode + (appMetaData == null ? 0 : appMetaData.hashCode())) * 31) + this.f20963c.hashCode()) * 31) + this.f20964d.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionApproved(topic=" + this.f20961a + ", peerAppMetaData=" + this.f20962b + ", accounts=" + this.f20963c + ", namespaces=" + this.f20964d + ")";
        }
    }

    public static final class l extends EngineDO implements EngineEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f20965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20966b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h f20967c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final g f20968d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f20969e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final z f20970f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(long j10, @NotNull String pairingTopic, @NotNull h payloadParams, @NotNull g participant, long j11, @NotNull z verifyContext) {
            super(null);
            Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
            Intrinsics.checkNotNullParameter(payloadParams, "payloadParams");
            Intrinsics.checkNotNullParameter(participant, "participant");
            Intrinsics.checkNotNullParameter(verifyContext, "verifyContext");
            this.f20965a = j10;
            this.f20966b = pairingTopic;
            this.f20967c = payloadParams;
            this.f20968d = participant;
            this.f20969e = j11;
            this.f20970f = verifyContext;
        }

        public static /* synthetic */ l copy$default(l lVar, long j10, String str, h hVar, g gVar, long j11, z zVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = lVar.f20965a;
            }
            long j12 = j10;
            if ((i10 & 2) != 0) {
                str = lVar.f20966b;
            }
            String str2 = str;
            if ((i10 & 4) != 0) {
                hVar = lVar.f20967c;
            }
            h hVar2 = hVar;
            if ((i10 & 8) != 0) {
                gVar = lVar.f20968d;
            }
            return lVar.copy(j12, str2, hVar2, gVar, (i10 & 16) != 0 ? lVar.f20969e : j11, (i10 & 32) != 0 ? lVar.f20970f : zVar);
        }

        public final long component1() {
            return this.f20965a;
        }

        @NotNull
        public final String component2() {
            return this.f20966b;
        }

        @NotNull
        public final h component3() {
            return this.f20967c;
        }

        @NotNull
        public final g component4() {
            return this.f20968d;
        }

        public final long component5() {
            return this.f20969e;
        }

        @NotNull
        public final z component6() {
            return this.f20970f;
        }

        @NotNull
        public final l copy(long j10, @NotNull String pairingTopic, @NotNull h payloadParams, @NotNull g participant, long j11, @NotNull z verifyContext) {
            Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
            Intrinsics.checkNotNullParameter(payloadParams, "payloadParams");
            Intrinsics.checkNotNullParameter(participant, "participant");
            Intrinsics.checkNotNullParameter(verifyContext, "verifyContext");
            return new l(j10, pairingTopic, payloadParams, participant, j11, verifyContext);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return this.f20965a == lVar.f20965a && Intrinsics.areEqual(this.f20966b, lVar.f20966b) && Intrinsics.areEqual(this.f20967c, lVar.f20967c) && Intrinsics.areEqual(this.f20968d, lVar.f20968d) && this.f20969e == lVar.f20969e && Intrinsics.areEqual(this.f20970f, lVar.f20970f);
        }

        public final long getExpiryTimestamp() {
            return this.f20969e;
        }

        public final long getId() {
            return this.f20965a;
        }

        @NotNull
        public final String getPairingTopic() {
            return this.f20966b;
        }

        @NotNull
        public final g getParticipant() {
            return this.f20968d;
        }

        @NotNull
        public final h getPayloadParams() {
            return this.f20967c;
        }

        @NotNull
        public final z getVerifyContext() {
            return this.f20970f;
        }

        public int hashCode() {
            return (((((((((a2.k.a(this.f20965a) * 31) + this.f20966b.hashCode()) * 31) + this.f20967c.hashCode()) * 31) + this.f20968d.hashCode()) * 31) + a2.k.a(this.f20969e)) * 31) + this.f20970f.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionAuthenticateEvent(id=" + this.f20965a + ", pairingTopic=" + this.f20966b + ", payloadParams=" + this.f20967c + ", participant=" + this.f20968d + ", expiryTimestamp=" + this.f20969e + ", verifyContext=" + this.f20970f + ")";
        }
    }

    public static abstract class m extends EngineDO implements EngineEvent {

        public static final class a extends m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f20971a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f20972b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f20973c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j10, int i10, @NotNull String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.f20971a = j10;
                this.f20972b = i10;
                this.f20973c = message;
            }

            public static /* synthetic */ a copy$default(a aVar, long j10, int i10, String str, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    j10 = aVar.f20971a;
                }
                if ((i11 & 2) != 0) {
                    i10 = aVar.f20972b;
                }
                if ((i11 & 4) != 0) {
                    str = aVar.f20973c;
                }
                return aVar.copy(j10, i10, str);
            }

            public final long component1() {
                return this.f20971a;
            }

            public final int component2() {
                return this.f20972b;
            }

            @NotNull
            public final String component3() {
                return this.f20973c;
            }

            @NotNull
            public final a copy(long j10, int i10, @NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new a(j10, i10, message);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f20971a == aVar.f20971a && this.f20972b == aVar.f20972b && Intrinsics.areEqual(this.f20973c, aVar.f20973c);
            }

            public final int getCode() {
                return this.f20972b;
            }

            public final long getId() {
                return this.f20971a;
            }

            @NotNull
            public final String getMessage() {
                return this.f20973c;
            }

            public int hashCode() {
                return (((a2.k.a(this.f20971a) * 31) + this.f20972b) * 31) + this.f20973c.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(id=" + this.f20971a + ", code=" + this.f20972b + ", message=" + this.f20973c + ")";
            }
        }

        public static final class b extends m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f20974a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final List f20975b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final j f20976c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j10, @NotNull List<Cacao> cacaos, j jVar) {
                super(null);
                Intrinsics.checkNotNullParameter(cacaos, "cacaos");
                this.f20974a = j10;
                this.f20975b = cacaos;
                this.f20976c = jVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ b copy$default(b bVar, long j10, List list, j jVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = bVar.f20974a;
                }
                if ((i10 & 2) != 0) {
                    list = bVar.f20975b;
                }
                if ((i10 & 4) != 0) {
                    jVar = bVar.f20976c;
                }
                return bVar.copy(j10, list, jVar);
            }

            public final long component1() {
                return this.f20974a;
            }

            @NotNull
            public final List<Cacao> component2() {
                return this.f20975b;
            }

            public final j component3() {
                return this.f20976c;
            }

            @NotNull
            public final b copy(long j10, @NotNull List<Cacao> cacaos, j jVar) {
                Intrinsics.checkNotNullParameter(cacaos, "cacaos");
                return new b(j10, cacaos, jVar);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return this.f20974a == bVar.f20974a && Intrinsics.areEqual(this.f20975b, bVar.f20975b) && Intrinsics.areEqual(this.f20976c, bVar.f20976c);
            }

            @NotNull
            public final List<Cacao> getCacaos() {
                return this.f20975b;
            }

            public final long getId() {
                return this.f20974a;
            }

            public final j getSession() {
                return this.f20976c;
            }

            public int hashCode() {
                int iA = ((a2.k.a(this.f20974a) * 31) + this.f20975b.hashCode()) * 31;
                j jVar = this.f20976c;
                return iA + (jVar == null ? 0 : jVar.hashCode());
            }

            @NotNull
            public String toString() {
                return "Result(id=" + this.f20974a + ", cacaos=" + this.f20975b + ", session=" + this.f20976c + ")";
            }
        }

        public /* synthetic */ m(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public m() {
            super(null);
        }
    }

    public static final class n extends EngineDO implements EngineEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20978b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(@NotNull String topic, @NotNull String reason) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.f20977a = topic;
            this.f20978b = reason;
        }

        public static /* synthetic */ n copy$default(n nVar, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = nVar.f20977a;
            }
            if ((i10 & 2) != 0) {
                str2 = nVar.f20978b;
            }
            return nVar.copy(str, str2);
        }

        @NotNull
        public final String component1() {
            return this.f20977a;
        }

        @NotNull
        public final String component2() {
            return this.f20978b;
        }

        @NotNull
        public final n copy(@NotNull String topic, @NotNull String reason) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new n(topic, reason);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof n)) {
                return false;
            }
            n nVar = (n) obj;
            return Intrinsics.areEqual(this.f20977a, nVar.f20977a) && Intrinsics.areEqual(this.f20978b, nVar.f20978b);
        }

        @NotNull
        public final String getReason() {
            return this.f20978b;
        }

        @NotNull
        public final String getTopic() {
            return this.f20977a;
        }

        public int hashCode() {
            return (this.f20977a.hashCode() * 31) + this.f20978b.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionDelete(topic=" + this.f20977a + ", reason=" + this.f20978b + ")";
        }
    }

    public static final class o extends EngineDO implements EngineEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20981c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f20982d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(@NotNull String topic, @NotNull String name, @NotNull String data, @NotNull String chainId) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            this.f20979a = topic;
            this.f20980b = name;
            this.f20981c = data;
            this.f20982d = chainId;
        }

        public static /* synthetic */ o copy$default(o oVar, String str, String str2, String str3, String str4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = oVar.f20979a;
            }
            if ((i10 & 2) != 0) {
                str2 = oVar.f20980b;
            }
            if ((i10 & 4) != 0) {
                str3 = oVar.f20981c;
            }
            if ((i10 & 8) != 0) {
                str4 = oVar.f20982d;
            }
            return oVar.copy(str, str2, str3, str4);
        }

        @NotNull
        public final String component1() {
            return this.f20979a;
        }

        @NotNull
        public final String component2() {
            return this.f20980b;
        }

        @NotNull
        public final String component3() {
            return this.f20981c;
        }

        @NotNull
        public final String component4() {
            return this.f20982d;
        }

        @NotNull
        public final o copy(@NotNull String topic, @NotNull String name, @NotNull String data, @NotNull String chainId) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            return new o(topic, name, data, chainId);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof o)) {
                return false;
            }
            o oVar = (o) obj;
            return Intrinsics.areEqual(this.f20979a, oVar.f20979a) && Intrinsics.areEqual(this.f20980b, oVar.f20980b) && Intrinsics.areEqual(this.f20981c, oVar.f20981c) && Intrinsics.areEqual(this.f20982d, oVar.f20982d);
        }

        @NotNull
        public final String getChainId() {
            return this.f20982d;
        }

        @NotNull
        public final String getData() {
            return this.f20981c;
        }

        @NotNull
        public final String getName() {
            return this.f20980b;
        }

        @NotNull
        public final String getTopic() {
            return this.f20979a;
        }

        public int hashCode() {
            return (((((this.f20979a.hashCode() * 31) + this.f20980b.hashCode()) * 31) + this.f20981c.hashCode()) * 31) + this.f20982d.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionEvent(topic=" + this.f20979a + ", name=" + this.f20980b + ", data=" + this.f20981c + ", chainId=" + this.f20982d + ")";
        }
    }

    public static final class p extends EngineDO implements Sequence, EngineEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q8.e f20983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Expiry f20984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20985c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Map f20986d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Map f20987e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Map f20988f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AppMetaData f20989g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(@NotNull q8.e topic, @NotNull Expiry expiry, @NotNull String pairingTopic, @NotNull Map<String, e.a> requiredNamespaces, Map<String, e.a> map, @NotNull Map<String, e.b> namespaces, AppMetaData appMetaData) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(expiry, "expiry");
            Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
            Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            this.f20983a = topic;
            this.f20984b = expiry;
            this.f20985c = pairingTopic;
            this.f20986d = requiredNamespaces;
            this.f20987e = map;
            this.f20988f = namespaces;
            this.f20989g = appMetaData;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ p copy$default(p pVar, q8.e eVar, Expiry expiry, String str, Map map, Map map2, Map map3, AppMetaData appMetaData, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                eVar = pVar.f20983a;
            }
            if ((i10 & 2) != 0) {
                expiry = pVar.f20984b;
            }
            if ((i10 & 4) != 0) {
                str = pVar.f20985c;
            }
            if ((i10 & 8) != 0) {
                map = pVar.f20986d;
            }
            if ((i10 & 16) != 0) {
                map2 = pVar.f20987e;
            }
            if ((i10 & 32) != 0) {
                map3 = pVar.f20988f;
            }
            if ((i10 & 64) != 0) {
                appMetaData = pVar.f20989g;
            }
            Map map4 = map3;
            AppMetaData appMetaData2 = appMetaData;
            Map map5 = map2;
            String str2 = str;
            return pVar.copy(eVar, expiry, str2, map, map5, map4, appMetaData2);
        }

        @NotNull
        public final q8.e component1() {
            return this.f20983a;
        }

        @NotNull
        public final Expiry component2() {
            return this.f20984b;
        }

        @NotNull
        public final String component3() {
            return this.f20985c;
        }

        @NotNull
        public final Map<String, e.a> component4() {
            return this.f20986d;
        }

        public final Map<String, e.a> component5() {
            return this.f20987e;
        }

        @NotNull
        public final Map<String, e.b> component6() {
            return this.f20988f;
        }

        public final AppMetaData component7() {
            return this.f20989g;
        }

        @NotNull
        public final p copy(@NotNull q8.e topic, @NotNull Expiry expiry, @NotNull String pairingTopic, @NotNull Map<String, e.a> requiredNamespaces, Map<String, e.a> map, @NotNull Map<String, e.b> namespaces, AppMetaData appMetaData) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(expiry, "expiry");
            Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
            Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            return new p(topic, expiry, pairingTopic, requiredNamespaces, map, namespaces, appMetaData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof p)) {
                return false;
            }
            p pVar = (p) obj;
            return Intrinsics.areEqual(this.f20983a, pVar.f20983a) && Intrinsics.areEqual(this.f20984b, pVar.f20984b) && Intrinsics.areEqual(this.f20985c, pVar.f20985c) && Intrinsics.areEqual(this.f20986d, pVar.f20986d) && Intrinsics.areEqual(this.f20987e, pVar.f20987e) && Intrinsics.areEqual(this.f20988f, pVar.f20988f) && Intrinsics.areEqual(this.f20989g, pVar.f20989g);
        }

        @Override // com.reown.android.internal.common.model.type.Sequence
        @NotNull
        public Expiry getExpiry() {
            return this.f20984b;
        }

        @NotNull
        public final Map<String, e.b> getNamespaces() {
            return this.f20988f;
        }

        public final Map<String, e.a> getOptionalNamespaces() {
            return this.f20987e;
        }

        @NotNull
        public final String getPairingTopic() {
            return this.f20985c;
        }

        public final AppMetaData getPeerAppMetaData() {
            return this.f20989g;
        }

        @NotNull
        public final Map<String, e.a> getRequiredNamespaces() {
            return this.f20986d;
        }

        @Override // com.reown.android.internal.common.model.type.Sequence
        @NotNull
        public q8.e getTopic() {
            return this.f20983a;
        }

        public int hashCode() {
            int iHashCode = ((((((this.f20983a.hashCode() * 31) + this.f20984b.hashCode()) * 31) + this.f20985c.hashCode()) * 31) + this.f20986d.hashCode()) * 31;
            Map map = this.f20987e;
            int iHashCode2 = (((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.f20988f.hashCode()) * 31;
            AppMetaData appMetaData = this.f20989g;
            return iHashCode2 + (appMetaData != null ? appMetaData.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SessionExtend(topic=" + this.f20983a + ", expiry=" + this.f20984b + ", pairingTopic=" + this.f20985c + ", requiredNamespaces=" + this.f20986d + ", optionalNamespaces=" + this.f20987e + ", namespaces=" + this.f20988f + ", peerAppMetaData=" + this.f20989g + ")";
        }
    }

    public static final class q extends EngineDO implements EngineEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20990a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20991b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20992c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final JsonRpcResponse f20993d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(@NotNull String topic, String str, @NotNull String method, @NotNull JsonRpcResponse result) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(result, "result");
            this.f20990a = topic;
            this.f20991b = str;
            this.f20992c = method;
            this.f20993d = result;
        }

        public static /* synthetic */ q copy$default(q qVar, String str, String str2, String str3, JsonRpcResponse jsonRpcResponse, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = qVar.f20990a;
            }
            if ((i10 & 2) != 0) {
                str2 = qVar.f20991b;
            }
            if ((i10 & 4) != 0) {
                str3 = qVar.f20992c;
            }
            if ((i10 & 8) != 0) {
                jsonRpcResponse = qVar.f20993d;
            }
            return qVar.copy(str, str2, str3, jsonRpcResponse);
        }

        @NotNull
        public final String component1() {
            return this.f20990a;
        }

        public final String component2() {
            return this.f20991b;
        }

        @NotNull
        public final String component3() {
            return this.f20992c;
        }

        @NotNull
        public final JsonRpcResponse component4() {
            return this.f20993d;
        }

        @NotNull
        public final q copy(@NotNull String topic, String str, @NotNull String method, @NotNull JsonRpcResponse result) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(result, "result");
            return new q(topic, str, method, result);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof q)) {
                return false;
            }
            q qVar = (q) obj;
            return Intrinsics.areEqual(this.f20990a, qVar.f20990a) && Intrinsics.areEqual(this.f20991b, qVar.f20991b) && Intrinsics.areEqual(this.f20992c, qVar.f20992c) && Intrinsics.areEqual(this.f20993d, qVar.f20993d);
        }

        public final String getChainId() {
            return this.f20991b;
        }

        @NotNull
        public final String getMethod() {
            return this.f20992c;
        }

        @NotNull
        public final JsonRpcResponse getResult() {
            return this.f20993d;
        }

        @NotNull
        public final String getTopic() {
            return this.f20990a;
        }

        public int hashCode() {
            int iHashCode = this.f20990a.hashCode() * 31;
            String str = this.f20991b;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f20992c.hashCode()) * 31) + this.f20993d.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionPayloadResponse(topic=" + this.f20990a + ", chainId=" + this.f20991b + ", method=" + this.f20992c + ", result=" + this.f20993d + ")";
        }
    }

    public static final class r extends EngineDO implements EngineEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20996c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f20997d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List f20998e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f20999f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Map f21000g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Map f21001h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Map f21002i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final String f21003j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final String f21004k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final String f21005l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final Map f21006m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(@NotNull String pairingTopic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<URI> icons, @NotNull String redirect, @NotNull Map<String, e.a> requiredNamespaces, @NotNull Map<String, e.a> optionalNamespaces, Map<String, String> map, @NotNull String proposerPublicKey, @NotNull String relayProtocol, String str, Map<String, String> map2) {
            super(null);
            Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(icons, "icons");
            Intrinsics.checkNotNullParameter(redirect, "redirect");
            Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
            Intrinsics.checkNotNullParameter(optionalNamespaces, "optionalNamespaces");
            Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
            Intrinsics.checkNotNullParameter(relayProtocol, "relayProtocol");
            this.f20994a = pairingTopic;
            this.f20995b = name;
            this.f20996c = description;
            this.f20997d = url;
            this.f20998e = icons;
            this.f20999f = redirect;
            this.f21000g = requiredNamespaces;
            this.f21001h = optionalNamespaces;
            this.f21002i = map;
            this.f21003j = proposerPublicKey;
            this.f21004k = relayProtocol;
            this.f21005l = str;
            this.f21006m = map2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ r copy$default(r rVar, String str, String str2, String str3, String str4, List list, String str5, Map map, Map map2, Map map3, String str6, String str7, String str8, Map map4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = rVar.f20994a;
            }
            return rVar.copy(str, (i10 & 2) != 0 ? rVar.f20995b : str2, (i10 & 4) != 0 ? rVar.f20996c : str3, (i10 & 8) != 0 ? rVar.f20997d : str4, (i10 & 16) != 0 ? rVar.f20998e : list, (i10 & 32) != 0 ? rVar.f20999f : str5, (i10 & 64) != 0 ? rVar.f21000g : map, (i10 & 128) != 0 ? rVar.f21001h : map2, (i10 & 256) != 0 ? rVar.f21002i : map3, (i10 & 512) != 0 ? rVar.f21003j : str6, (i10 & 1024) != 0 ? rVar.f21004k : str7, (i10 & 2048) != 0 ? rVar.f21005l : str8, (i10 & 4096) != 0 ? rVar.f21006m : map4);
        }

        @NotNull
        public final String component1() {
            return this.f20994a;
        }

        @NotNull
        public final String component10() {
            return this.f21003j;
        }

        @NotNull
        public final String component11() {
            return this.f21004k;
        }

        public final String component12() {
            return this.f21005l;
        }

        public final Map<String, String> component13() {
            return this.f21006m;
        }

        @NotNull
        public final String component2() {
            return this.f20995b;
        }

        @NotNull
        public final String component3() {
            return this.f20996c;
        }

        @NotNull
        public final String component4() {
            return this.f20997d;
        }

        @NotNull
        public final List<URI> component5() {
            return this.f20998e;
        }

        @NotNull
        public final String component6() {
            return this.f20999f;
        }

        @NotNull
        public final Map<String, e.a> component7() {
            return this.f21000g;
        }

        @NotNull
        public final Map<String, e.a> component8() {
            return this.f21001h;
        }

        public final Map<String, String> component9() {
            return this.f21002i;
        }

        @NotNull
        public final r copy(@NotNull String pairingTopic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<URI> icons, @NotNull String redirect, @NotNull Map<String, e.a> requiredNamespaces, @NotNull Map<String, e.a> optionalNamespaces, Map<String, String> map, @NotNull String proposerPublicKey, @NotNull String relayProtocol, String str, Map<String, String> map2) {
            Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(icons, "icons");
            Intrinsics.checkNotNullParameter(redirect, "redirect");
            Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
            Intrinsics.checkNotNullParameter(optionalNamespaces, "optionalNamespaces");
            Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
            Intrinsics.checkNotNullParameter(relayProtocol, "relayProtocol");
            return new r(pairingTopic, name, description, url, icons, redirect, requiredNamespaces, optionalNamespaces, map, proposerPublicKey, relayProtocol, str, map2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof r)) {
                return false;
            }
            r rVar = (r) obj;
            return Intrinsics.areEqual(this.f20994a, rVar.f20994a) && Intrinsics.areEqual(this.f20995b, rVar.f20995b) && Intrinsics.areEqual(this.f20996c, rVar.f20996c) && Intrinsics.areEqual(this.f20997d, rVar.f20997d) && Intrinsics.areEqual(this.f20998e, rVar.f20998e) && Intrinsics.areEqual(this.f20999f, rVar.f20999f) && Intrinsics.areEqual(this.f21000g, rVar.f21000g) && Intrinsics.areEqual(this.f21001h, rVar.f21001h) && Intrinsics.areEqual(this.f21002i, rVar.f21002i) && Intrinsics.areEqual(this.f21003j, rVar.f21003j) && Intrinsics.areEqual(this.f21004k, rVar.f21004k) && Intrinsics.areEqual(this.f21005l, rVar.f21005l) && Intrinsics.areEqual(this.f21006m, rVar.f21006m);
        }

        @NotNull
        public final String getDescription() {
            return this.f20996c;
        }

        @NotNull
        public final List<URI> getIcons() {
            return this.f20998e;
        }

        @NotNull
        public final String getName() {
            return this.f20995b;
        }

        @NotNull
        public final Map<String, e.a> getOptionalNamespaces() {
            return this.f21001h;
        }

        @NotNull
        public final String getPairingTopic() {
            return this.f20994a;
        }

        public final Map<String, String> getProperties() {
            return this.f21002i;
        }

        @NotNull
        public final String getProposerPublicKey() {
            return this.f21003j;
        }

        @NotNull
        public final String getRedirect() {
            return this.f20999f;
        }

        public final String getRelayData() {
            return this.f21005l;
        }

        @NotNull
        public final String getRelayProtocol() {
            return this.f21004k;
        }

        @NotNull
        public final Map<String, e.a> getRequiredNamespaces() {
            return this.f21000g;
        }

        public final Map<String, String> getScopedProperties() {
            return this.f21006m;
        }

        @NotNull
        public final String getUrl() {
            return this.f20997d;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((this.f20994a.hashCode() * 31) + this.f20995b.hashCode()) * 31) + this.f20996c.hashCode()) * 31) + this.f20997d.hashCode()) * 31) + this.f20998e.hashCode()) * 31) + this.f20999f.hashCode()) * 31) + this.f21000g.hashCode()) * 31) + this.f21001h.hashCode()) * 31;
            Map map = this.f21002i;
            int iHashCode2 = (((((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.f21003j.hashCode()) * 31) + this.f21004k.hashCode()) * 31;
            String str = this.f21005l;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            Map map2 = this.f21006m;
            return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SessionProposal(pairingTopic=" + this.f20994a + ", name=" + this.f20995b + ", description=" + this.f20996c + ", url=" + this.f20997d + ", icons=" + this.f20998e + ", redirect=" + this.f20999f + ", requiredNamespaces=" + this.f21000g + ", optionalNamespaces=" + this.f21001h + ", properties=" + this.f21002i + ", proposerPublicKey=" + this.f21003j + ", relayProtocol=" + this.f21004k + ", relayData=" + this.f21005l + ", scopedProperties=" + this.f21006m + ")";
        }
    }

    public static final class s extends EngineDO implements EngineEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r f21007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final z f21008b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(@NotNull r proposal, @NotNull z context) {
            super(null);
            Intrinsics.checkNotNullParameter(proposal, "proposal");
            Intrinsics.checkNotNullParameter(context, "context");
            this.f21007a = proposal;
            this.f21008b = context;
        }

        public static /* synthetic */ s copy$default(s sVar, r rVar, z zVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                rVar = sVar.f21007a;
            }
            if ((i10 & 2) != 0) {
                zVar = sVar.f21008b;
            }
            return sVar.copy(rVar, zVar);
        }

        @NotNull
        public final r component1() {
            return this.f21007a;
        }

        @NotNull
        public final z component2() {
            return this.f21008b;
        }

        @NotNull
        public final s copy(@NotNull r proposal, @NotNull z context) {
            Intrinsics.checkNotNullParameter(proposal, "proposal");
            Intrinsics.checkNotNullParameter(context, "context");
            return new s(proposal, context);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof s)) {
                return false;
            }
            s sVar = (s) obj;
            return Intrinsics.areEqual(this.f21007a, sVar.f21007a) && Intrinsics.areEqual(this.f21008b, sVar.f21008b);
        }

        @NotNull
        public final z getContext() {
            return this.f21008b;
        }

        @NotNull
        public final r getProposal() {
            return this.f21007a;
        }

        public int hashCode() {
            return (this.f21007a.hashCode() * 31) + this.f21008b.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionProposalEvent(proposal=" + this.f21007a + ", context=" + this.f21008b + ")";
        }
    }

    public static final class t extends EngineDO implements EngineEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f21009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f21010b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(@NotNull String topic, @NotNull String reason) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.f21009a = topic;
            this.f21010b = reason;
        }

        public static /* synthetic */ t copy$default(t tVar, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = tVar.f21009a;
            }
            if ((i10 & 2) != 0) {
                str2 = tVar.f21010b;
            }
            return tVar.copy(str, str2);
        }

        @NotNull
        public final String component1() {
            return this.f21009a;
        }

        @NotNull
        public final String component2() {
            return this.f21010b;
        }

        @NotNull
        public final t copy(@NotNull String topic, @NotNull String reason) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new t(topic, reason);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof t)) {
                return false;
            }
            t tVar = (t) obj;
            return Intrinsics.areEqual(this.f21009a, tVar.f21009a) && Intrinsics.areEqual(this.f21010b, tVar.f21010b);
        }

        @NotNull
        public final String getReason() {
            return this.f21010b;
        }

        @NotNull
        public final String getTopic() {
            return this.f21009a;
        }

        public int hashCode() {
            return (this.f21009a.hashCode() * 31) + this.f21010b.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionRejected(topic=" + this.f21009a + ", reason=" + this.f21010b + ")";
        }
    }

    public static final class u extends EngineDO implements EngineEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f21011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f21012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AppMetaData f21013c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a f21014d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Expiry f21015e;

        public static final class a extends EngineDO {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f21016a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f21017b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f21018c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j10, @NotNull String method, @NotNull String params) {
                super(null);
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                this.f21016a = j10;
                this.f21017b = method;
                this.f21018c = params;
            }

            public static /* synthetic */ a copy$default(a aVar, long j10, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    j10 = aVar.f21016a;
                }
                if ((i10 & 2) != 0) {
                    str = aVar.f21017b;
                }
                if ((i10 & 4) != 0) {
                    str2 = aVar.f21018c;
                }
                return aVar.copy(j10, str, str2);
            }

            public final long component1() {
                return this.f21016a;
            }

            @NotNull
            public final String component2() {
                return this.f21017b;
            }

            @NotNull
            public final String component3() {
                return this.f21018c;
            }

            @NotNull
            public final a copy(long j10, @NotNull String method, @NotNull String params) {
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(params, "params");
                return new a(j10, method, params);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f21016a == aVar.f21016a && Intrinsics.areEqual(this.f21017b, aVar.f21017b) && Intrinsics.areEqual(this.f21018c, aVar.f21018c);
            }

            public final long getId() {
                return this.f21016a;
            }

            @NotNull
            public final String getMethod() {
                return this.f21017b;
            }

            @NotNull
            public final String getParams() {
                return this.f21018c;
            }

            public int hashCode() {
                return (((a2.k.a(this.f21016a) * 31) + this.f21017b.hashCode()) * 31) + this.f21018c.hashCode();
            }

            @NotNull
            public String toString() {
                return "JSONRPCRequest(id=" + this.f21016a + ", method=" + this.f21017b + ", params=" + this.f21018c + ")";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(@NotNull String topic, String str, AppMetaData appMetaData, @NotNull a request, Expiry expiry) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(request, "request");
            this.f21011a = topic;
            this.f21012b = str;
            this.f21013c = appMetaData;
            this.f21014d = request;
            this.f21015e = expiry;
        }

        public static /* synthetic */ u copy$default(u uVar, String str, String str2, AppMetaData appMetaData, a aVar, Expiry expiry, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = uVar.f21011a;
            }
            if ((i10 & 2) != 0) {
                str2 = uVar.f21012b;
            }
            if ((i10 & 4) != 0) {
                appMetaData = uVar.f21013c;
            }
            if ((i10 & 8) != 0) {
                aVar = uVar.f21014d;
            }
            if ((i10 & 16) != 0) {
                expiry = uVar.f21015e;
            }
            Expiry expiry2 = expiry;
            AppMetaData appMetaData2 = appMetaData;
            return uVar.copy(str, str2, appMetaData2, aVar, expiry2);
        }

        @NotNull
        public final String component1() {
            return this.f21011a;
        }

        public final String component2() {
            return this.f21012b;
        }

        public final AppMetaData component3() {
            return this.f21013c;
        }

        @NotNull
        public final a component4() {
            return this.f21014d;
        }

        public final Expiry component5() {
            return this.f21015e;
        }

        @NotNull
        public final u copy(@NotNull String topic, String str, AppMetaData appMetaData, @NotNull a request, Expiry expiry) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(request, "request");
            return new u(topic, str, appMetaData, request, expiry);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof u)) {
                return false;
            }
            u uVar = (u) obj;
            return Intrinsics.areEqual(this.f21011a, uVar.f21011a) && Intrinsics.areEqual(this.f21012b, uVar.f21012b) && Intrinsics.areEqual(this.f21013c, uVar.f21013c) && Intrinsics.areEqual(this.f21014d, uVar.f21014d) && Intrinsics.areEqual(this.f21015e, uVar.f21015e);
        }

        public final String getChainId() {
            return this.f21012b;
        }

        public final Expiry getExpiry() {
            return this.f21015e;
        }

        public final AppMetaData getPeerAppMetaData() {
            return this.f21013c;
        }

        @NotNull
        public final a getRequest() {
            return this.f21014d;
        }

        @NotNull
        public final String getTopic() {
            return this.f21011a;
        }

        public int hashCode() {
            int iHashCode = this.f21011a.hashCode() * 31;
            String str = this.f21012b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            AppMetaData appMetaData = this.f21013c;
            int iHashCode3 = (((iHashCode2 + (appMetaData == null ? 0 : appMetaData.hashCode())) * 31) + this.f21014d.hashCode()) * 31;
            Expiry expiry = this.f21015e;
            return iHashCode3 + (expiry != null ? expiry.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SessionRequest(topic=" + this.f21011a + ", chainId=" + this.f21012b + ", peerAppMetaData=" + this.f21013c + ", request=" + this.f21014d + ", expiry=" + this.f21015e + ")";
        }
    }

    public static final class v extends EngineDO implements EngineEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u f21019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final z f21020b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(@NotNull u request, @NotNull z context) {
            super(null);
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(context, "context");
            this.f21019a = request;
            this.f21020b = context;
        }

        public static /* synthetic */ v copy$default(v vVar, u uVar, z zVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                uVar = vVar.f21019a;
            }
            if ((i10 & 2) != 0) {
                zVar = vVar.f21020b;
            }
            return vVar.copy(uVar, zVar);
        }

        @NotNull
        public final u component1() {
            return this.f21019a;
        }

        @NotNull
        public final z component2() {
            return this.f21020b;
        }

        @NotNull
        public final v copy(@NotNull u request, @NotNull z context) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(context, "context");
            return new v(request, context);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof v)) {
                return false;
            }
            v vVar = (v) obj;
            return Intrinsics.areEqual(this.f21019a, vVar.f21019a) && Intrinsics.areEqual(this.f21020b, vVar.f21020b);
        }

        @NotNull
        public final z getContext() {
            return this.f21020b;
        }

        @NotNull
        public final u getRequest() {
            return this.f21019a;
        }

        public int hashCode() {
            return (this.f21019a.hashCode() * 31) + this.f21020b.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionRequestEvent(request=" + this.f21019a + ", context=" + this.f21020b + ")";
        }
    }

    public static final class w extends EngineDO implements EngineEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q8.e f21021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map f21022b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(@NotNull q8.e topic, @NotNull Map<String, e.b> namespaces) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            this.f21021a = topic;
            this.f21022b = namespaces;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ w copy$default(w wVar, q8.e eVar, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                eVar = wVar.f21021a;
            }
            if ((i10 & 2) != 0) {
                map = wVar.f21022b;
            }
            return wVar.copy(eVar, map);
        }

        @NotNull
        public final q8.e component1() {
            return this.f21021a;
        }

        @NotNull
        public final Map<String, e.b> component2() {
            return this.f21022b;
        }

        @NotNull
        public final w copy(@NotNull q8.e topic, @NotNull Map<String, e.b> namespaces) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            return new w(topic, namespaces);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof w)) {
                return false;
            }
            w wVar = (w) obj;
            return Intrinsics.areEqual(this.f21021a, wVar.f21021a) && Intrinsics.areEqual(this.f21022b, wVar.f21022b);
        }

        @NotNull
        public final Map<String, e.b> getNamespaces() {
            return this.f21022b;
        }

        @NotNull
        public final q8.e getTopic() {
            return this.f21021a;
        }

        public int hashCode() {
            return (this.f21021a.hashCode() * 31) + this.f21022b.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionUpdateNamespaces(topic=" + this.f21021a + ", namespaces=" + this.f21022b + ")";
        }
    }

    public static abstract class x extends EngineDO implements EngineEvent {

        public static final class a extends x {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21023a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull String errorMessage) {
                super(null);
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                this.f21023a = errorMessage;
            }

            public static /* synthetic */ a copy$default(a aVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = aVar.f21023a;
                }
                return aVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f21023a;
            }

            @NotNull
            public final a copy(@NotNull String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                return new a(errorMessage);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f21023a, ((a) obj).f21023a);
            }

            @NotNull
            public final String getErrorMessage() {
                return this.f21023a;
            }

            public int hashCode() {
                return this.f21023a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(errorMessage=" + this.f21023a + ")";
            }
        }

        public static final class b extends x {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final q8.e f21024a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Map f21025b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull q8.e topic, @NotNull Map<String, e.b> namespaces) {
                super(null);
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(namespaces, "namespaces");
                this.f21024a = topic;
                this.f21025b = namespaces;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ b copy$default(b bVar, q8.e eVar, Map map, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    eVar = bVar.f21024a;
                }
                if ((i10 & 2) != 0) {
                    map = bVar.f21025b;
                }
                return bVar.copy(eVar, map);
            }

            @NotNull
            public final q8.e component1() {
                return this.f21024a;
            }

            @NotNull
            public final Map<String, e.b> component2() {
                return this.f21025b;
            }

            @NotNull
            public final b copy(@NotNull q8.e topic, @NotNull Map<String, e.b> namespaces) {
                Intrinsics.checkNotNullParameter(topic, "topic");
                Intrinsics.checkNotNullParameter(namespaces, "namespaces");
                return new b(topic, namespaces);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f21024a, bVar.f21024a) && Intrinsics.areEqual(this.f21025b, bVar.f21025b);
            }

            @NotNull
            public final Map<String, e.b> getNamespaces() {
                return this.f21025b;
            }

            @NotNull
            public final q8.e getTopic() {
                return this.f21024a;
            }

            public int hashCode() {
                return (this.f21024a.hashCode() * 31) + this.f21025b.hashCode();
            }

            @NotNull
            public String toString() {
                return "Result(topic=" + this.f21024a + ", namespaces=" + this.f21025b + ")";
            }
        }

        public /* synthetic */ x(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public x() {
            super(null);
        }
    }

    public static abstract class y extends EngineDO implements EngineEvent {

        public static final class a extends y {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f21026a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull String errorMessage) {
                super(null);
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                this.f21026a = errorMessage;
            }

            public static /* synthetic */ a copy$default(a aVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = aVar.f21026a;
                }
                return aVar.copy(str);
            }

            @NotNull
            public final String component1() {
                return this.f21026a;
            }

            @NotNull
            public final a copy(@NotNull String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                return new a(errorMessage);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f21026a, ((a) obj).f21026a);
            }

            @NotNull
            public final String getErrorMessage() {
                return this.f21026a;
            }

            public int hashCode() {
                return this.f21026a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(errorMessage=" + this.f21026a + ")";
            }
        }

        public static final class b extends y {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final j f21027a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull j settledSession) {
                super(null);
                Intrinsics.checkNotNullParameter(settledSession, "settledSession");
                this.f21027a = settledSession;
            }

            public static /* synthetic */ b copy$default(b bVar, j jVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    jVar = bVar.f21027a;
                }
                return bVar.copy(jVar);
            }

            @NotNull
            public final j component1() {
                return this.f21027a;
            }

            @NotNull
            public final b copy(@NotNull j settledSession) {
                Intrinsics.checkNotNullParameter(settledSession, "settledSession");
                return new b(settledSession);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f21027a, ((b) obj).f21027a);
            }

            @NotNull
            public final j getSettledSession() {
                return this.f21027a;
            }

            public int hashCode() {
                return this.f21027a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Result(settledSession=" + this.f21027a + ")";
            }
        }

        public /* synthetic */ y(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public y() {
            super(null);
        }
    }

    public static final class z extends EngineDO {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f21028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f21029b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Validation f21030c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f21031d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Boolean f21032e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(long j10, @NotNull String origin, @NotNull Validation validation, @NotNull String verifyUrl, Boolean bool) {
            super(null);
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(validation, "validation");
            Intrinsics.checkNotNullParameter(verifyUrl, "verifyUrl");
            this.f21028a = j10;
            this.f21029b = origin;
            this.f21030c = validation;
            this.f21031d = verifyUrl;
            this.f21032e = bool;
        }

        public static /* synthetic */ z copy$default(z zVar, long j10, String str, Validation validation, String str2, Boolean bool, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = zVar.f21028a;
            }
            long j11 = j10;
            if ((i10 & 2) != 0) {
                str = zVar.f21029b;
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                validation = zVar.f21030c;
            }
            Validation validation2 = validation;
            if ((i10 & 8) != 0) {
                str2 = zVar.f21031d;
            }
            String str4 = str2;
            if ((i10 & 16) != 0) {
                bool = zVar.f21032e;
            }
            return zVar.copy(j11, str3, validation2, str4, bool);
        }

        public final long component1() {
            return this.f21028a;
        }

        @NotNull
        public final String component2() {
            return this.f21029b;
        }

        @NotNull
        public final Validation component3() {
            return this.f21030c;
        }

        @NotNull
        public final String component4() {
            return this.f21031d;
        }

        public final Boolean component5() {
            return this.f21032e;
        }

        @NotNull
        public final z copy(long j10, @NotNull String origin, @NotNull Validation validation, @NotNull String verifyUrl, Boolean bool) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(validation, "validation");
            Intrinsics.checkNotNullParameter(verifyUrl, "verifyUrl");
            return new z(j10, origin, validation, verifyUrl, bool);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof z)) {
                return false;
            }
            z zVar = (z) obj;
            return this.f21028a == zVar.f21028a && Intrinsics.areEqual(this.f21029b, zVar.f21029b) && this.f21030c == zVar.f21030c && Intrinsics.areEqual(this.f21031d, zVar.f21031d) && Intrinsics.areEqual(this.f21032e, zVar.f21032e);
        }

        public final long getId() {
            return this.f21028a;
        }

        @NotNull
        public final String getOrigin() {
            return this.f21029b;
        }

        @NotNull
        public final Validation getValidation() {
            return this.f21030c;
        }

        @NotNull
        public final String getVerifyUrl() {
            return this.f21031d;
        }

        public int hashCode() {
            int iA = ((((((a2.k.a(this.f21028a) * 31) + this.f21029b.hashCode()) * 31) + this.f21030c.hashCode()) * 31) + this.f21031d.hashCode()) * 31;
            Boolean bool = this.f21032e;
            return iA + (bool == null ? 0 : bool.hashCode());
        }

        public final Boolean isScam() {
            return this.f21032e;
        }

        @NotNull
        public String toString() {
            return "VerifyContext(id=" + this.f21028a + ", origin=" + this.f21029b + ", validation=" + this.f21030c + ", verifyUrl=" + this.f21031d + ", isScam=" + this.f21032e + ")";
        }
    }

    public /* synthetic */ EngineDO(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public EngineDO() {
    }
}
