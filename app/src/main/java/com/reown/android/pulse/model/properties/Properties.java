package com.reown.android.pulse.model.properties;

import com.reown.android.internal.common.di.CoreNetworkModuleKt;
import com.reown.android.push.notifications.PushMessagingService;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import com.tapjoy.TJAdUnitConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.sudcompress.archivers.zip.UnixStat;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¤\u0001\u00102\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u00020\u00072\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0015¨\u00069"}, d2 = {"Lcom/reown/android/pulse/model/properties/Properties;", "", "message", "", "name", "method", "connected", "", TokenDetailActivity.TOKEN_NETWORK, "platform", "trace", "", PushMessagingService.KEY_TOPIC, "correlationId", "", CoreNetworkModuleKt.KEY_CLIENT_ID, "direction", TJAdUnitConstants.String.USER_AGENT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getName", "getMethod", "getConnected", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNetwork", "getPlatform", "getTrace", "()Ljava/util/List;", "getTopic", "getCorrelationId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getClientId", "getDirection", "getUserAgent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/reown/android/pulse/model/properties/Properties;", "equals", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Properties {
    private final String clientId;
    private final Boolean connected;
    private final Long correlationId;
    private final String direction;
    private final String message;
    private final String method;
    private final String name;
    private final String network;
    private final String platform;
    private final String topic;
    private final List<String> trace;
    private final String userAgent;

    public Properties() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, UnixStat.PERM_MASK, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Properties copy$default(Properties properties, String str, String str2, String str3, Boolean bool, String str4, String str5, List list, String str6, Long l10, String str7, String str8, String str9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = properties.message;
        }
        if ((i10 & 2) != 0) {
            str2 = properties.name;
        }
        if ((i10 & 4) != 0) {
            str3 = properties.method;
        }
        if ((i10 & 8) != 0) {
            bool = properties.connected;
        }
        if ((i10 & 16) != 0) {
            str4 = properties.network;
        }
        if ((i10 & 32) != 0) {
            str5 = properties.platform;
        }
        if ((i10 & 64) != 0) {
            list = properties.trace;
        }
        if ((i10 & 128) != 0) {
            str6 = properties.topic;
        }
        if ((i10 & 256) != 0) {
            l10 = properties.correlationId;
        }
        if ((i10 & 512) != 0) {
            str7 = properties.clientId;
        }
        if ((i10 & 1024) != 0) {
            str8 = properties.direction;
        }
        if ((i10 & 2048) != 0) {
            str9 = properties.userAgent;
        }
        String str10 = str8;
        String str11 = str9;
        Long l11 = l10;
        String str12 = str7;
        List list2 = list;
        String str13 = str6;
        String str14 = str4;
        String str15 = str5;
        return properties.copy(str, str2, str3, bool, str14, str15, list2, str13, l11, str12, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getUserAgent() {
        return this.userAgent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getConnected() {
        return this.connected;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNetwork() {
        return this.network;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    public final List<String> component7() {
        return this.trace;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getCorrelationId() {
        return this.correlationId;
    }

    @NotNull
    public final Properties copy(@Json(name = "message") String message, @Json(name = "name") String name, @Json(name = "method") String method, @Json(name = "connected") Boolean connected, @Json(name = TokenDetailActivity.TOKEN_NETWORK) String network, @Json(name = "platform") String platform, @Json(name = "trace") List<String> trace, @Json(name = PushMessagingService.KEY_TOPIC) String topic, @Json(name = "correlation_id") Long correlationId, @Json(name = "client_id") String clientId, @Json(name = "direction") String direction, @Json(name = "user_agent") String userAgent) {
        return new Properties(message, name, method, connected, network, platform, trace, topic, correlationId, clientId, direction, userAgent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Properties)) {
            return false;
        }
        Properties properties = (Properties) other;
        return Intrinsics.areEqual(this.message, properties.message) && Intrinsics.areEqual(this.name, properties.name) && Intrinsics.areEqual(this.method, properties.method) && Intrinsics.areEqual(this.connected, properties.connected) && Intrinsics.areEqual(this.network, properties.network) && Intrinsics.areEqual(this.platform, properties.platform) && Intrinsics.areEqual(this.trace, properties.trace) && Intrinsics.areEqual(this.topic, properties.topic) && Intrinsics.areEqual(this.correlationId, properties.correlationId) && Intrinsics.areEqual(this.clientId, properties.clientId) && Intrinsics.areEqual(this.direction, properties.direction) && Intrinsics.areEqual(this.userAgent, properties.userAgent);
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final Boolean getConnected() {
        return this.connected;
    }

    public final Long getCorrelationId() {
        return this.correlationId;
    }

    public final String getDirection() {
        return this.direction;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNetwork() {
        return this.network;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getTopic() {
        return this.topic;
    }

    public final List<String> getTrace() {
        return this.trace;
    }

    public final String getUserAgent() {
        return this.userAgent;
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.method;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.connected;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.network;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.platform;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.trace;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.topic;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l10 = this.correlationId;
        int iHashCode9 = (iHashCode8 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str7 = this.clientId;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.direction;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.userAgent;
        return iHashCode11 + (str9 != null ? str9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Properties(message=" + this.message + ", name=" + this.name + ", method=" + this.method + ", connected=" + this.connected + ", network=" + this.network + ", platform=" + this.platform + ", trace=" + this.trace + ", topic=" + this.topic + ", correlationId=" + this.correlationId + ", clientId=" + this.clientId + ", direction=" + this.direction + ", userAgent=" + this.userAgent + ")";
    }

    public Properties(@Json(name = "message") String str, @Json(name = "name") String str2, @Json(name = "method") String str3, @Json(name = "connected") Boolean bool, @Json(name = TokenDetailActivity.TOKEN_NETWORK) String str4, @Json(name = "platform") String str5, @Json(name = "trace") List<String> list, @Json(name = PushMessagingService.KEY_TOPIC) String str6, @Json(name = "correlation_id") Long l10, @Json(name = "client_id") String str7, @Json(name = "direction") String str8, @Json(name = "user_agent") String str9) {
        this.message = str;
        this.name = str2;
        this.method = str3;
        this.connected = bool;
        this.network = str4;
        this.platform = str5;
        this.trace = list;
        this.topic = str6;
        this.correlationId = l10;
        this.clientId = str7;
        this.direction = str8;
        this.userAgent = str9;
    }

    public /* synthetic */ Properties(String str, String str2, String str3, Boolean bool, String str4, String str5, List list, String str6, Long l10, String str7, String str8, String str9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : bool, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : list, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : l10, (i10 & 512) != 0 ? null : str7, (i10 & 1024) != 0 ? null : str8, (i10 & 2048) != 0 ? null : str9);
    }
}
