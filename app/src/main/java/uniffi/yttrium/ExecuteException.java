package uniffi.yttrium;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00060\u0001j\u0002`\u0002:\u0002\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0003\u0082\u0001\u0001\u0006¨\u0006\u0007"}, d2 = {"Luniffi/yttrium/ExecuteException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "ErrorHandler", "WithOrchestrationId", "Luniffi/yttrium/ExecuteException$WithOrchestrationId;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class ExecuteException extends Exception {

    /* JADX INFO: renamed from: ErrorHandler, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: uniffi.yttrium.ExecuteException$ErrorHandler, reason: from kotlin metadata */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Luniffi/yttrium/ExecuteException$ErrorHandler;", "Luniffi/yttrium/UniffiRustCallStatusErrorHandler;", "Luniffi/yttrium/ExecuteException;", "()V", "lift", "error_buf", "Luniffi/yttrium/RustBuffer$ByValue;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements UniffiRustCallStatusErrorHandler<ExecuteException> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // uniffi.yttrium.UniffiRustCallStatusErrorHandler
        @NotNull
        public ExecuteException lift(@NotNull RustBuffer.ByValue error_buf) {
            Intrinsics.checkNotNullParameter(error_buf, "error_buf");
            return (ExecuteException) FfiConverterTypeExecuteError.INSTANCE.lift2(error_buf);
        }
    }

    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Luniffi/yttrium/ExecuteException$WithOrchestrationId;", "Luniffi/yttrium/ExecuteException;", "orchestrationId", "", "reason", "Luniffi/yttrium/ExecuteErrorReason;", "(Ljava/lang/String;Luniffi/yttrium/ExecuteErrorReason;)V", "message", "getMessage", "()Ljava/lang/String;", "getOrchestrationId", "getReason", "()Luniffi/yttrium/ExecuteErrorReason;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class WithOrchestrationId extends ExecuteException {

        @NotNull
        private final String orchestrationId;

        @NotNull
        private final ExecuteErrorReason reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WithOrchestrationId(@NotNull String orchestrationId, @NotNull ExecuteErrorReason reason) {
            super(null);
            Intrinsics.checkNotNullParameter(orchestrationId, "orchestrationId");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.orchestrationId = orchestrationId;
            this.reason = reason;
        }

        @Override // java.lang.Throwable
        @NotNull
        public String getMessage() {
            return "orchestrationId=" + this.orchestrationId + ", reason=" + this.reason;
        }

        @NotNull
        public final String getOrchestrationId() {
            return this.orchestrationId;
        }

        @NotNull
        public final ExecuteErrorReason getReason() {
            return this.reason;
        }
    }

    public /* synthetic */ ExecuteException(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ExecuteException() {
    }
}
