package uniffi.yttrium;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00032\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Luniffi/yttrium/PrepareDetailedResponse;", "", "()V", "Companion", "Error", "Success", "Luniffi/yttrium/PrepareDetailedResponse$Error;", "Luniffi/yttrium/PrepareDetailedResponse$Success;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class PrepareDetailedResponse {

    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Luniffi/yttrium/PrepareDetailedResponse$Error;", "Luniffi/yttrium/PrepareDetailedResponse;", "v1", "Luniffi/yttrium/PrepareResponseError;", "(Luniffi/yttrium/PrepareResponseError;)V", "getV1", "()Luniffi/yttrium/PrepareResponseError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Error extends PrepareDetailedResponse {

        @NotNull
        private final PrepareResponseError v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull PrepareResponseError v12) {
            super(null);
            Intrinsics.checkNotNullParameter(v12, "v1");
            this.v1 = v12;
        }

        public static /* synthetic */ Error copy$default(Error error, PrepareResponseError prepareResponseError, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                prepareResponseError = error.v1;
            }
            return error.copy(prepareResponseError);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PrepareResponseError getV1() {
            return this.v1;
        }

        @NotNull
        public final Error copy(@NotNull PrepareResponseError v12) {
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
        public final PrepareResponseError getV1() {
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

    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Luniffi/yttrium/PrepareDetailedResponse$Success;", "Luniffi/yttrium/PrepareDetailedResponse;", "v1", "Luniffi/yttrium/PrepareDetailedResponseSuccess;", "(Luniffi/yttrium/PrepareDetailedResponseSuccess;)V", "getV1", "()Luniffi/yttrium/PrepareDetailedResponseSuccess;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Success extends PrepareDetailedResponse {

        @NotNull
        private final PrepareDetailedResponseSuccess v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull PrepareDetailedResponseSuccess v12) {
            super(null);
            Intrinsics.checkNotNullParameter(v12, "v1");
            this.v1 = v12;
        }

        public static /* synthetic */ Success copy$default(Success success, PrepareDetailedResponseSuccess prepareDetailedResponseSuccess, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                prepareDetailedResponseSuccess = success.v1;
            }
            return success.copy(prepareDetailedResponseSuccess);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PrepareDetailedResponseSuccess getV1() {
            return this.v1;
        }

        @NotNull
        public final Success copy(@NotNull PrepareDetailedResponseSuccess v12) {
            Intrinsics.checkNotNullParameter(v12, "v1");
            return new Success(v12);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.v1, ((Success) other).v1);
        }

        @NotNull
        public final PrepareDetailedResponseSuccess getV1() {
            return this.v1;
        }

        public int hashCode() {
            return this.v1.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(v1=" + this.v1 + ")";
        }
    }

    public /* synthetic */ PrepareDetailedResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PrepareDetailedResponse() {
    }
}
