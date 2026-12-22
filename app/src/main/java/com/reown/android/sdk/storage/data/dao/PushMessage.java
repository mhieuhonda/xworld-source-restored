package com.reown.android.sdk.storage.data.dao;

import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/reown/android/sdk/storage/data/dao/PushMessage;", "", "id", "", PushMessagingService.KEY_TOPIC, PushMessagingService.KEY_BLOB, "tag", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getTopic", "getBlob", "getTag", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PushMessage {

    @NotNull
    private final String blob;

    @NotNull
    private final String id;
    private final long tag;

    @NotNull
    private final String topic;

    public PushMessage(@NotNull String id2, @NotNull String topic, @NotNull String blob, long j10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(blob, "blob");
        this.id = id2;
        this.topic = topic;
        this.blob = blob;
        this.tag = j10;
    }

    public static /* synthetic */ PushMessage copy$default(PushMessage pushMessage, String str, String str2, String str3, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pushMessage.id;
        }
        if ((i10 & 2) != 0) {
            str2 = pushMessage.topic;
        }
        if ((i10 & 4) != 0) {
            str3 = pushMessage.blob;
        }
        if ((i10 & 8) != 0) {
            j10 = pushMessage.tag;
        }
        String str4 = str3;
        return pushMessage.copy(str, str2, str4, j10);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBlob() {
        return this.blob;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getTag() {
        return this.tag;
    }

    @NotNull
    public final PushMessage copy(@NotNull String id2, @NotNull String topic, @NotNull String blob, long tag) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(blob, "blob");
        return new PushMessage(id2, topic, blob, tag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PushMessage)) {
            return false;
        }
        PushMessage pushMessage = (PushMessage) other;
        return Intrinsics.areEqual(this.id, pushMessage.id) && Intrinsics.areEqual(this.topic, pushMessage.topic) && Intrinsics.areEqual(this.blob, pushMessage.blob) && this.tag == pushMessage.tag;
    }

    @NotNull
    public final String getBlob() {
        return this.blob;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final long getTag() {
        return this.tag;
    }

    @NotNull
    public final String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.topic.hashCode()) * 31) + this.blob.hashCode()) * 31) + a2.k.a(this.tag);
    }

    @NotNull
    public String toString() {
        return "PushMessage(id=" + this.id + ", topic=" + this.topic + ", blob=" + this.blob + ", tag=" + this.tag + ")";
    }
}
