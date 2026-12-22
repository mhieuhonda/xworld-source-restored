package com.reown.android.sdk.storage.data.dao;

import com.facebook.share.internal.ShareConstants;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001aJl\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0019R\u0015\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\r\u0010\u001a¨\u0006,"}, d2 = {"Lcom/reown/android/sdk/storage/data/dao/Pairing;", "", "id", "", PushMessagingService.KEY_TOPIC, "", "expiry", "relay_protocol", "relay_data", ShareConstants.MEDIA_URI, "methods", "is_active", "", "is_proposal_received", "<init>", "(JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;)V", "getId", "()J", "getTopic", "()Ljava/lang/String;", "getExpiry", "getRelay_protocol", "getRelay_data", "getUri", "getMethods", "()Z", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;)Lcom/reown/android/sdk/storage/data/dao/Pairing;", "equals", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Pairing {
    private final long expiry;
    private final long id;
    private final boolean is_active;
    private final Boolean is_proposal_received;

    @NotNull
    private final String methods;
    private final String relay_data;

    @NotNull
    private final String relay_protocol;

    @NotNull
    private final String topic;

    @NotNull
    private final String uri;

    public Pairing(long j10, @NotNull String topic, long j11, @NotNull String relay_protocol, String str, @NotNull String uri, @NotNull String methods, boolean z10, Boolean bool) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(relay_protocol, "relay_protocol");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(methods, "methods");
        this.id = j10;
        this.topic = topic;
        this.expiry = j11;
        this.relay_protocol = relay_protocol;
        this.relay_data = str;
        this.uri = uri;
        this.methods = methods;
        this.is_active = z10;
        this.is_proposal_received = bool;
    }

    public static /* synthetic */ Pairing copy$default(Pairing pairing, long j10, String str, long j11, String str2, String str3, String str4, String str5, boolean z10, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = pairing.id;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            str = pairing.topic;
        }
        return pairing.copy(j12, str, (i10 & 4) != 0 ? pairing.expiry : j11, (i10 & 8) != 0 ? pairing.relay_protocol : str2, (i10 & 16) != 0 ? pairing.relay_data : str3, (i10 & 32) != 0 ? pairing.uri : str4, (i10 & 64) != 0 ? pairing.methods : str5, (i10 & 128) != 0 ? pairing.is_active : z10, (i10 & 256) != 0 ? pairing.is_proposal_received : bool);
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

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getExpiry() {
        return this.expiry;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRelay_protocol() {
        return this.relay_protocol;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRelay_data() {
        return this.relay_data;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMethods() {
        return this.methods;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIs_active() {
        return this.is_active;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIs_proposal_received() {
        return this.is_proposal_received;
    }

    @NotNull
    public final Pairing copy(long id2, @NotNull String topic, long expiry, @NotNull String relay_protocol, String relay_data, @NotNull String uri, @NotNull String methods, boolean is_active, Boolean is_proposal_received) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(relay_protocol, "relay_protocol");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(methods, "methods");
        return new Pairing(id2, topic, expiry, relay_protocol, relay_data, uri, methods, is_active, is_proposal_received);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Pairing)) {
            return false;
        }
        Pairing pairing = (Pairing) other;
        return this.id == pairing.id && Intrinsics.areEqual(this.topic, pairing.topic) && this.expiry == pairing.expiry && Intrinsics.areEqual(this.relay_protocol, pairing.relay_protocol) && Intrinsics.areEqual(this.relay_data, pairing.relay_data) && Intrinsics.areEqual(this.uri, pairing.uri) && Intrinsics.areEqual(this.methods, pairing.methods) && this.is_active == pairing.is_active && Intrinsics.areEqual(this.is_proposal_received, pairing.is_proposal_received);
    }

    public final long getExpiry() {
        return this.expiry;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getMethods() {
        return this.methods;
    }

    public final String getRelay_data() {
        return this.relay_data;
    }

    @NotNull
    public final String getRelay_protocol() {
        return this.relay_protocol;
    }

    @NotNull
    public final String getTopic() {
        return this.topic;
    }

    @NotNull
    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        int iA = ((((((a2.k.a(this.id) * 31) + this.topic.hashCode()) * 31) + a2.k.a(this.expiry)) * 31) + this.relay_protocol.hashCode()) * 31;
        String str = this.relay_data;
        int iHashCode = (((((((iA + (str == null ? 0 : str.hashCode())) * 31) + this.uri.hashCode()) * 31) + this.methods.hashCode()) * 31) + androidx.compose.animation.f.a(this.is_active)) * 31;
        Boolean bool = this.is_proposal_received;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final boolean is_active() {
        return this.is_active;
    }

    public final Boolean is_proposal_received() {
        return this.is_proposal_received;
    }

    @NotNull
    public String toString() {
        return "Pairing(id=" + this.id + ", topic=" + this.topic + ", expiry=" + this.expiry + ", relay_protocol=" + this.relay_protocol + ", relay_data=" + this.relay_data + ", uri=" + this.uri + ", methods=" + this.methods + ", is_active=" + this.is_active + ", is_proposal_received=" + this.is_proposal_received + ")";
    }
}
