package com.reown.android.sdk.storage.data.dao;

import com.reown.android.internal.common.model.TransportType;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001&BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003JS\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/reown/android/sdk/storage/data/dao/JsonRpcHistoryDao;", "", "id", "", "request_id", PushMessagingService.KEY_TOPIC, "", "method", PushMessagingService.KEY_BODY, "response", "transport_type", "Lcom/reown/android/internal/common/model/TransportType;", "<init>", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/model/TransportType;)V", "getId", "()J", "getRequest_id", "getTopic", "()Ljava/lang/String;", "getMethod", "getBody", "getResponse", "getTransport_type", "()Lcom/reown/android/internal/common/model/TransportType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "Adapter", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class JsonRpcHistoryDao {

    @NotNull
    private final String body;
    private final long id;

    @NotNull
    private final String method;
    private final long request_id;
    private final String response;

    @NotNull
    private final String topic;
    private final TransportType transport_type;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/reown/android/sdk/storage/data/dao/JsonRpcHistoryDao$Adapter;", "", "Lapp/cash/sqldelight/a;", "Lcom/reown/android/internal/common/model/TransportType;", "", "transport_typeAdapter", "<init>", "(Lapp/cash/sqldelight/a;)V", "Lapp/cash/sqldelight/a;", "getTransport_typeAdapter", "()Lapp/cash/sqldelight/a;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Adapter {

        @NotNull
        private final app.cash.sqldelight.a transport_typeAdapter;

        public Adapter(@NotNull app.cash.sqldelight.a transport_typeAdapter) {
            Intrinsics.checkNotNullParameter(transport_typeAdapter, "transport_typeAdapter");
            this.transport_typeAdapter = transport_typeAdapter;
        }

        @NotNull
        public final app.cash.sqldelight.a getTransport_typeAdapter() {
            return this.transport_typeAdapter;
        }
    }

    public JsonRpcHistoryDao(long j10, long j11, @NotNull String topic, @NotNull String method, @NotNull String body, String str, TransportType transportType) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(body, "body");
        this.id = j10;
        this.request_id = j11;
        this.topic = topic;
        this.method = method;
        this.body = body;
        this.response = str;
        this.transport_type = transportType;
    }

    public static /* synthetic */ JsonRpcHistoryDao copy$default(JsonRpcHistoryDao jsonRpcHistoryDao, long j10, long j11, String str, String str2, String str3, String str4, TransportType transportType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = jsonRpcHistoryDao.id;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            j11 = jsonRpcHistoryDao.request_id;
        }
        long j13 = j11;
        if ((i10 & 4) != 0) {
            str = jsonRpcHistoryDao.topic;
        }
        return jsonRpcHistoryDao.copy(j12, j13, str, (i10 & 8) != 0 ? jsonRpcHistoryDao.method : str2, (i10 & 16) != 0 ? jsonRpcHistoryDao.body : str3, (i10 & 32) != 0 ? jsonRpcHistoryDao.response : str4, (i10 & 64) != 0 ? jsonRpcHistoryDao.transport_type : transportType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getRequest_id() {
        return this.request_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TransportType getTransport_type() {
        return this.transport_type;
    }

    @NotNull
    public final JsonRpcHistoryDao copy(long id2, long request_id, @NotNull String topic, @NotNull String method, @NotNull String body, String response, TransportType transport_type) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(body, "body");
        return new JsonRpcHistoryDao(id2, request_id, topic, method, body, response, transport_type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JsonRpcHistoryDao)) {
            return false;
        }
        JsonRpcHistoryDao jsonRpcHistoryDao = (JsonRpcHistoryDao) other;
        return this.id == jsonRpcHistoryDao.id && this.request_id == jsonRpcHistoryDao.request_id && Intrinsics.areEqual(this.topic, jsonRpcHistoryDao.topic) && Intrinsics.areEqual(this.method, jsonRpcHistoryDao.method) && Intrinsics.areEqual(this.body, jsonRpcHistoryDao.body) && Intrinsics.areEqual(this.response, jsonRpcHistoryDao.response) && this.transport_type == jsonRpcHistoryDao.transport_type;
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

    public final long getRequest_id() {
        return this.request_id;
    }

    public final String getResponse() {
        return this.response;
    }

    @NotNull
    public final String getTopic() {
        return this.topic;
    }

    public final TransportType getTransport_type() {
        return this.transport_type;
    }

    public int hashCode() {
        int iA = ((((((((a2.k.a(this.id) * 31) + a2.k.a(this.request_id)) * 31) + this.topic.hashCode()) * 31) + this.method.hashCode()) * 31) + this.body.hashCode()) * 31;
        String str = this.response;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        TransportType transportType = this.transport_type;
        return iHashCode + (transportType != null ? transportType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "JsonRpcHistoryDao(id=" + this.id + ", request_id=" + this.request_id + ", topic=" + this.topic + ", method=" + this.method + ", body=" + this.body + ", response=" + this.response + ", transport_type=" + this.transport_type + ")";
    }
}
