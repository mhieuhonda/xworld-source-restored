package uniffi.yttrium;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\u00020\u0002HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001f\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006!"}, d2 = {"Luniffi/yttrium/StatusResponseError;", "", "Lkotlin/r;", "createdAt", "", "error", "<init>", "(JLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-s-VKNKU", "()J", "component1", "component2", "()Ljava/lang/String;", "copy-4PLdz1A", "(JLjava/lang/String;)Luniffi/yttrium/StatusResponseError;", "copy", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getCreatedAt-s-VKNKU", "setCreatedAt-VKZWuLQ", "(J)V", "Ljava/lang/String;", "getError", "setError", "(Ljava/lang/String;)V", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class StatusResponseError {
    private long createdAt;

    @NotNull
    private String error;

    public /* synthetic */ StatusResponseError(long j10, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, str);
    }

    /* JADX INFO: renamed from: copy-4PLdz1A$default, reason: not valid java name */
    public static /* synthetic */ StatusResponseError m6772copy4PLdz1A$default(StatusResponseError statusResponseError, long j10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = statusResponseError.createdAt;
        }
        if ((i10 & 2) != 0) {
            str = statusResponseError.error;
        }
        return statusResponseError.m6774copy4PLdz1A(j10, str);
    }

    /* JADX INFO: renamed from: component1-s-VKNKU, reason: not valid java name and from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getError() {
        return this.error;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-4PLdz1A, reason: not valid java name */
    public final StatusResponseError m6774copy4PLdz1A(long createdAt, @NotNull String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        return new StatusResponseError(createdAt, error, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StatusResponseError)) {
            return false;
        }
        StatusResponseError statusResponseError = (StatusResponseError) other;
        return this.createdAt == statusResponseError.createdAt && Intrinsics.areEqual(this.error, statusResponseError.error);
    }

    /* JADX INFO: renamed from: getCreatedAt-s-VKNKU, reason: not valid java name */
    public final long m6775getCreatedAtsVKNKU() {
        return this.createdAt;
    }

    @NotNull
    public final String getError() {
        return this.error;
    }

    public int hashCode() {
        return (r.m5000hashCodeimpl(this.createdAt) * 31) + this.error.hashCode();
    }

    /* JADX INFO: renamed from: setCreatedAt-VKZWuLQ, reason: not valid java name */
    public final void m6776setCreatedAtVKZWuLQ(long j10) {
        this.createdAt = j10;
    }

    public final void setError(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.error = str;
    }

    @NotNull
    public String toString() {
        return "StatusResponseError(createdAt=" + r.m5001toStringimpl(this.createdAt) + ", error=" + this.error + ")";
    }

    private StatusResponseError(long j10, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.createdAt = j10;
        this.error = error;
    }
}
