package com.reown.android.internal.common.model;

import a2.k;
import com.reown.android.internal.common.model.type.ClientParams;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import q8.e;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJl\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\"\u0010\u0017J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u0017R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b1\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b2\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b3\u0010\u0015R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b4\u0010\u0017R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b5\u0010\u0017R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b7\u0010\u001f¨\u00068"}, d2 = {"Lcom/reown/android/internal/common/model/WCRequest;", "", "Lq8/e;", PushMessagingService.KEY_TOPIC, "", "id", "", "method", "Lcom/reown/android/internal/common/model/type/ClientParams;", "params", "message", "publishedAt", "encryptedMessage", "attestation", "Lcom/reown/android/internal/common/model/TransportType;", "transportType", "<init>", "(Lq8/e;JLjava/lang/String;Lcom/reown/android/internal/common/model/type/ClientParams;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/model/TransportType;)V", "component1", "()Lq8/e;", "component2", "()J", "component3", "()Ljava/lang/String;", "component4", "()Lcom/reown/android/internal/common/model/type/ClientParams;", "component5", "component6", "component7", "component8", "component9", "()Lcom/reown/android/internal/common/model/TransportType;", "copy", "(Lq8/e;JLjava/lang/String;Lcom/reown/android/internal/common/model/type/ClientParams;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/model/TransportType;)Lcom/reown/android/internal/common/model/WCRequest;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lq8/e;", "getTopic", "J", "getId", "Ljava/lang/String;", "getMethod", "Lcom/reown/android/internal/common/model/type/ClientParams;", "getParams", "getMessage", "getPublishedAt", "getEncryptedMessage", "getAttestation", "Lcom/reown/android/internal/common/model/TransportType;", "getTransportType", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WCRequest {
    private final String attestation;

    @NotNull
    private final String encryptedMessage;
    private final long id;

    @NotNull
    private final String message;

    @NotNull
    private final String method;

    @NotNull
    private final ClientParams params;
    private final long publishedAt;

    @NotNull
    private final e topic;

    @NotNull
    private final TransportType transportType;

    public WCRequest(@NotNull e topic, long j10, @NotNull String method, @NotNull ClientParams params, @NotNull String message, long j11, @NotNull String encryptedMessage, String str, @NotNull TransportType transportType) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(encryptedMessage, "encryptedMessage");
        Intrinsics.checkNotNullParameter(transportType, "transportType");
        this.topic = topic;
        this.id = j10;
        this.method = method;
        this.params = params;
        this.message = message;
        this.publishedAt = j11;
        this.encryptedMessage = encryptedMessage;
        this.attestation = str;
        this.transportType = transportType;
    }

    public static /* synthetic */ WCRequest copy$default(WCRequest wCRequest, e eVar, long j10, String str, ClientParams clientParams, String str2, long j11, String str3, String str4, TransportType transportType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = wCRequest.topic;
        }
        if ((i10 & 2) != 0) {
            j10 = wCRequest.id;
        }
        if ((i10 & 4) != 0) {
            str = wCRequest.method;
        }
        if ((i10 & 8) != 0) {
            clientParams = wCRequest.params;
        }
        if ((i10 & 16) != 0) {
            str2 = wCRequest.message;
        }
        if ((i10 & 32) != 0) {
            j11 = wCRequest.publishedAt;
        }
        if ((i10 & 64) != 0) {
            str3 = wCRequest.encryptedMessage;
        }
        if ((i10 & 128) != 0) {
            str4 = wCRequest.attestation;
        }
        if ((i10 & 256) != 0) {
            transportType = wCRequest.transportType;
        }
        TransportType transportType2 = transportType;
        String str5 = str3;
        long j12 = j11;
        String str6 = str2;
        String str7 = str;
        return wCRequest.copy(eVar, j10, str7, clientParams, str6, j12, str5, str4, transportType2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final e getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ClientParams getParams() {
        return this.params;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getPublishedAt() {
        return this.publishedAt;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEncryptedMessage() {
        return this.encryptedMessage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAttestation() {
        return this.attestation;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TransportType getTransportType() {
        return this.transportType;
    }

    @NotNull
    public final WCRequest copy(@NotNull e topic, long id2, @NotNull String method, @NotNull ClientParams params, @NotNull String message, long publishedAt, @NotNull String encryptedMessage, String attestation, @NotNull TransportType transportType) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(encryptedMessage, "encryptedMessage");
        Intrinsics.checkNotNullParameter(transportType, "transportType");
        return new WCRequest(topic, id2, method, params, message, publishedAt, encryptedMessage, attestation, transportType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WCRequest)) {
            return false;
        }
        WCRequest wCRequest = (WCRequest) other;
        return Intrinsics.areEqual(this.topic, wCRequest.topic) && this.id == wCRequest.id && Intrinsics.areEqual(this.method, wCRequest.method) && Intrinsics.areEqual(this.params, wCRequest.params) && Intrinsics.areEqual(this.message, wCRequest.message) && this.publishedAt == wCRequest.publishedAt && Intrinsics.areEqual(this.encryptedMessage, wCRequest.encryptedMessage) && Intrinsics.areEqual(this.attestation, wCRequest.attestation) && this.transportType == wCRequest.transportType;
    }

    public final String getAttestation() {
        return this.attestation;
    }

    @NotNull
    public final String getEncryptedMessage() {
        return this.encryptedMessage;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getMethod() {
        return this.method;
    }

    @NotNull
    public final ClientParams getParams() {
        return this.params;
    }

    public final long getPublishedAt() {
        return this.publishedAt;
    }

    @NotNull
    public final e getTopic() {
        return this.topic;
    }

    @NotNull
    public final TransportType getTransportType() {
        return this.transportType;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.topic.hashCode() * 31) + k.a(this.id)) * 31) + this.method.hashCode()) * 31) + this.params.hashCode()) * 31) + this.message.hashCode()) * 31) + k.a(this.publishedAt)) * 31) + this.encryptedMessage.hashCode()) * 31;
        String str = this.attestation;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.transportType.hashCode();
    }

    @NotNull
    public String toString() {
        return "WCRequest(topic=" + this.topic + ", id=" + this.id + ", method=" + this.method + ", params=" + this.params + ", message=" + this.message + ", publishedAt=" + this.publishedAt + ", encryptedMessage=" + this.encryptedMessage + ", attestation=" + this.attestation + ", transportType=" + this.transportType + ")";
    }

    public /* synthetic */ WCRequest(e eVar, long j10, String str, ClientParams clientParams, String str2, long j11, String str3, String str4, TransportType transportType, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, j10, str, clientParams, (i10 & 16) != 0 ? w9.e.getEmpty(StringCompanionObject.INSTANCE) : str2, (i10 & 32) != 0 ? 0L : j11, (i10 & 64) != 0 ? w9.e.getEmpty(StringCompanionObject.INSTANCE) : str3, (i10 & 128) != 0 ? null : str4, transportType);
    }
}
