package com.reown.android.internal.common.json_rpc.domain.relay;

import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJD\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b%\u0010\r¨\u0006&"}, d2 = {"Lcom/reown/android/internal/common/json_rpc/domain/relay/Subscription;", "", "", "decryptedMessage", "encryptedMessage", "Lq8/e;", PushMessagingService.KEY_TOPIC, "", "publishedAt", "attestation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lq8/e;JLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lq8/e;", "component4", "()J", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Lq8/e;JLjava/lang/String;)Lcom/reown/android/internal/common/json_rpc/domain/relay/Subscription;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDecryptedMessage", "getEncryptedMessage", "Lq8/e;", "getTopic", "J", "getPublishedAt", "getAttestation", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Subscription {
    private final String attestation;

    @NotNull
    private final String decryptedMessage;

    @NotNull
    private final String encryptedMessage;
    private final long publishedAt;

    @NotNull
    private final q8.e topic;

    public Subscription(@NotNull String decryptedMessage, @NotNull String encryptedMessage, @NotNull q8.e topic, long j10, String str) {
        Intrinsics.checkNotNullParameter(decryptedMessage, "decryptedMessage");
        Intrinsics.checkNotNullParameter(encryptedMessage, "encryptedMessage");
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.decryptedMessage = decryptedMessage;
        this.encryptedMessage = encryptedMessage;
        this.topic = topic;
        this.publishedAt = j10;
        this.attestation = str;
    }

    public static /* synthetic */ Subscription copy$default(Subscription subscription, String str, String str2, q8.e eVar, long j10, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = subscription.decryptedMessage;
        }
        if ((i10 & 2) != 0) {
            str2 = subscription.encryptedMessage;
        }
        if ((i10 & 4) != 0) {
            eVar = subscription.topic;
        }
        if ((i10 & 8) != 0) {
            j10 = subscription.publishedAt;
        }
        if ((i10 & 16) != 0) {
            str3 = subscription.attestation;
        }
        String str4 = str3;
        q8.e eVar2 = eVar;
        return subscription.copy(str, str2, eVar2, j10, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDecryptedMessage() {
        return this.decryptedMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEncryptedMessage() {
        return this.encryptedMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final q8.e getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getPublishedAt() {
        return this.publishedAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAttestation() {
        return this.attestation;
    }

    @NotNull
    public final Subscription copy(@NotNull String decryptedMessage, @NotNull String encryptedMessage, @NotNull q8.e topic, long publishedAt, String attestation) {
        Intrinsics.checkNotNullParameter(decryptedMessage, "decryptedMessage");
        Intrinsics.checkNotNullParameter(encryptedMessage, "encryptedMessage");
        Intrinsics.checkNotNullParameter(topic, "topic");
        return new Subscription(decryptedMessage, encryptedMessage, topic, publishedAt, attestation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Subscription)) {
            return false;
        }
        Subscription subscription = (Subscription) other;
        return Intrinsics.areEqual(this.decryptedMessage, subscription.decryptedMessage) && Intrinsics.areEqual(this.encryptedMessage, subscription.encryptedMessage) && Intrinsics.areEqual(this.topic, subscription.topic) && this.publishedAt == subscription.publishedAt && Intrinsics.areEqual(this.attestation, subscription.attestation);
    }

    public final String getAttestation() {
        return this.attestation;
    }

    @NotNull
    public final String getDecryptedMessage() {
        return this.decryptedMessage;
    }

    @NotNull
    public final String getEncryptedMessage() {
        return this.encryptedMessage;
    }

    public final long getPublishedAt() {
        return this.publishedAt;
    }

    @NotNull
    public final q8.e getTopic() {
        return this.topic;
    }

    public int hashCode() {
        int iHashCode = ((((((this.decryptedMessage.hashCode() * 31) + this.encryptedMessage.hashCode()) * 31) + this.topic.hashCode()) * 31) + a2.k.a(this.publishedAt)) * 31;
        String str = this.attestation;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "Subscription(decryptedMessage=" + this.decryptedMessage + ", encryptedMessage=" + this.encryptedMessage + ", topic=" + this.topic + ", publishedAt=" + this.publishedAt + ", attestation=" + this.attestation + ")";
    }
}
