package io.adjoe.sdk.internal;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u0000 82\u00020\u0001:\u00029:BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0013Jf\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0013J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0017R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0019R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b4\u00102\u001a\u0004\b5\u0010\u0019R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b6\u0010(\u001a\u0004\b7\u0010\u0013¨\u0006;"}, d2 = {"Lio/adjoe/sdk/internal/TimedRewardMultiplierEvent;", "", "", "eventName", "", "multiplierFactorPercentage", "multiplierLevels", "description", "Lio/adjoe/sdk/internal/TimedRewardMultiplierEvent$Status;", "status", "Ljava/util/Date;", "activatedAt", "lastUsedAt", "usedLevels", "<init>", "(Ljava/lang/String;IILjava/lang/String;Lio/adjoe/sdk/internal/TimedRewardMultiplierEvent$Status;Ljava/util/Date;Ljava/util/Date;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "()Lio/adjoe/sdk/internal/TimedRewardMultiplierEvent$Status;", "component6", "()Ljava/util/Date;", "component7", "component8", "copy", "(Ljava/lang/String;IILjava/lang/String;Lio/adjoe/sdk/internal/TimedRewardMultiplierEvent$Status;Ljava/util/Date;Ljava/util/Date;I)Lio/adjoe/sdk/internal/TimedRewardMultiplierEvent;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getEventName", "b", "I", "getMultiplierFactorPercentage", "c", "getMultiplierLevels", "d", "getDescription", "e", "Lio/adjoe/sdk/internal/TimedRewardMultiplierEvent$Status;", "getStatus", "f", "Ljava/util/Date;", "getActivatedAt", "g", "getLastUsedAt", "h", "getUsedLevels", "Companion", "io/adjoe/sdk/internal/m", "Status", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class TimedRewardMultiplierEvent {

    @NotNull
    public static final m Companion = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String eventName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final int multiplierFactorPercentage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final int multiplierLevels;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final String description;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final Status status;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final Date activatedAt;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final Date lastUsedAt;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final int usedLevels;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lio/adjoe/sdk/internal/TimedRewardMultiplierEvent$Status;", "", "", "a", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "value", "Companion", "io/adjoe/sdk/internal/n", "ACTIVE", "FINISHED", "PENDING", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Status {
        public static final Status ACTIVE;

        @NotNull
        public static final n Companion;
        public static final Status FINISHED;
        public static final Status PENDING;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ Status[] f27787b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ kotlin.enums.a f27788c;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final String value;

        static {
            Status status = new Status("ACTIVE", 0, "Active");
            ACTIVE = status;
            Status status2 = new Status("FINISHED", 1, "Finished");
            FINISHED = status2;
            Status status3 = new Status("PENDING", 2, "Pending");
            PENDING = status3;
            Status[] statusArr = {status, status2, status3};
            f27787b = statusArr;
            f27788c = kotlin.enums.b.enumEntries(statusArr);
            Companion = new n();
        }

        public Status(String str, int i10, String str2) {
            this.value = str2;
        }

        @NotNull
        public static kotlin.enums.a getEntries() {
            return f27788c;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) f27787b.clone();
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public TimedRewardMultiplierEvent(@NotNull String eventName, int i10, int i11, @NotNull String description, Status status, Date date, Date date2, int i12) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(description, "description");
        this.eventName = eventName;
        this.multiplierFactorPercentage = i10;
        this.multiplierLevels = i11;
        this.description = description;
        this.status = status;
        this.activatedAt = date;
        this.lastUsedAt = date2;
        this.usedLevels = i12;
    }

    public static /* synthetic */ TimedRewardMultiplierEvent copy$default(TimedRewardMultiplierEvent timedRewardMultiplierEvent, String str, int i10, int i11, String str2, Status status, Date date, Date date2, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = timedRewardMultiplierEvent.eventName;
        }
        if ((i13 & 2) != 0) {
            i10 = timedRewardMultiplierEvent.multiplierFactorPercentage;
        }
        if ((i13 & 4) != 0) {
            i11 = timedRewardMultiplierEvent.multiplierLevels;
        }
        if ((i13 & 8) != 0) {
            str2 = timedRewardMultiplierEvent.description;
        }
        if ((i13 & 16) != 0) {
            status = timedRewardMultiplierEvent.status;
        }
        if ((i13 & 32) != 0) {
            date = timedRewardMultiplierEvent.activatedAt;
        }
        if ((i13 & 64) != 0) {
            date2 = timedRewardMultiplierEvent.lastUsedAt;
        }
        if ((i13 & 128) != 0) {
            i12 = timedRewardMultiplierEvent.usedLevels;
        }
        Date date3 = date2;
        int i14 = i12;
        Status status2 = status;
        Date date4 = date;
        return timedRewardMultiplierEvent.copy(str, i10, i11, str2, status2, date4, date3, i14);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMultiplierFactorPercentage() {
        return this.multiplierFactorPercentage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMultiplierLevels() {
        return this.multiplierLevels;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getActivatedAt() {
        return this.activatedAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Date getLastUsedAt() {
        return this.lastUsedAt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getUsedLevels() {
        return this.usedLevels;
    }

    @NotNull
    public final TimedRewardMultiplierEvent copy(@NotNull String eventName, int multiplierFactorPercentage, int multiplierLevels, @NotNull String description, Status status, Date activatedAt, Date lastUsedAt, int usedLevels) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(description, "description");
        return new TimedRewardMultiplierEvent(eventName, multiplierFactorPercentage, multiplierLevels, description, status, activatedAt, lastUsedAt, usedLevels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimedRewardMultiplierEvent)) {
            return false;
        }
        TimedRewardMultiplierEvent timedRewardMultiplierEvent = (TimedRewardMultiplierEvent) other;
        return Intrinsics.areEqual(this.eventName, timedRewardMultiplierEvent.eventName) && this.multiplierFactorPercentage == timedRewardMultiplierEvent.multiplierFactorPercentage && this.multiplierLevels == timedRewardMultiplierEvent.multiplierLevels && Intrinsics.areEqual(this.description, timedRewardMultiplierEvent.description) && this.status == timedRewardMultiplierEvent.status && Intrinsics.areEqual(this.activatedAt, timedRewardMultiplierEvent.activatedAt) && Intrinsics.areEqual(this.lastUsedAt, timedRewardMultiplierEvent.lastUsedAt) && this.usedLevels == timedRewardMultiplierEvent.usedLevels;
    }

    public final Date getActivatedAt() {
        return this.activatedAt;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    public final Date getLastUsedAt() {
        return this.lastUsedAt;
    }

    public final int getMultiplierFactorPercentage() {
        return this.multiplierFactorPercentage;
    }

    public final int getMultiplierLevels() {
        return this.multiplierLevels;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final int getUsedLevels() {
        return this.usedLevels;
    }

    public int hashCode() {
        int iHashCode = (this.description.hashCode() + ((this.multiplierLevels + ((this.multiplierFactorPercentage + (this.eventName.hashCode() * 31)) * 31)) * 31)) * 31;
        Status status = this.status;
        int iHashCode2 = (iHashCode + (status == null ? 0 : status.hashCode())) * 31;
        Date date = this.activatedAt;
        int iHashCode3 = (iHashCode2 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.lastUsedAt;
        return this.usedLevels + ((iHashCode3 + (date2 != null ? date2.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        return "TimedRewardMultiplierEvent(eventName=" + this.eventName + ", multiplierFactorPercentage=" + this.multiplierFactorPercentage + ", multiplierLevels=" + this.multiplierLevels + ", description=" + this.description + ", status=" + this.status + ", activatedAt=" + this.activatedAt + ", lastUsedAt=" + this.lastUsedAt + ", usedLevels=" + this.usedLevels + ')';
    }
}
