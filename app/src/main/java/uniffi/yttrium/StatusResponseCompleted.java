package uniffi.yttrium;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\u00020\u0002HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\u0019\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"Luniffi/yttrium/StatusResponseCompleted;", "", "Lkotlin/r;", "createdAt", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-s-VKNKU", "()J", "component1", "copy-VKZWuLQ", "(J)Luniffi/yttrium/StatusResponseCompleted;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getCreatedAt-s-VKNKU", "setCreatedAt-VKZWuLQ", "(J)V", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class StatusResponseCompleted {
    private long createdAt;

    public /* synthetic */ StatusResponseCompleted(long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10);
    }

    /* JADX INFO: renamed from: copy-VKZWuLQ$default, reason: not valid java name */
    public static /* synthetic */ StatusResponseCompleted m6767copyVKZWuLQ$default(StatusResponseCompleted statusResponseCompleted, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = statusResponseCompleted.createdAt;
        }
        return statusResponseCompleted.m6769copyVKZWuLQ(j10);
    }

    /* JADX INFO: renamed from: component1-s-VKNKU, reason: not valid java name and from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-VKZWuLQ, reason: not valid java name */
    public final StatusResponseCompleted m6769copyVKZWuLQ(long createdAt) {
        return new StatusResponseCompleted(createdAt, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StatusResponseCompleted) && this.createdAt == ((StatusResponseCompleted) other).createdAt;
    }

    /* JADX INFO: renamed from: getCreatedAt-s-VKNKU, reason: not valid java name */
    public final long m6770getCreatedAtsVKNKU() {
        return this.createdAt;
    }

    public int hashCode() {
        return r.m5000hashCodeimpl(this.createdAt);
    }

    /* JADX INFO: renamed from: setCreatedAt-VKZWuLQ, reason: not valid java name */
    public final void m6771setCreatedAtVKZWuLQ(long j10) {
        this.createdAt = j10;
    }

    @NotNull
    public String toString() {
        return "StatusResponseCompleted(createdAt=" + r.m5001toStringimpl(this.createdAt) + ")";
    }

    private StatusResponseCompleted(long j10) {
        this.createdAt = j10;
    }
}
