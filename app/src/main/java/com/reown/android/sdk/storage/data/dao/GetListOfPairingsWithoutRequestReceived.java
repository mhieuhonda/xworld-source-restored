package com.reown.android.sdk.storage.data.dao;

import com.facebook.share.internal.ShareConstants;
import com.reown.android.push.notifications.PushMessagingService;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009a\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00101J\u0013\u00102\u001a\u00020\u000b2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\n\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u00067"}, d2 = {"Lcom/reown/android/sdk/storage/data/dao/GetListOfPairingsWithoutRequestReceived;", "", PushMessagingService.KEY_TOPIC, "", "expiry", "", "relay_protocol", "relay_data", ShareConstants.MEDIA_URI, "methods", "is_proposal_received", "", "name", "description", "url", "icons", "", "native", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getTopic", "()Ljava/lang/String;", "getExpiry", "()J", "getRelay_protocol", "getRelay_data", "getUri", "getMethods", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getName", "getDescription", "getUrl", "getIcons", "()Ljava/util/List;", "getNative", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/reown/android/sdk/storage/data/dao/GetListOfPairingsWithoutRequestReceived;", "equals", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetListOfPairingsWithoutRequestReceived {
    private final String description;
    private final long expiry;
    private final List<String> icons;
    private final Boolean is_proposal_received;

    @NotNull
    private final String methods;
    private final String name;
    private final String native;
    private final String relay_data;

    @NotNull
    private final String relay_protocol;

    @NotNull
    private final String topic;

    @NotNull
    private final String uri;
    private final String url;

    public GetListOfPairingsWithoutRequestReceived(@NotNull String topic, long j10, @NotNull String relay_protocol, String str, @NotNull String uri, @NotNull String methods, Boolean bool, String str2, String str3, String str4, List<String> list, String str5) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(relay_protocol, "relay_protocol");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(methods, "methods");
        this.topic = topic;
        this.expiry = j10;
        this.relay_protocol = relay_protocol;
        this.relay_data = str;
        this.uri = uri;
        this.methods = methods;
        this.is_proposal_received = bool;
        this.name = str2;
        this.description = str3;
        this.url = str4;
        this.icons = list;
        this.native = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetListOfPairingsWithoutRequestReceived copy$default(GetListOfPairingsWithoutRequestReceived getListOfPairingsWithoutRequestReceived, String str, long j10, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, String str8, List list, String str9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = getListOfPairingsWithoutRequestReceived.topic;
        }
        return getListOfPairingsWithoutRequestReceived.copy(str, (i10 & 2) != 0 ? getListOfPairingsWithoutRequestReceived.expiry : j10, (i10 & 4) != 0 ? getListOfPairingsWithoutRequestReceived.relay_protocol : str2, (i10 & 8) != 0 ? getListOfPairingsWithoutRequestReceived.relay_data : str3, (i10 & 16) != 0 ? getListOfPairingsWithoutRequestReceived.uri : str4, (i10 & 32) != 0 ? getListOfPairingsWithoutRequestReceived.methods : str5, (i10 & 64) != 0 ? getListOfPairingsWithoutRequestReceived.is_proposal_received : bool, (i10 & 128) != 0 ? getListOfPairingsWithoutRequestReceived.name : str6, (i10 & 256) != 0 ? getListOfPairingsWithoutRequestReceived.description : str7, (i10 & 512) != 0 ? getListOfPairingsWithoutRequestReceived.url : str8, (i10 & 1024) != 0 ? getListOfPairingsWithoutRequestReceived.icons : list, (i10 & 2048) != 0 ? getListOfPairingsWithoutRequestReceived.native : str9);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final List<String> component11() {
        return this.icons;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getNative() {
        return this.native;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getExpiry() {
        return this.expiry;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRelay_protocol() {
        return this.relay_protocol;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRelay_data() {
        return this.relay_data;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMethods() {
        return this.methods;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIs_proposal_received() {
        return this.is_proposal_received;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final GetListOfPairingsWithoutRequestReceived copy(@NotNull String topic, long expiry, @NotNull String relay_protocol, String relay_data, @NotNull String uri, @NotNull String methods, Boolean is_proposal_received, String name, String description, String url, List<String> icons, String str) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(relay_protocol, "relay_protocol");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(methods, "methods");
        return new GetListOfPairingsWithoutRequestReceived(topic, expiry, relay_protocol, relay_data, uri, methods, is_proposal_received, name, description, url, icons, str);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetListOfPairingsWithoutRequestReceived)) {
            return false;
        }
        GetListOfPairingsWithoutRequestReceived getListOfPairingsWithoutRequestReceived = (GetListOfPairingsWithoutRequestReceived) other;
        return Intrinsics.areEqual(this.topic, getListOfPairingsWithoutRequestReceived.topic) && this.expiry == getListOfPairingsWithoutRequestReceived.expiry && Intrinsics.areEqual(this.relay_protocol, getListOfPairingsWithoutRequestReceived.relay_protocol) && Intrinsics.areEqual(this.relay_data, getListOfPairingsWithoutRequestReceived.relay_data) && Intrinsics.areEqual(this.uri, getListOfPairingsWithoutRequestReceived.uri) && Intrinsics.areEqual(this.methods, getListOfPairingsWithoutRequestReceived.methods) && Intrinsics.areEqual(this.is_proposal_received, getListOfPairingsWithoutRequestReceived.is_proposal_received) && Intrinsics.areEqual(this.name, getListOfPairingsWithoutRequestReceived.name) && Intrinsics.areEqual(this.description, getListOfPairingsWithoutRequestReceived.description) && Intrinsics.areEqual(this.url, getListOfPairingsWithoutRequestReceived.url) && Intrinsics.areEqual(this.icons, getListOfPairingsWithoutRequestReceived.icons) && Intrinsics.areEqual(this.native, getListOfPairingsWithoutRequestReceived.native);
    }

    public final String getDescription() {
        return this.description;
    }

    public final long getExpiry() {
        return this.expiry;
    }

    public final List<String> getIcons() {
        return this.icons;
    }

    @NotNull
    public final String getMethods() {
        return this.methods;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNative() {
        return this.native;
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

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((((this.topic.hashCode() * 31) + a2.k.a(this.expiry)) * 31) + this.relay_protocol.hashCode()) * 31;
        String str = this.relay_data;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.uri.hashCode()) * 31) + this.methods.hashCode()) * 31;
        Boolean bool = this.is_proposal_received;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.url;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.icons;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.native;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public final Boolean is_proposal_received() {
        return this.is_proposal_received;
    }

    @NotNull
    public String toString() {
        return "GetListOfPairingsWithoutRequestReceived(topic=" + this.topic + ", expiry=" + this.expiry + ", relay_protocol=" + this.relay_protocol + ", relay_data=" + this.relay_data + ", uri=" + this.uri + ", methods=" + this.methods + ", is_proposal_received=" + this.is_proposal_received + ", name=" + this.name + ", description=" + this.description + ", url=" + this.url + ", icons=" + this.icons + ", native=" + this.native + ")";
    }
}
