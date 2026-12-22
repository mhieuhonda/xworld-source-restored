package uniffi.yttrium;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\t\u001a\u00020\u0002HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000b\u001a\u00020\u0002HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\bJ'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\b\"\u0004\b\u001b\u0010\u001cR(\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001d\u0010\b\"\u0004\b\u001e\u0010\u001c\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006 "}, d2 = {"Luniffi/yttrium/StatusResponsePendingObject;", "", "Lkotlin/r;", "createdAt", "checkIn", "<init>", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-s-VKNKU", "()J", "component1", "component2-s-VKNKU", "component2", "copy-PWzV0Is", "(JJ)Luniffi/yttrium/StatusResponsePendingObject;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getCreatedAt-s-VKNKU", "setCreatedAt-VKZWuLQ", "(J)V", "getCheckIn-s-VKNKU", "setCheckIn-VKZWuLQ", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class StatusResponsePendingObject {
    private long checkIn;
    private long createdAt;

    public /* synthetic */ StatusResponsePendingObject(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    /* JADX INFO: renamed from: copy-PWzV0Is$default, reason: not valid java name */
    public static /* synthetic */ StatusResponsePendingObject m6777copyPWzV0Is$default(StatusResponsePendingObject statusResponsePendingObject, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = statusResponsePendingObject.createdAt;
        }
        if ((i10 & 2) != 0) {
            j11 = statusResponsePendingObject.checkIn;
        }
        return statusResponsePendingObject.m6780copyPWzV0Is(j10, j11);
    }

    /* JADX INFO: renamed from: component1-s-VKNKU, reason: not valid java name and from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component2-s-VKNKU, reason: not valid java name and from getter */
    public final long getCheckIn() {
        return this.checkIn;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-PWzV0Is, reason: not valid java name */
    public final StatusResponsePendingObject m6780copyPWzV0Is(long createdAt, long checkIn) {
        return new StatusResponsePendingObject(createdAt, checkIn, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StatusResponsePendingObject)) {
            return false;
        }
        StatusResponsePendingObject statusResponsePendingObject = (StatusResponsePendingObject) other;
        return this.createdAt == statusResponsePendingObject.createdAt && this.checkIn == statusResponsePendingObject.checkIn;
    }

    /* JADX INFO: renamed from: getCheckIn-s-VKNKU, reason: not valid java name */
    public final long m6781getCheckInsVKNKU() {
        return this.checkIn;
    }

    /* JADX INFO: renamed from: getCreatedAt-s-VKNKU, reason: not valid java name */
    public final long m6782getCreatedAtsVKNKU() {
        return this.createdAt;
    }

    public int hashCode() {
        return (r.m5000hashCodeimpl(this.createdAt) * 31) + r.m5000hashCodeimpl(this.checkIn);
    }

    /* JADX INFO: renamed from: setCheckIn-VKZWuLQ, reason: not valid java name */
    public final void m6783setCheckInVKZWuLQ(long j10) {
        this.checkIn = j10;
    }

    /* JADX INFO: renamed from: setCreatedAt-VKZWuLQ, reason: not valid java name */
    public final void m6784setCreatedAtVKZWuLQ(long j10) {
        this.createdAt = j10;
    }

    @NotNull
    public String toString() {
        return "StatusResponsePendingObject(createdAt=" + r.m5001toStringimpl(this.createdAt) + ", checkIn=" + r.m5001toStringimpl(this.checkIn) + ")";
    }

    private StatusResponsePendingObject(long j10, long j11) {
        this.createdAt = j10;
        this.checkIn = j11;
    }
}
