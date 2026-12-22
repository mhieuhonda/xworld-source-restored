package com.reown.android.internal.common.model;

import androidx.compose.animation.f;
import com.facebook.share.internal.ShareConstants;
import com.reown.android.internal.common.model.type.Sequence;
import com.reown.android.pairing.model.Expiration;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.e;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\u0011¢\u0006\u0004\b\u000f\u0010\u0012B3\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0010\u0010!\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0010\u0010\"\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b$\u0010\u001fJf\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b'\u0010\u001fJ\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b-\u0010.R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00103\u001a\u0004\b4\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00105\u001a\u0004\b6\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b7\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b8\u0010\u001fR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00109\u001a\u0004\b\r\u0010#R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000e\u00105\u001a\u0004\b:\u0010\u001f¨\u0006;"}, d2 = {"Lcom/reown/android/internal/common/model/Pairing;", "Lcom/reown/android/internal/common/model/type/Sequence;", "Lq8/e;", PushMessagingService.KEY_TOPIC, "Lcom/reown/android/internal/common/model/Expiry;", "expiry", "Lcom/reown/android/internal/common/model/AppMetaData;", "peerAppMetaData", "", "relayProtocol", "relayData", ShareConstants.MEDIA_URI, "", "isProposalReceived", "methods", "<init>", "(Lq8/e;Lcom/reown/android/internal/common/model/Expiry;Lcom/reown/android/internal/common/model/AppMetaData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "Lcom/reown/android/internal/common/model/WalletConnectUri;", "(Lcom/reown/android/internal/common/model/WalletConnectUri;)V", "Lcom/reown/android/internal/common/model/RelayProtocolOptions;", "relay", "Lcom/reown/android/internal/common/model/SymmetricKey;", "symmetricKey", "(Lq8/e;Lcom/reown/android/internal/common/model/RelayProtocolOptions;Ljava/lang/String;Lcom/reown/android/internal/common/model/Expiry;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Lq8/e;", "component2", "()Lcom/reown/android/internal/common/model/Expiry;", "component3", "()Lcom/reown/android/internal/common/model/AppMetaData;", "component4", "()Ljava/lang/String;", "component5", "component6", "component7", "()Z", "component8", "copy", "(Lq8/e;Lcom/reown/android/internal/common/model/Expiry;Lcom/reown/android/internal/common/model/AppMetaData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lcom/reown/android/internal/common/model/Pairing;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lq8/e;", "getTopic", "Lcom/reown/android/internal/common/model/Expiry;", "getExpiry", "Lcom/reown/android/internal/common/model/AppMetaData;", "getPeerAppMetaData", "Ljava/lang/String;", "getRelayProtocol", "getRelayData", "getUri", "Z", "getMethods", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Pairing implements Sequence {

    @NotNull
    private final Expiry expiry;
    private final boolean isProposalReceived;
    private final String methods;
    private final AppMetaData peerAppMetaData;
    private final String relayData;

    @NotNull
    private final String relayProtocol;

    @NotNull
    private final e topic;

    @NotNull
    private final String uri;

    public /* synthetic */ Pairing(e eVar, RelayProtocolOptions relayProtocolOptions, String str, Expiry expiry, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, relayProtocolOptions, str, expiry, str2);
    }

    public static /* synthetic */ Pairing copy$default(Pairing pairing, e eVar, Expiry expiry, AppMetaData appMetaData, String str, String str2, String str3, boolean z10, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = pairing.topic;
        }
        if ((i10 & 2) != 0) {
            expiry = pairing.expiry;
        }
        if ((i10 & 4) != 0) {
            appMetaData = pairing.peerAppMetaData;
        }
        if ((i10 & 8) != 0) {
            str = pairing.relayProtocol;
        }
        if ((i10 & 16) != 0) {
            str2 = pairing.relayData;
        }
        if ((i10 & 32) != 0) {
            str3 = pairing.uri;
        }
        if ((i10 & 64) != 0) {
            z10 = pairing.isProposalReceived;
        }
        if ((i10 & 128) != 0) {
            str4 = pairing.methods;
        }
        boolean z11 = z10;
        String str5 = str4;
        String str6 = str2;
        String str7 = str3;
        return pairing.copy(eVar, expiry, appMetaData, str, str6, str7, z11, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final e getTopic() {
        return this.topic;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Expiry getExpiry() {
        return this.expiry;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AppMetaData getPeerAppMetaData() {
        return this.peerAppMetaData;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRelayProtocol() {
        return this.relayProtocol;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRelayData() {
        return this.relayData;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsProposalReceived() {
        return this.isProposalReceived;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMethods() {
        return this.methods;
    }

    @NotNull
    public final Pairing copy(@NotNull e topic, @NotNull Expiry expiry, AppMetaData peerAppMetaData, @NotNull String relayProtocol, String relayData, @NotNull String uri, boolean isProposalReceived, String methods) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(expiry, "expiry");
        Intrinsics.checkNotNullParameter(relayProtocol, "relayProtocol");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new Pairing(topic, expiry, peerAppMetaData, relayProtocol, relayData, uri, isProposalReceived, methods);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Pairing)) {
            return false;
        }
        Pairing pairing = (Pairing) other;
        return Intrinsics.areEqual(this.topic, pairing.topic) && Intrinsics.areEqual(this.expiry, pairing.expiry) && Intrinsics.areEqual(this.peerAppMetaData, pairing.peerAppMetaData) && Intrinsics.areEqual(this.relayProtocol, pairing.relayProtocol) && Intrinsics.areEqual(this.relayData, pairing.relayData) && Intrinsics.areEqual(this.uri, pairing.uri) && this.isProposalReceived == pairing.isProposalReceived && Intrinsics.areEqual(this.methods, pairing.methods);
    }

    @Override // com.reown.android.internal.common.model.type.Sequence
    @NotNull
    public Expiry getExpiry() {
        return this.expiry;
    }

    public final String getMethods() {
        return this.methods;
    }

    public final AppMetaData getPeerAppMetaData() {
        return this.peerAppMetaData;
    }

    public final String getRelayData() {
        return this.relayData;
    }

    @NotNull
    public final String getRelayProtocol() {
        return this.relayProtocol;
    }

    @Override // com.reown.android.internal.common.model.type.Sequence
    @NotNull
    public e getTopic() {
        return this.topic;
    }

    @NotNull
    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        int iHashCode = ((this.topic.hashCode() * 31) + this.expiry.hashCode()) * 31;
        AppMetaData appMetaData = this.peerAppMetaData;
        int iHashCode2 = (((iHashCode + (appMetaData == null ? 0 : appMetaData.hashCode())) * 31) + this.relayProtocol.hashCode()) * 31;
        String str = this.relayData;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.uri.hashCode()) * 31) + f.a(this.isProposalReceived)) * 31;
        String str2 = this.methods;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isProposalReceived() {
        return this.isProposalReceived;
    }

    @NotNull
    public String toString() {
        return "Pairing(topic=" + this.topic + ", expiry=" + this.expiry + ", peerAppMetaData=" + this.peerAppMetaData + ", relayProtocol=" + this.relayProtocol + ", relayData=" + this.relayData + ", uri=" + this.uri + ", isProposalReceived=" + this.isProposalReceived + ", methods=" + this.methods + ")";
    }

    public Pairing(@NotNull e topic, @NotNull Expiry expiry, AppMetaData appMetaData, @NotNull String relayProtocol, String str, @NotNull String uri, boolean z10, String str2) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(expiry, "expiry");
        Intrinsics.checkNotNullParameter(relayProtocol, "relayProtocol");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.topic = topic;
        this.expiry = expiry;
        this.peerAppMetaData = appMetaData;
        this.relayProtocol = relayProtocol;
        this.relayData = str;
        this.uri = uri;
        this.isProposalReceived = z10;
        this.methods = str2;
    }

    public /* synthetic */ Pairing(e eVar, Expiry expiry, AppMetaData appMetaData, String str, String str2, String str3, boolean z10, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, expiry, (i10 & 4) != 0 ? null : appMetaData, str, str2, str3, (i10 & 64) != 0 ? false : z10, (i10 & 128) != 0 ? null : str4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private Pairing(e topic, RelayProtocolOptions relay, String symmetricKey, Expiry expiry, String str) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(relay, "relay");
        Intrinsics.checkNotNullParameter(symmetricKey, "symmetricKey");
        Intrinsics.checkNotNullParameter(expiry, "expiry");
        AppMetaData appMetaData = null;
        boolean z10 = false;
        this(topic, expiry, appMetaData, relay.getProtocol(), relay.getData(), new WalletConnectUri(topic, symmetricKey, relay, null, expiry, str, 8, null).toAbsoluteString(), z10, str, 68, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Pairing(@NotNull WalletConnectUri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        e topic = uri.getTopic();
        Expiry expiry = uri.getExpiry();
        this(topic, expiry == null ? new Expiry(Expiration.getPairingExpiry()) : expiry, null, uri.getRelay().getProtocol(), uri.getRelay().getData(), uri.toAbsoluteString(), false, uri.getMethods(), 68, null);
    }
}
