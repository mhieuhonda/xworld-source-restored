package com.reown.android.pulse.model;

import a2.k;
import com.reown.android.internal.utils.Time;
import com.reown.android.pulse.model.properties.Props;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import com.tapjoy.TapjoyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v9.a;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/reown/android/pulse/model/Event;", "", "eventId", "", "bundleId", "", TapjoyConstants.TJC_TIMESTAMP, "props", "Lcom/reown/android/pulse/model/properties/Props;", "<init>", "(JLjava/lang/String;JLcom/reown/android/pulse/model/properties/Props;)V", "getEventId", "()J", "getBundleId", "()Ljava/lang/String;", "getTimestamp", "getProps", "()Lcom/reown/android/pulse/model/properties/Props;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Event {

    @NotNull
    private final String bundleId;
    private final long eventId;

    @NotNull
    private final Props props;
    private final long timestamp;

    public Event(@Json(name = "eventId") long j10, @Json(name = "bundleId") @NotNull String bundleId, @Json(name = TapjoyConstants.TJC_TIMESTAMP) long j11, @Json(name = "props") @NotNull Props props) {
        Intrinsics.checkNotNullParameter(bundleId, "bundleId");
        Intrinsics.checkNotNullParameter(props, "props");
        this.eventId = j10;
        this.bundleId = bundleId;
        this.timestamp = j11;
        this.props = props;
    }

    public static /* synthetic */ Event copy$default(Event event, long j10, String str, long j11, Props props, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = event.eventId;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            str = event.bundleId;
        }
        String str2 = str;
        if ((i10 & 4) != 0) {
            j11 = event.timestamp;
        }
        long j13 = j11;
        if ((i10 & 8) != 0) {
            props = event.props;
        }
        return event.copy(j12, str2, j13, props);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getEventId() {
        return this.eventId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBundleId() {
        return this.bundleId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Props getProps() {
        return this.props;
    }

    @NotNull
    public final Event copy(@Json(name = "eventId") long eventId, @Json(name = "bundleId") @NotNull String bundleId, @Json(name = TapjoyConstants.TJC_TIMESTAMP) long timestamp, @Json(name = "props") @NotNull Props props) {
        Intrinsics.checkNotNullParameter(bundleId, "bundleId");
        Intrinsics.checkNotNullParameter(props, "props");
        return new Event(eventId, bundleId, timestamp, props);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Event)) {
            return false;
        }
        Event event = (Event) other;
        return this.eventId == event.eventId && Intrinsics.areEqual(this.bundleId, event.bundleId) && this.timestamp == event.timestamp && Intrinsics.areEqual(this.props, event.props);
    }

    @NotNull
    public final String getBundleId() {
        return this.bundleId;
    }

    public final long getEventId() {
        return this.eventId;
    }

    @NotNull
    public final Props getProps() {
        return this.props;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (((((k.a(this.eventId) * 31) + this.bundleId.hashCode()) * 31) + k.a(this.timestamp)) * 31) + this.props.hashCode();
    }

    @NotNull
    public String toString() {
        return "Event(eventId=" + this.eventId + ", bundleId=" + this.bundleId + ", timestamp=" + this.timestamp + ", props=" + this.props + ")";
    }

    public /* synthetic */ Event(long j10, String str, long j11, Props props, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? a.generateId() : j10, str, (i10 & 4) != 0 ? Time.getCurrentTimeInSeconds() : j11, props);
    }
}
