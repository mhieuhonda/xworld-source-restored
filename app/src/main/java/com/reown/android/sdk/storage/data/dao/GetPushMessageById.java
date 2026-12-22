package com.reown.android.sdk.storage.data.dao;

import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/reown/android/sdk/storage/data/dao/GetPushMessageById;", "", "id", "", PushMessagingService.KEY_TOPIC, PushMessagingService.KEY_BLOB, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTopic", "getBlob", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetPushMessageById {

    @NotNull
    private final String blob;

    @NotNull
    private final String id;

    @NotNull
    private final String topic;

    public GetPushMessageById(@NotNull String id2, @NotNull String topic, @NotNull String blob) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(blob, "blob");
        this.id = id2;
        this.topic = topic;
        this.blob = blob;
    }

    public static /* synthetic */ GetPushMessageById copy$default(GetPushMessageById getPushMessageById, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = getPushMessageById.id;
        }
        if ((i10 & 2) != 0) {
            str2 = getPushMessageById.topic;
        }
        if ((i10 & 4) != 0) {
            str3 = getPushMessageById.blob;
        }
        return getPushMessageById.copy(str, str2, str3);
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

    @NotNull
    public final GetPushMessageById copy(@NotNull String id2, @NotNull String topic, @NotNull String blob) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(blob, "blob");
        return new GetPushMessageById(id2, topic, blob);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetPushMessageById)) {
            return false;
        }
        GetPushMessageById getPushMessageById = (GetPushMessageById) other;
        return Intrinsics.areEqual(this.id, getPushMessageById.id) && Intrinsics.areEqual(this.topic, getPushMessageById.topic) && Intrinsics.areEqual(this.blob, getPushMessageById.blob);
    }

    @NotNull
    public final String getBlob() {
        return this.blob;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.topic.hashCode()) * 31) + this.blob.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetPushMessageById(id=" + this.id + ", topic=" + this.topic + ", blob=" + this.blob + ")";
    }
}
