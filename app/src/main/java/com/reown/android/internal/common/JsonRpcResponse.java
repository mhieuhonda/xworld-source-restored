package com.reown.android.internal.common;

import a2.k;
import com.reown.android.internal.common.model.type.SerializableJsonRpc;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.ok.android.sdk.d;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lcom/reown/android/internal/common/JsonRpcResponse;", "Lcom/reown/android/internal/common/model/type/SerializableJsonRpc;", "<init>", "()V", "id", "", "getId", "()J", "JsonRpcResult", "JsonRpcError", "Error", "Lcom/reown/android/internal/common/JsonRpcResponse$JsonRpcError;", "Lcom/reown/android/internal/common/JsonRpcResponse$JsonRpcResult;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class JsonRpcResponse implements SerializableJsonRpc {

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/reown/android/internal/common/JsonRpcResponse$Error;", "", d.PARAM_CODE, "", "message", "", "<init>", "(ILjava/lang/String;)V", "getCode", "()I", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Error {
        private final int code;

        @NotNull
        private final String message;

        public Error(int i10, @NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.code = i10;
            this.message = message;
        }

        public static /* synthetic */ Error copy$default(Error error, int i10, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = error.code;
            }
            if ((i11 & 2) != 0) {
                str = error.message;
            }
            return error.copy(i10, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final Error copy(int code, @NotNull String message) {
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

        public final int getCode() {
            return this.code;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return (this.code * 31) + this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(code=" + this.code + ", message=" + this.message + ")";
        }
    }

    public /* synthetic */ JsonRpcResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract long getId();

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/reown/android/internal/common/JsonRpcResponse$JsonRpcError;", "Lcom/reown/android/internal/common/JsonRpcResponse;", "id", "", "jsonrpc", "", "error", "Lcom/reown/android/internal/common/JsonRpcResponse$Error;", "<init>", "(JLjava/lang/String;Lcom/reown/android/internal/common/JsonRpcResponse$Error;)V", "getId", "()J", "getJsonrpc", "()Ljava/lang/String;", "getError", "()Lcom/reown/android/internal/common/JsonRpcResponse$Error;", "errorMessage", "getErrorMessage", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class JsonRpcError extends JsonRpcResponse {

        @NotNull
        private final Error error;

        @NotNull
        private final String errorMessage;
        private final long id;

        @NotNull
        private final String jsonrpc;

        public /* synthetic */ JsonRpcError(long j10, String str, Error error, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, (i10 & 2) != 0 ? "2.0" : str, error);
        }

        public static /* synthetic */ JsonRpcError copy$default(JsonRpcError jsonRpcError, long j10, String str, Error error, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = jsonRpcError.id;
            }
            if ((i10 & 2) != 0) {
                str = jsonRpcError.jsonrpc;
            }
            if ((i10 & 4) != 0) {
                error = jsonRpcError.error;
            }
            return jsonRpcError.copy(j10, str, error);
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
        public final Error getError() {
            return this.error;
        }

        @NotNull
        public final JsonRpcError copy(long id2, @NotNull String jsonrpc, @NotNull Error error) {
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
        public final Error getError() {
            return this.error;
        }

        @NotNull
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @Override // com.reown.android.internal.common.JsonRpcResponse
        public long getId() {
            return this.id;
        }

        @NotNull
        public final String getJsonrpc() {
            return this.jsonrpc;
        }

        public int hashCode() {
            return (((k.a(this.id) * 31) + this.jsonrpc.hashCode()) * 31) + this.error.hashCode();
        }

        @NotNull
        public String toString() {
            return "JsonRpcError(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", error=" + this.error + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JsonRpcError(long j10, @NotNull String jsonrpc, @NotNull Error error) {
            super(null);
            Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
            Intrinsics.checkNotNullParameter(error, "error");
            this.id = j10;
            this.jsonrpc = jsonrpc;
            this.error = error;
            this.errorMessage = error.getMessage() + " : code: " + error.getCode();
        }
    }

    @JsonClass(generateAdapter = false)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/reown/android/internal/common/JsonRpcResponse$JsonRpcResult;", "Lcom/reown/android/internal/common/JsonRpcResponse;", "id", "", "jsonrpc", "", "result", "", "<init>", "(JLjava/lang/String;Ljava/lang/Object;)V", "getId", "()J", "getJsonrpc", "()Ljava/lang/String;", "getResult", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class JsonRpcResult extends JsonRpcResponse {
        private final long id;

        @NotNull
        private final String jsonrpc;
        private final Object result;

        public /* synthetic */ JsonRpcResult(long j10, String str, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, (i10 & 2) != 0 ? "2.0" : str, obj);
        }

        public static /* synthetic */ JsonRpcResult copy$default(JsonRpcResult jsonRpcResult, long j10, String str, Object obj, int i10, Object obj2) {
            if ((i10 & 1) != 0) {
                j10 = jsonRpcResult.id;
            }
            if ((i10 & 2) != 0) {
                str = jsonRpcResult.jsonrpc;
            }
            if ((i10 & 4) != 0) {
                obj = jsonRpcResult.result;
            }
            return jsonRpcResult.copy(j10, str, obj);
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
        public final Object getResult() {
            return this.result;
        }

        @NotNull
        public final JsonRpcResult copy(long id2, @NotNull String jsonrpc, Object result) {
            Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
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

        @Override // com.reown.android.internal.common.JsonRpcResponse
        public long getId() {
            return this.id;
        }

        @NotNull
        public final String getJsonrpc() {
            return this.jsonrpc;
        }

        public final Object getResult() {
            return this.result;
        }

        public int hashCode() {
            int iA = ((k.a(this.id) * 31) + this.jsonrpc.hashCode()) * 31;
            Object obj = this.result;
            return iA + (obj == null ? 0 : obj.hashCode());
        }

        @NotNull
        public String toString() {
            return "JsonRpcResult(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", result=" + this.result + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JsonRpcResult(long j10, @NotNull String jsonrpc, Object obj) {
            super(null);
            Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
            this.id = j10;
            this.jsonrpc = jsonrpc;
            this.result = obj;
        }
    }

    private JsonRpcResponse() {
    }
}
