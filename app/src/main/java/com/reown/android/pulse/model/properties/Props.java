package com.reown.android.pulse.model.properties;

import com.sensorsdata.analytics.android.sdk.plugin.property.beans.SAPropertyFilter;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import w9.e;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/reown/android/pulse/model/properties/Props;", "", "event", "", "type", SAPropertyFilter.PROPERTIES, "Lcom/reown/android/pulse/model/properties/Properties;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/pulse/model/properties/Properties;)V", "getEvent", "()Ljava/lang/String;", "getType", "getProperties", "()Lcom/reown/android/pulse/model/properties/Properties;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Props {

    @NotNull
    private final String event;
    private final Properties properties;

    @NotNull
    private final String type;

    public Props() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Props copy$default(Props props, String str, String str2, Properties properties, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = props.event;
        }
        if ((i10 & 2) != 0) {
            str2 = props.type;
        }
        if ((i10 & 4) != 0) {
            properties = props.properties;
        }
        return props.copy(str, str2, properties);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEvent() {
        return this.event;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Properties getProperties() {
        return this.properties;
    }

    @NotNull
    public final Props copy(@Json(name = "event") @NotNull String event, @Json(name = "type") @NotNull String type, @Json(name = SAPropertyFilter.PROPERTIES) Properties properties) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(type, "type");
        return new Props(event, type, properties);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Props)) {
            return false;
        }
        Props props = (Props) other;
        return Intrinsics.areEqual(this.event, props.event) && Intrinsics.areEqual(this.type, props.type) && Intrinsics.areEqual(this.properties, props.properties);
    }

    @NotNull
    public final String getEvent() {
        return this.event;
    }

    public final Properties getProperties() {
        return this.properties;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.type.hashCode()) * 31;
        Properties properties = this.properties;
        return iHashCode + (properties == null ? 0 : properties.hashCode());
    }

    @NotNull
    public String toString() {
        return "Props(event=" + this.event + ", type=" + this.type + ", properties=" + this.properties + ")";
    }

    public Props(@Json(name = "event") @NotNull String event, @Json(name = "type") @NotNull String type, @Json(name = SAPropertyFilter.PROPERTIES) Properties properties) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(type, "type");
        this.event = event;
        this.type = type;
        this.properties = properties;
    }

    public /* synthetic */ Props(String str, String str2, Properties properties, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "ERROR" : str, (i10 & 2) != 0 ? e.getEmpty(StringCompanionObject.INSTANCE) : str2, (i10 & 4) != 0 ? null : properties);
    }
}
