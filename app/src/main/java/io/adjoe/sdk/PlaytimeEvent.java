package io.adjoe.sdk;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lio/adjoe/sdk/PlaytimeEvent;", "", "", "name", "", "occurredAt", "<init>", "(Ljava/lang/String;J)V", "component1", "()Ljava/lang/String;", "component2", "()J", "copy", "(Ljava/lang/String;J)Lio/adjoe/sdk/PlaytimeEvent;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getName", "b", "J", "getOccurredAt", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlaytimeEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final long occurredAt;

    public PlaytimeEvent(@NotNull String name, long j10) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.occurredAt = j10;
    }

    public static /* synthetic */ PlaytimeEvent copy$default(PlaytimeEvent playtimeEvent, String str, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = playtimeEvent.name;
        }
        if ((i10 & 2) != 0) {
            j10 = playtimeEvent.occurredAt;
        }
        return playtimeEvent.copy(str, j10);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getOccurredAt() {
        return this.occurredAt;
    }

    @NotNull
    public final PlaytimeEvent copy(@NotNull String name, long occurredAt) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new PlaytimeEvent(name, occurredAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaytimeEvent)) {
            return false;
        }
        PlaytimeEvent playtimeEvent = (PlaytimeEvent) other;
        return Intrinsics.areEqual(this.name, playtimeEvent.name) && this.occurredAt == playtimeEvent.occurredAt;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final long getOccurredAt() {
        return this.occurredAt;
    }

    public int hashCode() {
        return a2.k.a(this.occurredAt) + (this.name.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "PlaytimeEvent(name=" + this.name + ", occurredAt=" + this.occurredAt + ')';
    }
}
