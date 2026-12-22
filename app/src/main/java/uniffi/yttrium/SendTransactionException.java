package uniffi.yttrium;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00060\u0001j\u0002`\u0002:\u0004\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0003\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, d2 = {"Luniffi/yttrium/SendTransactionException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "ErrorHandler", AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_FAILED, "PendingTransaction", "Rpc", "Luniffi/yttrium/SendTransactionException$Failed;", "Luniffi/yttrium/SendTransactionException$PendingTransaction;", "Luniffi/yttrium/SendTransactionException$Rpc;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class SendTransactionException extends Exception {

    /* JADX INFO: renamed from: ErrorHandler, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: uniffi.yttrium.SendTransactionException$ErrorHandler, reason: from kotlin metadata */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Luniffi/yttrium/SendTransactionException$ErrorHandler;", "Luniffi/yttrium/UniffiRustCallStatusErrorHandler;", "Luniffi/yttrium/SendTransactionException;", "()V", "lift", "error_buf", "Luniffi/yttrium/RustBuffer$ByValue;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements UniffiRustCallStatusErrorHandler<SendTransactionException> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // uniffi.yttrium.UniffiRustCallStatusErrorHandler
        @NotNull
        public SendTransactionException lift(@NotNull RustBuffer.ByValue error_buf) {
            Intrinsics.checkNotNullParameter(error_buf, "error_buf");
            return (SendTransactionException) FfiConverterTypeSendTransactionError.INSTANCE.lift2(error_buf);
        }
    }

    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Luniffi/yttrium/SendTransactionException$Failed;", "Luniffi/yttrium/SendTransactionException;", "txnHash", "", "Luniffi/yttrium/B256;", "(Ljava/lang/String;)V", "message", "getMessage", "()Ljava/lang/String;", "getTxnHash", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Failed extends SendTransactionException {

        @NotNull
        private final String txnHash;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(@NotNull String txnHash) {
            super(null);
            Intrinsics.checkNotNullParameter(txnHash, "txnHash");
            this.txnHash = txnHash;
        }

        @Override // java.lang.Throwable
        @NotNull
        public String getMessage() {
            return "txnHash=" + this.txnHash;
        }

        @NotNull
        public final String getTxnHash() {
            return this.txnHash;
        }
    }

    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Luniffi/yttrium/SendTransactionException$PendingTransaction;", "Luniffi/yttrium/SendTransactionException;", "v1", "", "Luniffi/yttrium/PendingTransactionError;", "(Ljava/lang/String;)V", "message", "getMessage", "()Ljava/lang/String;", "getV1", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class PendingTransaction extends SendTransactionException {

        @NotNull
        private final String v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PendingTransaction(@NotNull String v12) {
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
        public final String getV1() {
            return this.v1;
        }
    }

    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Luniffi/yttrium/SendTransactionException$Rpc;", "Luniffi/yttrium/SendTransactionException;", "v1", "", "Luniffi/yttrium/RpcError;", "(Ljava/lang/String;)V", "message", "getMessage", "()Ljava/lang/String;", "getV1", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Rpc extends SendTransactionException {

        @NotNull
        private final String v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rpc(@NotNull String v12) {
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
        public final String getV1() {
            return this.v1;
        }
    }

    public /* synthetic */ SendTransactionException(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SendTransactionException() {
    }
}
