package com.reown.android.internal.common.json_rpc.model;

import a2.k;
import com.reown.android.internal.common.model.TransportType;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/reown/android/internal/common/json_rpc/model/JsonRpcHistoryRecord;", "", "id", "", PushMessagingService.KEY_TOPIC, "", "method", PushMessagingService.KEY_BODY, "response", "transportType", "Lcom/reown/android/internal/common/model/TransportType;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/model/TransportType;)V", "getId", "()J", "getTopic", "()Ljava/lang/String;", "getMethod", "getBody", "getResponse", "getTransportType", "()Lcom/reown/android/internal/common/model/TransportType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class JsonRpcHistoryRecord {

    @NotNull
    private final String body;
    private final long id;

    @NotNull
    private final String method;
    private final String response;

    @NotNull
    private final String topic;
    private final TransportType transportType;

    public JsonRpcHistoryRecord(long j10, @NotNull String topic, @NotNull String method, @NotNull String body, String str, TransportType transportType) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(body, "body");
        this.id = j10;
        this.topic = topic;
        this.method = method;
        this.body = body;
        this.response = str;
        this.transportType = transportType;
    }

    public static /* synthetic */ JsonRpcHistoryRecord copy$default(JsonRpcHistoryRecord jsonRpcHistoryRecord, long j10, String str, String str2, String str3, String str4, TransportType transportType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = jsonRpcHistoryRecord.id;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            str = jsonRpcHistoryRecord.topic;
        }
        String str5 = str;
        if ((i10 & 4) != 0) {
            str2 = jsonRpcHistoryRecord.method;
        }
        String str6 = str2;
        if ((i10 & 8) != 0) {
            str3 = jsonRpcHistoryRecord.body;
        }
        String str7 = str3;
        if ((i10 & 16) != 0) {
            str4 = jsonRpcHistoryRecord.response;
        }
        String str8 = str4;
        if ((i10 & 32) != 0) {
            transportType = jsonRpcHistoryRecord.transportType;
        }
        return jsonRpcHistoryRecord.copy(j11, str5, str6, str7, str8, transportType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TransportType getTransportType() {
        return this.transportType;
    }

    @NotNull
    public final JsonRpcHistoryRecord copy(long id2, @NotNull String topic, @NotNull String method, @NotNull String body, String response, TransportType transportType) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(body, "body");
        return new JsonRpcHistoryRecord(id2, topic, method, body, response, transportType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JsonRpcHistoryRecord)) {
            return false;
        }
        JsonRpcHistoryRecord jsonRpcHistoryRecord = (JsonRpcHistoryRecord) other;
        return this.id == jsonRpcHistoryRecord.id && Intrinsics.areEqual(this.topic, jsonRpcHistoryRecord.topic) && Intrinsics.areEqual(this.method, jsonRpcHistoryRecord.method) && Intrinsics.areEqual(this.body, jsonRpcHistoryRecord.body) && Intrinsics.areEqual(this.response, jsonRpcHistoryRecord.response) && this.transportType == jsonRpcHistoryRecord.transportType;
    }

    @NotNull
    public final String getBody() {
        return this.body;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getMethod() {
        return this.method;
    }

    public final String getResponse() {
        return this.response;
    }

    @NotNull
    public final String getTopic() {
        return this.topic;
    }

    public final TransportType getTransportType() {
        return this.transportType;
    }

    public int hashCode() {
        int iA = ((((((k.a(this.id) * 31) + this.topic.hashCode()) * 31) + this.method.hashCode()) * 31) + this.body.hashCode()) * 31;
        String str = this.response;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        TransportType transportType = this.transportType;
        return iHashCode + (transportType != null ? transportType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "JsonRpcHistoryRecord(id=" + this.id + ", topic=" + this.topic + ", method=" + this.method + ", body=" + this.body + ", response=" + this.response + ", transportType=" + this.transportType + ")";
    }
}
