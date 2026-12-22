package uniffi.yttrium;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00060\u0001j\u0002`\u0002:\u0004\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0003\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, d2 = {"Luniffi/yttrium/WaitForSuccessException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "ErrorHandler", "Status", "StatusResponseException", "StatusResponsePending", "Luniffi/yttrium/WaitForSuccessException$Status;", "Luniffi/yttrium/WaitForSuccessException$StatusResponseException;", "Luniffi/yttrium/WaitForSuccessException$StatusResponsePending;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class WaitForSuccessException extends Exception {

    /* JADX INFO: renamed from: ErrorHandler, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: uniffi.yttrium.WaitForSuccessException$ErrorHandler, reason: from kotlin metadata */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Luniffi/yttrium/WaitForSuccessException$ErrorHandler;", "Luniffi/yttrium/UniffiRustCallStatusErrorHandler;", "Luniffi/yttrium/WaitForSuccessException;", "()V", "lift", "error_buf", "Luniffi/yttrium/RustBuffer$ByValue;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements UniffiRustCallStatusErrorHandler<WaitForSuccessException> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // uniffi.yttrium.UniffiRustCallStatusErrorHandler
        @NotNull
        public WaitForSuccessException lift(@NotNull RustBuffer.ByValue error_buf) {
            Intrinsics.checkNotNullParameter(error_buf, "error_buf");
            return (WaitForSuccessException) FfiConverterTypeWaitForSuccessError.INSTANCE.lift2(error_buf);
        }
    }

    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Luniffi/yttrium/WaitForSuccessException$Status;", "Luniffi/yttrium/WaitForSuccessException;", "v1", "Luniffi/yttrium/StatusException;", "(Luniffi/yttrium/StatusException;)V", "message", "", "getMessage", "()Ljava/lang/String;", "getV1", "()Luniffi/yttrium/StatusException;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Status extends WaitForSuccessException {

        @NotNull
        private final StatusException v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Status(@NotNull StatusException v12) {
            super(null);
            Intrinsics.checkNotNullParameter(v12, "v1");
            this.v1 = v12;
        }

        @Override // java.lang.Throwable
        @NotNull
        public String getMessage() {
            return "v1=" + this.v1;
        }

        @NotNull
        public final StatusException getV1() {
            return this.v1;
        }
    }

    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Luniffi/yttrium/WaitForSuccessException$StatusResponseException;", "Luniffi/yttrium/WaitForSuccessException;", "v1", "Luniffi/yttrium/StatusResponseError;", "(Luniffi/yttrium/StatusResponseError;)V", "message", "", "getMessage", "()Ljava/lang/String;", "getV1", "()Luniffi/yttrium/StatusResponseError;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class StatusResponseException extends WaitForSuccessException {

        @NotNull
        private final StatusResponseError v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StatusResponseException(@NotNull StatusResponseError v12) {
            super(null);
            Intrinsics.checkNotNullParameter(v12, "v1");
            this.v1 = v12;
        }

        @Override // java.lang.Throwable
        @NotNull
        public String getMessage() {
            return "v1=" + this.v1;
        }

        @NotNull
        public final StatusResponseError getV1() {
            return this.v1;
        }
    }

    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Luniffi/yttrium/WaitForSuccessException$StatusResponsePending;", "Luniffi/yttrium/WaitForSuccessException;", "v1", "Luniffi/yttrium/StatusResponsePendingObject;", "(Luniffi/yttrium/StatusResponsePendingObject;)V", "message", "", "getMessage", "()Ljava/lang/String;", "getV1", "()Luniffi/yttrium/StatusResponsePendingObject;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class StatusResponsePending extends WaitForSuccessException {

        @NotNull
        private final StatusResponsePendingObject v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StatusResponsePending(@NotNull StatusResponsePendingObject v12) {
            super(null);
            Intrinsics.checkNotNullParameter(v12, "v1");
            this.v1 = v12;
        }

        @Override // java.lang.Throwable
        @NotNull
        public String getMessage() {
            return "v1=" + this.v1;
        }

        @NotNull
        public final StatusResponsePendingObject getV1() {
            return this.v1;
        }
    }

    public /* synthetic */ WaitForSuccessException(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private WaitForSuccessException() {
    }
}
