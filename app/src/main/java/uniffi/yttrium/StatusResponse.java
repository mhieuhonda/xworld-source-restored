package uniffi.yttrium;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00032\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Luniffi/yttrium/StatusResponse;", "", "()V", "Companion", AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_COMPLETED, "Error", "Pending", "Luniffi/yttrium/StatusResponse$Completed;", "Luniffi/yttrium/StatusResponse$Error;", "Luniffi/yttrium/StatusResponse$Pending;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class StatusResponse {

    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Luniffi/yttrium/StatusResponse$Completed;", "Luniffi/yttrium/StatusResponse;", "v1", "Luniffi/yttrium/StatusResponseCompleted;", "(Luniffi/yttrium/StatusResponseCompleted;)V", "getV1", "()Luniffi/yttrium/StatusResponseCompleted;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Completed extends StatusResponse {

        @NotNull
        private final StatusResponseCompleted v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Completed(@NotNull StatusResponseCompleted v12) {
            super(null);
            Intrinsics.checkNotNullParameter(v12, "v1");
            this.v1 = v12;
        }

        public static /* synthetic */ Completed copy$default(Completed completed, StatusResponseCompleted statusResponseCompleted, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                statusResponseCompleted = completed.v1;
            }
            return completed.copy(statusResponseCompleted);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StatusResponseCompleted getV1() {
            return this.v1;
        }

        @NotNull
        public final Completed copy(@NotNull StatusResponseCompleted v12) {
            Intrinsics.checkNotNullParameter(v12, "v1");
            return new Completed(v12);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Completed) && Intrinsics.areEqual(this.v1, ((Completed) other).v1);
        }

        @NotNull
        public final StatusResponseCompleted getV1() {
            return this.v1;
        }

        public int hashCode() {
            return this.v1.hashCode();
        }

        @NotNull
        public String toString() {
            return "Completed(v1=" + this.v1 + ")";
        }
    }

    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Luniffi/yttrium/StatusResponse$Error;", "Luniffi/yttrium/StatusResponse;", "v1", "Luniffi/yttrium/StatusResponseError;", "(Luniffi/yttrium/StatusResponseError;)V", "getV1", "()Luniffi/yttrium/StatusResponseError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Error extends StatusResponse {

        @NotNull
        private final StatusResponseError v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull StatusResponseError v12) {
            super(null);
            Intrinsics.checkNotNullParameter(v12, "v1");
            this.v1 = v12;
        }

        public static /* synthetic */ Error copy$default(Error error, StatusResponseError statusResponseError, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                statusResponseError = error.v1;
            }
            return error.copy(statusResponseError);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StatusResponseError getV1() {
            return this.v1;
        }

        @NotNull
        public final Error copy(@NotNull StatusResponseError v12) {
            Intrinsics.checkNotNullParameter(v12, "v1");
            return new Error(v12);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.v1, ((Error) other).v1);
        }

        @NotNull
        public final StatusResponseError getV1() {
            return this.v1;
        }

        public int hashCode() {
            return this.v1.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(v1=" + this.v1 + ")";
        }
    }

    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Luniffi/yttrium/StatusResponse$Pending;", "Luniffi/yttrium/StatusResponse;", "v1", "Luniffi/yttrium/StatusResponsePendingObject;", "(Luniffi/yttrium/StatusResponsePendingObject;)V", "getV1", "()Luniffi/yttrium/StatusResponsePendingObject;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Pending extends StatusResponse {

        @NotNull
        private final StatusResponsePendingObject v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Pending(@NotNull StatusResponsePendingObject v12) {
            super(null);
            Intrinsics.checkNotNullParameter(v12, "v1");
            this.v1 = v12;
        }

        public static /* synthetic */ Pending copy$default(Pending pending, StatusResponsePendingObject statusResponsePendingObject, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                statusResponsePendingObject = pending.v1;
            }
            return pending.copy(statusResponsePendingObject);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StatusResponsePendingObject getV1() {
            return this.v1;
        }

        @NotNull
        public final Pending copy(@NotNull StatusResponsePendingObject v12) {
            Intrinsics.checkNotNullParameter(v12, "v1");
            return new Pending(v12);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Pending) && Intrinsics.areEqual(this.v1, ((Pending) other).v1);
        }

        @NotNull
        public final StatusResponsePendingObject getV1() {
            return this.v1;
        }

        public int hashCode() {
            return this.v1.hashCode();
        }

        @NotNull
        public String toString() {
            return "Pending(v1=" + this.v1 + ")";
        }
    }

    public /* synthetic */ StatusResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private StatusResponse() {
    }
}
