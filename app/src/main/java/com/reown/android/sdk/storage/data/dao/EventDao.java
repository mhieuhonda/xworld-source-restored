package com.reown.android.sdk.storage.data.dao;

import com.reown.android.push.notifications.PushMessagingService;
import com.tapjoy.TapjoyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00015Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bHÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u008e\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015¨\u00066"}, d2 = {"Lcom/reown/android/sdk/storage/data/dao/EventDao;", "", "event_id", "", "bundle_id", "", TapjoyConstants.TJC_TIMESTAMP, "event_name", "type", PushMessagingService.KEY_TOPIC, "trace", "", "correlation_id", "client_id", "direction", "user_agent", "<init>", "(JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEvent_id", "()J", "getBundle_id", "()Ljava/lang/String;", "getTimestamp", "getEvent_name", "getType", "getTopic", "getTrace", "()Ljava/util/List;", "getCorrelation_id", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getClient_id", "getDirection", "getUser_agent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/reown/android/sdk/storage/data/dao/EventDao;", "equals", "", "other", "hashCode", "", "toString", "Adapter", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EventDao {

    @NotNull
    private final String bundle_id;
    private final String client_id;
    private final Long correlation_id;
    private final String direction;
    private final long event_id;

    @NotNull
    private final String event_name;
    private final long timestamp;
    private final String topic;
    private final List<String> trace;

    @NotNull
    private final String type;
    private final String user_agent;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R)\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/reown/android/sdk/storage/data/dao/EventDao$Adapter;", "", "Lapp/cash/sqldelight/a;", "", "", "traceAdapter", "<init>", "(Lapp/cash/sqldelight/a;)V", "Lapp/cash/sqldelight/a;", "getTraceAdapter", "()Lapp/cash/sqldelight/a;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Adapter {

        @NotNull
        private final app.cash.sqldelight.a traceAdapter;

        public Adapter(@NotNull app.cash.sqldelight.a traceAdapter) {
            Intrinsics.checkNotNullParameter(traceAdapter, "traceAdapter");
            this.traceAdapter = traceAdapter;
        }

        @NotNull
        public final app.cash.sqldelight.a getTraceAdapter() {
            return this.traceAdapter;
        }
    }

    public EventDao(long j10, @NotNull String bundle_id, long j11, @NotNull String event_name, @NotNull String type, String str, List<String> list, Long l10, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(bundle_id, "bundle_id");
        Intrinsics.checkNotNullParameter(event_name, "event_name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.event_id = j10;
        this.bundle_id = bundle_id;
        this.timestamp = j11;
        this.event_name = event_name;
        this.type = type;
        this.topic = str;
        this.trace = list;
        this.correlation_id = l10;
        this.client_id = str2;
        this.direction = str3;
        this.user_agent = str4;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getEvent_id() {
        return this.event_id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getUser_agent() {
        return this.user_agent;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBundle_id() {
        return this.bundle_id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEvent_name() {
        return this.event_name;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    public final List<String> component7() {
        return this.trace;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getCorrelation_id() {
        return this.correlation_id;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getClient_id() {
        return this.client_id;
    }

    @NotNull
    public final EventDao copy(long event_id, @NotNull String bundle_id, long timestamp, @NotNull String event_name, @NotNull String type, String topic, List<String> trace, Long correlation_id, String client_id, String direction, String user_agent) {
        Intrinsics.checkNotNullParameter(bundle_id, "bundle_id");
        Intrinsics.checkNotNullParameter(event_name, "event_name");
        Intrinsics.checkNotNullParameter(type, "type");
        return new EventDao(event_id, bundle_id, timestamp, event_name, type, topic, trace, correlation_id, client_id, direction, user_agent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventDao)) {
            return false;
        }
        EventDao eventDao = (EventDao) other;
        return this.event_id == eventDao.event_id && Intrinsics.areEqual(this.bundle_id, eventDao.bundle_id) && this.timestamp == eventDao.timestamp && Intrinsics.areEqual(this.event_name, eventDao.event_name) && Intrinsics.areEqual(this.type, eventDao.type) && Intrinsics.areEqual(this.topic, eventDao.topic) && Intrinsics.areEqual(this.trace, eventDao.trace) && Intrinsics.areEqual(this.correlation_id, eventDao.correlation_id) && Intrinsics.areEqual(this.client_id, eventDao.client_id) && Intrinsics.areEqual(this.direction, eventDao.direction) && Intrinsics.areEqual(this.user_agent, eventDao.user_agent);
    }

    @NotNull
    public final String getBundle_id() {
        return this.bundle_id;
    }

    public final String getClient_id() {
        return this.client_id;
    }

    public final Long getCorrelation_id() {
        return this.correlation_id;
    }

    public final String getDirection() {
        return this.direction;
    }

    public final long getEvent_id() {
        return this.event_id;
    }

    @NotNull
    public final String getEvent_name() {
        return this.event_name;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getTopic() {
        return this.topic;
    }

    public final List<String> getTrace() {
        return this.trace;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final String getUser_agent() {
        return this.user_agent;
    }

    public int hashCode() {
        int iA = ((((((((a2.k.a(this.event_id) * 31) + this.bundle_id.hashCode()) * 31) + a2.k.a(this.timestamp)) * 31) + this.event_name.hashCode()) * 31) + this.type.hashCode()) * 31;
        String str = this.topic;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.trace;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Long l10 = this.correlation_id;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str2 = this.client_id;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.direction;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.user_agent;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EventDao(event_id=" + this.event_id + ", bundle_id=" + this.bundle_id + ", timestamp=" + this.timestamp + ", event_name=" + this.event_name + ", type=" + this.type + ", topic=" + this.topic + ", trace=" + this.trace + ", correlation_id=" + this.correlation_id + ", client_id=" + this.client_id + ", direction=" + this.direction + ", user_agent=" + this.user_agent + ")";
    }
}
