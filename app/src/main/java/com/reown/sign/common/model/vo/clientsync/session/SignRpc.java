package com.reown.sign.common.model.vo.clientsync.session;

import a2.k;
import com.reown.android.internal.common.model.type.JsonRpcClientSync;
import com.reown.sign.common.model.vo.clientsync.session.params.SignParams;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v9.a;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SignRpc implements JsonRpcClientSync {

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011¨\u0006("}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionAuthenticate;", "Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc;", "", "id", "", "jsonrpc", "method", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionAuthenticateParams;", "params", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionAuthenticateParams;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionAuthenticateParams;", "copy", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionAuthenticateParams;)Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionAuthenticate;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "getMethod", "d", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionAuthenticateParams;", "getParams", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SessionAuthenticate extends SignRpc {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        public final String jsonrpc;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        public final String method;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        public final SignParams.SessionAuthenticateParams params;

        public /* synthetic */ SessionAuthenticate(long j10, String str, String str2, SignParams.SessionAuthenticateParams sessionAuthenticateParams, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? a.generateId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? "wc_sessionAuthenticate" : str2, sessionAuthenticateParams);
        }

        public static /* synthetic */ SessionAuthenticate copy$default(SessionAuthenticate sessionAuthenticate, long j10, String str, String str2, SignParams.SessionAuthenticateParams sessionAuthenticateParams, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = sessionAuthenticate.id;
            }
            long j11 = j10;
            if ((i10 & 2) != 0) {
                str = sessionAuthenticate.jsonrpc;
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                str2 = sessionAuthenticate.method;
            }
            String str4 = str2;
            if ((i10 & 8) != 0) {
                sessionAuthenticateParams = sessionAuthenticate.params;
            }
            return sessionAuthenticate.copy(j11, str3, str4, sessionAuthenticateParams);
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
        public final SignParams.SessionAuthenticateParams getParams() {
            return this.params;
        }

        @NotNull
        public final SessionAuthenticate copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.SessionAuthenticateParams params) {
            Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            return new SessionAuthenticate(id2, jsonrpc, method, params);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionAuthenticate)) {
                return false;
            }
            SessionAuthenticate sessionAuthenticate = (SessionAuthenticate) other;
            return this.id == sessionAuthenticate.id && Intrinsics.areEqual(this.jsonrpc, sessionAuthenticate.jsonrpc) && Intrinsics.areEqual(this.method, sessionAuthenticate.method) && Intrinsics.areEqual(this.params, sessionAuthenticate.params);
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
            return "SessionAuthenticate(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
        }

        @Override // com.reown.android.internal.common.model.type.JsonRpcClientSync
        @NotNull
        public SignParams.SessionAuthenticateParams getParams() {
            return this.params;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionAuthenticate(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.SessionAuthenticateParams params) {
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
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011¨\u0006("}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionDelete;", "Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc;", "", "id", "", "jsonrpc", "method", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$DeleteParams;", "params", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$DeleteParams;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$DeleteParams;", "copy", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$DeleteParams;)Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionDelete;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "getMethod", "d", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$DeleteParams;", "getParams", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SessionDelete extends SignRpc {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        public final String jsonrpc;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        public final String method;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        public final SignParams.DeleteParams params;

        public /* synthetic */ SessionDelete(long j10, String str, String str2, SignParams.DeleteParams deleteParams, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? a.generateId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? "wc_sessionDelete" : str2, deleteParams);
        }

        public static /* synthetic */ SessionDelete copy$default(SessionDelete sessionDelete, long j10, String str, String str2, SignParams.DeleteParams deleteParams, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = sessionDelete.id;
            }
            long j11 = j10;
            if ((i10 & 2) != 0) {
                str = sessionDelete.jsonrpc;
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                str2 = sessionDelete.method;
            }
            String str4 = str2;
            if ((i10 & 8) != 0) {
                deleteParams = sessionDelete.params;
            }
            return sessionDelete.copy(j11, str3, str4, deleteParams);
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
        public final SignParams.DeleteParams getParams() {
            return this.params;
        }

        @NotNull
        public final SessionDelete copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.DeleteParams params) {
            Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            return new SessionDelete(id2, jsonrpc, method, params);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionDelete)) {
                return false;
            }
            SessionDelete sessionDelete = (SessionDelete) other;
            return this.id == sessionDelete.id && Intrinsics.areEqual(this.jsonrpc, sessionDelete.jsonrpc) && Intrinsics.areEqual(this.method, sessionDelete.method) && Intrinsics.areEqual(this.params, sessionDelete.params);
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
            return "SessionDelete(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
        }

        @Override // com.reown.android.internal.common.model.type.JsonRpcClientSync
        @NotNull
        public SignParams.DeleteParams getParams() {
            return this.params;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionDelete(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.DeleteParams params) {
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
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011¨\u0006("}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionEvent;", "Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc;", "", "id", "", "jsonrpc", "method", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$EventParams;", "params", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$EventParams;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$EventParams;", "copy", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$EventParams;)Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionEvent;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "getMethod", "d", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$EventParams;", "getParams", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SessionEvent extends SignRpc {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        public final String jsonrpc;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        public final String method;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        public final SignParams.EventParams params;

        public /* synthetic */ SessionEvent(long j10, String str, String str2, SignParams.EventParams eventParams, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? a.generateId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? "wc_sessionEvent" : str2, eventParams);
        }

        public static /* synthetic */ SessionEvent copy$default(SessionEvent sessionEvent, long j10, String str, String str2, SignParams.EventParams eventParams, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = sessionEvent.id;
            }
            long j11 = j10;
            if ((i10 & 2) != 0) {
                str = sessionEvent.jsonrpc;
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                str2 = sessionEvent.method;
            }
            String str4 = str2;
            if ((i10 & 8) != 0) {
                eventParams = sessionEvent.params;
            }
            return sessionEvent.copy(j11, str3, str4, eventParams);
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
        public final SignParams.EventParams getParams() {
            return this.params;
        }

        @NotNull
        public final SessionEvent copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.EventParams params) {
            Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            return new SessionEvent(id2, jsonrpc, method, params);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionEvent)) {
                return false;
            }
            SessionEvent sessionEvent = (SessionEvent) other;
            return this.id == sessionEvent.id && Intrinsics.areEqual(this.jsonrpc, sessionEvent.jsonrpc) && Intrinsics.areEqual(this.method, sessionEvent.method) && Intrinsics.areEqual(this.params, sessionEvent.params);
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
            return "SessionEvent(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
        }

        @Override // com.reown.android.internal.common.model.type.JsonRpcClientSync
        @NotNull
        public SignParams.EventParams getParams() {
            return this.params;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionEvent(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.EventParams params) {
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
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011¨\u0006("}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionExtend;", "Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc;", "", "id", "", "jsonrpc", "method", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$ExtendParams;", "params", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$ExtendParams;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$ExtendParams;", "copy", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$ExtendParams;)Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionExtend;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "getMethod", "d", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$ExtendParams;", "getParams", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SessionExtend extends SignRpc {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        public final String jsonrpc;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        public final String method;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        public final SignParams.ExtendParams params;

        public /* synthetic */ SessionExtend(long j10, String str, String str2, SignParams.ExtendParams extendParams, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? a.generateId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? "wc_sessionExtend" : str2, extendParams);
        }

        public static /* synthetic */ SessionExtend copy$default(SessionExtend sessionExtend, long j10, String str, String str2, SignParams.ExtendParams extendParams, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = sessionExtend.id;
            }
            long j11 = j10;
            if ((i10 & 2) != 0) {
                str = sessionExtend.jsonrpc;
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                str2 = sessionExtend.method;
            }
            String str4 = str2;
            if ((i10 & 8) != 0) {
                extendParams = sessionExtend.params;
            }
            return sessionExtend.copy(j11, str3, str4, extendParams);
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
        public final SignParams.ExtendParams getParams() {
            return this.params;
        }

        @NotNull
        public final SessionExtend copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.ExtendParams params) {
            Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            return new SessionExtend(id2, jsonrpc, method, params);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionExtend)) {
                return false;
            }
            SessionExtend sessionExtend = (SessionExtend) other;
            return this.id == sessionExtend.id && Intrinsics.areEqual(this.jsonrpc, sessionExtend.jsonrpc) && Intrinsics.areEqual(this.method, sessionExtend.method) && Intrinsics.areEqual(this.params, sessionExtend.params);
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
            return "SessionExtend(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
        }

        @Override // com.reown.android.internal.common.model.type.JsonRpcClientSync
        @NotNull
        public SignParams.ExtendParams getParams() {
            return this.params;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionExtend(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.ExtendParams params) {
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
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011¨\u0006("}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionPing;", "Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc;", "", "id", "", "jsonrpc", "method", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$a;", "params", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$a;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$a;", "copy", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$a;)Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionPing;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "getMethod", "d", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$a;", "getParams", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SessionPing extends SignRpc {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        public final String jsonrpc;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        public final String method;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        public final SignParams.a params;

        public /* synthetic */ SessionPing(long j10, String str, String str2, SignParams.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? a.generateId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? "wc_sessionPing" : str2, aVar);
        }

        public static /* synthetic */ SessionPing copy$default(SessionPing sessionPing, long j10, String str, String str2, SignParams.a aVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = sessionPing.id;
            }
            long j11 = j10;
            if ((i10 & 2) != 0) {
                str = sessionPing.jsonrpc;
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                str2 = sessionPing.method;
            }
            String str4 = str2;
            if ((i10 & 8) != 0) {
                aVar = sessionPing.params;
            }
            return sessionPing.copy(j11, str3, str4, aVar);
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
        public final SignParams.a getParams() {
            return this.params;
        }

        @NotNull
        public final SessionPing copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.a params) {
            Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            return new SessionPing(id2, jsonrpc, method, params);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionPing)) {
                return false;
            }
            SessionPing sessionPing = (SessionPing) other;
            return this.id == sessionPing.id && Intrinsics.areEqual(this.jsonrpc, sessionPing.jsonrpc) && Intrinsics.areEqual(this.method, sessionPing.method) && Intrinsics.areEqual(this.params, sessionPing.params);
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
            return "SessionPing(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
        }

        @Override // com.reown.android.internal.common.model.type.JsonRpcClientSync
        @NotNull
        public SignParams.a getParams() {
            return this.params;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionPing(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.a params) {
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
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011¨\u0006("}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionPropose;", "Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc;", "", "id", "", "jsonrpc", "method", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionProposeParams;", "params", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionProposeParams;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionProposeParams;", "copy", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionProposeParams;)Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionPropose;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "getMethod", "d", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionProposeParams;", "getParams", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SessionPropose extends SignRpc {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        public final String jsonrpc;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        public final String method;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        public final SignParams.SessionProposeParams params;

        public /* synthetic */ SessionPropose(long j10, String str, String str2, SignParams.SessionProposeParams sessionProposeParams, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? a.generateId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? "wc_sessionPropose" : str2, sessionProposeParams);
        }

        public static /* synthetic */ SessionPropose copy$default(SessionPropose sessionPropose, long j10, String str, String str2, SignParams.SessionProposeParams sessionProposeParams, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = sessionPropose.id;
            }
            long j11 = j10;
            if ((i10 & 2) != 0) {
                str = sessionPropose.jsonrpc;
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                str2 = sessionPropose.method;
            }
            String str4 = str2;
            if ((i10 & 8) != 0) {
                sessionProposeParams = sessionPropose.params;
            }
            return sessionPropose.copy(j11, str3, str4, sessionProposeParams);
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
        public final SignParams.SessionProposeParams getParams() {
            return this.params;
        }

        @NotNull
        public final SessionPropose copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.SessionProposeParams params) {
            Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            return new SessionPropose(id2, jsonrpc, method, params);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionPropose)) {
                return false;
            }
            SessionPropose sessionPropose = (SessionPropose) other;
            return this.id == sessionPropose.id && Intrinsics.areEqual(this.jsonrpc, sessionPropose.jsonrpc) && Intrinsics.areEqual(this.method, sessionPropose.method) && Intrinsics.areEqual(this.params, sessionPropose.params);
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
            return "SessionPropose(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
        }

        @Override // com.reown.android.internal.common.model.type.JsonRpcClientSync
        @NotNull
        public SignParams.SessionProposeParams getParams() {
            return this.params;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionPropose(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.SessionProposeParams params) {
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
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011R\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010\u000eR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010\u000e¨\u0006."}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionRequest;", "Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc;", "", "id", "", "jsonrpc", "method", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionRequestParams;", "params", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionRequestParams;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionRequestParams;", "copy", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionRequestParams;)Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionRequest;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "getMethod", "d", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionRequestParams;", "getParams", "e", "getRpcMethod", "rpcMethod", "f", "getRpcParams", "rpcParams", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SessionRequest extends SignRpc {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        public final String jsonrpc;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        public final String method;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        public final SignParams.SessionRequestParams params;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public final String rpcMethod;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public final String rpcParams;

        public /* synthetic */ SessionRequest(long j10, String str, String str2, SignParams.SessionRequestParams sessionRequestParams, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? a.generateId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? "wc_sessionRequest" : str2, sessionRequestParams);
        }

        public static /* synthetic */ SessionRequest copy$default(SessionRequest sessionRequest, long j10, String str, String str2, SignParams.SessionRequestParams sessionRequestParams, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = sessionRequest.id;
            }
            long j11 = j10;
            if ((i10 & 2) != 0) {
                str = sessionRequest.jsonrpc;
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                str2 = sessionRequest.method;
            }
            String str4 = str2;
            if ((i10 & 8) != 0) {
                sessionRequestParams = sessionRequest.params;
            }
            return sessionRequest.copy(j11, str3, str4, sessionRequestParams);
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
        public final SignParams.SessionRequestParams getParams() {
            return this.params;
        }

        @NotNull
        public final SessionRequest copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.SessionRequestParams params) {
            Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            return new SessionRequest(id2, jsonrpc, method, params);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionRequest)) {
                return false;
            }
            SessionRequest sessionRequest = (SessionRequest) other;
            return this.id == sessionRequest.id && Intrinsics.areEqual(this.jsonrpc, sessionRequest.jsonrpc) && Intrinsics.areEqual(this.method, sessionRequest.method) && Intrinsics.areEqual(this.params, sessionRequest.params);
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

        @NotNull
        public final String getRpcMethod() {
            return this.rpcMethod;
        }

        @NotNull
        public final String getRpcParams() {
            return this.rpcParams;
        }

        public int hashCode() {
            return (((((k.a(this.id) * 31) + this.jsonrpc.hashCode()) * 31) + this.method.hashCode()) * 31) + this.params.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionRequest(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
        }

        @Override // com.reown.android.internal.common.model.type.JsonRpcClientSync
        @NotNull
        public SignParams.SessionRequestParams getParams() {
            return this.params;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionRequest(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.SessionRequestParams params) {
            super(null);
            Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            this.id = j10;
            this.jsonrpc = jsonrpc;
            this.method = method;
            this.params = params;
            this.rpcMethod = getParams().getRequest().getMethod();
            this.rpcParams = getParams().getRequest().getParams();
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011¨\u0006("}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionSettle;", "Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc;", "", "id", "", "jsonrpc", "method", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionSettleParams;", "params", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionSettleParams;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionSettleParams;", "copy", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionSettleParams;)Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionSettle;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "getMethod", "d", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$SessionSettleParams;", "getParams", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SessionSettle extends SignRpc {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        public final String jsonrpc;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        public final String method;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        public final SignParams.SessionSettleParams params;

        public /* synthetic */ SessionSettle(long j10, String str, String str2, SignParams.SessionSettleParams sessionSettleParams, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? a.generateId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? "wc_sessionSettle" : str2, sessionSettleParams);
        }

        public static /* synthetic */ SessionSettle copy$default(SessionSettle sessionSettle, long j10, String str, String str2, SignParams.SessionSettleParams sessionSettleParams, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = sessionSettle.id;
            }
            long j11 = j10;
            if ((i10 & 2) != 0) {
                str = sessionSettle.jsonrpc;
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                str2 = sessionSettle.method;
            }
            String str4 = str2;
            if ((i10 & 8) != 0) {
                sessionSettleParams = sessionSettle.params;
            }
            return sessionSettle.copy(j11, str3, str4, sessionSettleParams);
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
        public final SignParams.SessionSettleParams getParams() {
            return this.params;
        }

        @NotNull
        public final SessionSettle copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.SessionSettleParams params) {
            Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            return new SessionSettle(id2, jsonrpc, method, params);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionSettle)) {
                return false;
            }
            SessionSettle sessionSettle = (SessionSettle) other;
            return this.id == sessionSettle.id && Intrinsics.areEqual(this.jsonrpc, sessionSettle.jsonrpc) && Intrinsics.areEqual(this.method, sessionSettle.method) && Intrinsics.areEqual(this.params, sessionSettle.params);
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
            return "SessionSettle(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
        }

        @Override // com.reown.android.internal.common.model.type.JsonRpcClientSync
        @NotNull
        public SignParams.SessionSettleParams getParams() {
            return this.params;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionSettle(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.SessionSettleParams params) {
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
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011¨\u0006("}, d2 = {"Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionUpdate;", "Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc;", "", "id", "", "jsonrpc", "method", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$UpdateNamespacesParams;", "params", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$UpdateNamespacesParams;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$UpdateNamespacesParams;", "copy", "(JLjava/lang/String;Ljava/lang/String;Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$UpdateNamespacesParams;)Lcom/reown/sign/common/model/vo/clientsync/session/SignRpc$SessionUpdate;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getJsonrpc", "c", "getMethod", "d", "Lcom/reown/sign/common/model/vo/clientsync/session/params/SignParams$UpdateNamespacesParams;", "getParams", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SessionUpdate extends SignRpc {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        public final String jsonrpc;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        public final String method;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        public final SignParams.UpdateNamespacesParams params;

        public /* synthetic */ SessionUpdate(long j10, String str, String str2, SignParams.UpdateNamespacesParams updateNamespacesParams, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? a.generateId() : j10, (i10 & 2) != 0 ? "2.0" : str, (i10 & 4) != 0 ? "wc_sessionUpdate" : str2, updateNamespacesParams);
        }

        public static /* synthetic */ SessionUpdate copy$default(SessionUpdate sessionUpdate, long j10, String str, String str2, SignParams.UpdateNamespacesParams updateNamespacesParams, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = sessionUpdate.id;
            }
            long j11 = j10;
            if ((i10 & 2) != 0) {
                str = sessionUpdate.jsonrpc;
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                str2 = sessionUpdate.method;
            }
            String str4 = str2;
            if ((i10 & 8) != 0) {
                updateNamespacesParams = sessionUpdate.params;
            }
            return sessionUpdate.copy(j11, str3, str4, updateNamespacesParams);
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
        public final SignParams.UpdateNamespacesParams getParams() {
            return this.params;
        }

        @NotNull
        public final SessionUpdate copy(@Json(name = "id") long id2, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.UpdateNamespacesParams params) {
            Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            return new SessionUpdate(id2, jsonrpc, method, params);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionUpdate)) {
                return false;
            }
            SessionUpdate sessionUpdate = (SessionUpdate) other;
            return this.id == sessionUpdate.id && Intrinsics.areEqual(this.jsonrpc, sessionUpdate.jsonrpc) && Intrinsics.areEqual(this.method, sessionUpdate.method) && Intrinsics.areEqual(this.params, sessionUpdate.params);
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
            return "SessionUpdate(id=" + this.id + ", jsonrpc=" + this.jsonrpc + ", method=" + this.method + ", params=" + this.params + ")";
        }

        @Override // com.reown.android.internal.common.model.type.JsonRpcClientSync
        @NotNull
        public SignParams.UpdateNamespacesParams getParams() {
            return this.params;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionUpdate(@Json(name = "id") long j10, @Json(name = "jsonrpc") @NotNull String jsonrpc, @Json(name = "method") @NotNull String method, @Json(name = "params") @NotNull SignParams.UpdateNamespacesParams params) {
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

    public /* synthetic */ SignRpc(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public SignRpc() {
    }
}
