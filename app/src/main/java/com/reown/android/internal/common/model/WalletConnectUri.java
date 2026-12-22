package com.reown.android.internal.common.model;

import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.e;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0010J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0010JP\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0010J\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010\u0017R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b-\u0010\u0010R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b/\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b0\u0010\u0010¨\u00061"}, d2 = {"Lcom/reown/android/internal/common/model/WalletConnectUri;", "", "Lq8/e;", PushMessagingService.KEY_TOPIC, "Lcom/reown/android/internal/common/model/SymmetricKey;", "symKey", "Lcom/reown/android/internal/common/model/RelayProtocolOptions;", "relay", "", "version", "Lcom/reown/android/internal/common/model/Expiry;", "expiry", "methods", "<init>", "(Lq8/e;Ljava/lang/String;Lcom/reown/android/internal/common/model/RelayProtocolOptions;Ljava/lang/String;Lcom/reown/android/internal/common/model/Expiry;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getQuery", "()Ljava/lang/String;", "toAbsoluteString", "component1", "()Lq8/e;", "component2-C2wS6ak", "component2", "component3", "()Lcom/reown/android/internal/common/model/RelayProtocolOptions;", "component4", "component5", "()Lcom/reown/android/internal/common/model/Expiry;", "component6", "copy-lRgxgew", "(Lq8/e;Ljava/lang/String;Lcom/reown/android/internal/common/model/RelayProtocolOptions;Ljava/lang/String;Lcom/reown/android/internal/common/model/Expiry;Ljava/lang/String;)Lcom/reown/android/internal/common/model/WalletConnectUri;", "copy", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lq8/e;", "getTopic", "Ljava/lang/String;", "getSymKey-C2wS6ak", "Lcom/reown/android/internal/common/model/RelayProtocolOptions;", "getRelay", "getVersion", "Lcom/reown/android/internal/common/model/Expiry;", "getExpiry", "getMethods", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WalletConnectUri {
    private final Expiry expiry;
    private final String methods;

    @NotNull
    private final RelayProtocolOptions relay;

    @NotNull
    private final String symKey;

    @NotNull
    private final e topic;

    @NotNull
    private final String version;

    public /* synthetic */ WalletConnectUri(e eVar, String str, RelayProtocolOptions relayProtocolOptions, String str2, Expiry expiry, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, str, relayProtocolOptions, str2, expiry, str3);
    }

    /* JADX INFO: renamed from: copy-lRgxgew$default, reason: not valid java name */
    public static /* synthetic */ WalletConnectUri m4295copylRgxgew$default(WalletConnectUri walletConnectUri, e eVar, String str, RelayProtocolOptions relayProtocolOptions, String str2, Expiry expiry, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = walletConnectUri.topic;
        }
        if ((i10 & 2) != 0) {
            str = walletConnectUri.symKey;
        }
        if ((i10 & 4) != 0) {
            relayProtocolOptions = walletConnectUri.relay;
        }
        if ((i10 & 8) != 0) {
            str2 = walletConnectUri.version;
        }
        if ((i10 & 16) != 0) {
            expiry = walletConnectUri.expiry;
        }
        if ((i10 & 32) != 0) {
            str3 = walletConnectUri.methods;
        }
        Expiry expiry2 = expiry;
        String str4 = str3;
        return walletConnectUri.m4297copylRgxgew(eVar, str, relayProtocolOptions, str2, expiry2, str4);
    }

    private final String getQuery() {
        String str = "relay-protocol=" + this.relay.getProtocol();
        if (this.relay.getData() != null) {
            str = str + "&relay-data=" + this.relay.getData();
        }
        Expiry expiry = this.expiry;
        if (expiry != null) {
            str = str + "&expiryTimestamp=" + expiry.getSeconds();
        }
        String str2 = this.methods;
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        return str + "&methods=" + this.methods;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final e getTopic() {
        return this.topic;
    }

    @NotNull
    /* JADX INFO: renamed from: component2-C2wS6ak, reason: not valid java name and from getter */
    public final String getSymKey() {
        return this.symKey;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RelayProtocolOptions getRelay() {
        return this.relay;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Expiry getExpiry() {
        return this.expiry;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMethods() {
        return this.methods;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-lRgxgew, reason: not valid java name */
    public final WalletConnectUri m4297copylRgxgew(@NotNull e topic, @NotNull String symKey, @NotNull RelayProtocolOptions relay, @NotNull String version, Expiry expiry, String methods) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(symKey, "symKey");
        Intrinsics.checkNotNullParameter(relay, "relay");
        Intrinsics.checkNotNullParameter(version, "version");
        return new WalletConnectUri(topic, symKey, relay, version, expiry, methods, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletConnectUri)) {
            return false;
        }
        WalletConnectUri walletConnectUri = (WalletConnectUri) other;
        return Intrinsics.areEqual(this.topic, walletConnectUri.topic) && SymmetricKey.m4283equalsimpl0(this.symKey, walletConnectUri.symKey) && Intrinsics.areEqual(this.relay, walletConnectUri.relay) && Intrinsics.areEqual(this.version, walletConnectUri.version) && Intrinsics.areEqual(this.expiry, walletConnectUri.expiry) && Intrinsics.areEqual(this.methods, walletConnectUri.methods);
    }

    public final Expiry getExpiry() {
        return this.expiry;
    }

    public final String getMethods() {
        return this.methods;
    }

    @NotNull
    public final RelayProtocolOptions getRelay() {
        return this.relay;
    }

    @NotNull
    /* JADX INFO: renamed from: getSymKey-C2wS6ak, reason: not valid java name */
    public final String m4298getSymKeyC2wS6ak() {
        return this.symKey;
    }

    @NotNull
    public final e getTopic() {
        return this.topic;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = ((((((this.topic.hashCode() * 31) + SymmetricKey.m4285hashCodeimpl(this.symKey)) * 31) + this.relay.hashCode()) * 31) + this.version.hashCode()) * 31;
        Expiry expiry = this.expiry;
        int iHashCode2 = (iHashCode + (expiry == null ? 0 : expiry.hashCode())) * 31;
        String str = this.methods;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toAbsoluteString() {
        return "wc:" + this.topic.getValue() + "@" + this.version + "?" + getQuery() + "&symKey=" + this.symKey;
    }

    @NotNull
    public String toString() {
        return "WalletConnectUri(topic=" + this.topic + ", symKey=" + SymmetricKey.m4286toStringimpl(this.symKey) + ", relay=" + this.relay + ", version=" + this.version + ", expiry=" + this.expiry + ", methods=" + this.methods + ")";
    }

    private WalletConnectUri(e topic, String symKey, RelayProtocolOptions relay, String version, Expiry expiry, String str) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(symKey, "symKey");
        Intrinsics.checkNotNullParameter(relay, "relay");
        Intrinsics.checkNotNullParameter(version, "version");
        this.topic = topic;
        this.symKey = symKey;
        this.relay = relay;
        this.version = version;
        this.expiry = expiry;
        this.methods = str;
    }

    public /* synthetic */ WalletConnectUri(e eVar, String str, RelayProtocolOptions relayProtocolOptions, String str2, Expiry expiry, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, str, relayProtocolOptions, (i10 & 8) != 0 ? "2" : str2, expiry, str3, null);
    }
}
