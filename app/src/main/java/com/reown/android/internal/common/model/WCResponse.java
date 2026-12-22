package com.reown.android.internal.common.model;

import com.reown.android.internal.common.JsonRpcResponse;
import com.reown.android.internal.common.model.type.ClientParams;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.e;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013¨\u0006&"}, d2 = {"Lcom/reown/android/internal/common/model/WCResponse;", "", "Lq8/e;", PushMessagingService.KEY_TOPIC, "", "method", "Lcom/reown/android/internal/common/JsonRpcResponse;", "response", "Lcom/reown/android/internal/common/model/type/ClientParams;", "params", "<init>", "(Lq8/e;Ljava/lang/String;Lcom/reown/android/internal/common/JsonRpcResponse;Lcom/reown/android/internal/common/model/type/ClientParams;)V", "component1", "()Lq8/e;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/reown/android/internal/common/JsonRpcResponse;", "component4", "()Lcom/reown/android/internal/common/model/type/ClientParams;", "copy", "(Lq8/e;Ljava/lang/String;Lcom/reown/android/internal/common/JsonRpcResponse;Lcom/reown/android/internal/common/model/type/ClientParams;)Lcom/reown/android/internal/common/model/WCResponse;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lq8/e;", "getTopic", "Ljava/lang/String;", "getMethod", "Lcom/reown/android/internal/common/JsonRpcResponse;", "getResponse", "Lcom/reown/android/internal/common/model/type/ClientParams;", "getParams", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WCResponse {

    @NotNull
    private final String method;

    @NotNull
    private final ClientParams params;

    @NotNull
    private final JsonRpcResponse response;

    @NotNull
    private final e topic;

    public WCResponse(@NotNull e topic, @NotNull String method, @NotNull JsonRpcResponse response, @NotNull ClientParams params) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(params, "params");
        this.topic = topic;
        this.method = method;
        this.response = response;
        this.params = params;
    }

    public static /* synthetic */ WCResponse copy$default(WCResponse wCResponse, e eVar, String str, JsonRpcResponse jsonRpcResponse, ClientParams clientParams, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = wCResponse.topic;
        }
        if ((i10 & 2) != 0) {
            str = wCResponse.method;
        }
        if ((i10 & 4) != 0) {
            jsonRpcResponse = wCResponse.response;
        }
        if ((i10 & 8) != 0) {
            clientParams = wCResponse.params;
        }
        return wCResponse.copy(eVar, str, jsonRpcResponse, clientParams);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final e getTopic() {
        return this.topic;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonRpcResponse getResponse() {
        return this.response;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ClientParams getParams() {
        return this.params;
    }

    @NotNull
    public final WCResponse copy(@NotNull e topic, @NotNull String method, @NotNull JsonRpcResponse response, @NotNull ClientParams params) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(params, "params");
        return new WCResponse(topic, method, response, params);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WCResponse)) {
            return false;
        }
        WCResponse wCResponse = (WCResponse) other;
        return Intrinsics.areEqual(this.topic, wCResponse.topic) && Intrinsics.areEqual(this.method, wCResponse.method) && Intrinsics.areEqual(this.response, wCResponse.response) && Intrinsics.areEqual(this.params, wCResponse.params);
    }

    @NotNull
    public final String getMethod() {
        return this.method;
    }

    @NotNull
    public final ClientParams getParams() {
        return this.params;
    }

    @NotNull
    public final JsonRpcResponse getResponse() {
        return this.response;
    }

    @NotNull
    public final e getTopic() {
        return this.topic;
    }

    public int hashCode() {
        return (((((this.topic.hashCode() * 31) + this.method.hashCode()) * 31) + this.response.hashCode()) * 31) + this.params.hashCode();
    }

    @NotNull
    public String toString() {
        return "WCResponse(topic=" + this.topic + ", method=" + this.method + ", response=" + this.response + ", params=" + this.params + ")";
    }
}
