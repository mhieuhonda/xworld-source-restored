package uniffi.uniffi_yttrium;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uniffi.uniffi_yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00052\u00060\u0001j\u0002`\u0002:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\u0007\b\u0004¢\u0006\u0002\u0010\u0003\u0082\u0001\t\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Luniffi/uniffi_yttrium/FfiException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "Erc20TokenBalance", "ErrorHandler", "EstimateFees", "Execute", "GetUiFields", "GetWalletAssets", "Prepare", "PrepareDetailed", "Status", "WaitForSuccessWithTimeout", "Luniffi/uniffi_yttrium/FfiException$Erc20TokenBalance;", "Luniffi/uniffi_yttrium/FfiException$EstimateFees;", "Luniffi/uniffi_yttrium/FfiException$Execute;", "Luniffi/uniffi_yttrium/FfiException$GetUiFields;", "Luniffi/uniffi_yttrium/FfiException$GetWalletAssets;", "Luniffi/uniffi_yttrium/FfiException$Prepare;", "Luniffi/uniffi_yttrium/FfiException$PrepareDetailed;", "Luniffi/uniffi_yttrium/FfiException$Status;", "Luniffi/uniffi_yttrium/FfiException$WaitForSuccessWithTimeout;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class FfiException extends Exception {

    /* JADX INFO: renamed from: ErrorHandler, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Luniffi/uniffi_yttrium/FfiException$Erc20TokenBalance;", "Luniffi/uniffi_yttrium/FfiException;", "v1", "", "(Ljava/lang/String;)V", "message", "getMessage", "()Ljava/lang/String;", "getV1", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Erc20TokenBalance extends FfiException {

        @NotNull
        private final String v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Erc20TokenBalance(@NotNull String v12) {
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

    /* JADX INFO: renamed from: uniffi.uniffi_yttrium.FfiException$ErrorHandler, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Luniffi/uniffi_yttrium/FfiException$ErrorHandler;", "Luniffi/uniffi_yttrium/UniffiRustCallStatusErrorHandler;", "Luniffi/uniffi_yttrium/FfiException;", "()V", "lift", "error_buf", "Luniffi/uniffi_yttrium/RustBuffer$ByValue;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements UniffiRustCallStatusErrorHandler<FfiException> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // uniffi.uniffi_yttrium.UniffiRustCallStatusErrorHandler
        @NotNull
        public FfiException lift(@NotNull RustBuffer.ByValue error_buf) {
            Intrinsics.checkNotNullParameter(error_buf, "error_buf");
            return (FfiException) FfiConverterTypeFFIError.INSTANCE.lift2(error_buf);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Luniffi/uniffi_yttrium/FfiException$EstimateFees;", "Luniffi/uniffi_yttrium/FfiException;", "v1", "", "(Ljava/lang/String;)V", "message", "getMessage", "()Ljava/lang/String;", "getV1", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class EstimateFees extends FfiException {

        @NotNull
        private final String v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EstimateFees(@NotNull String v12) {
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

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Luniffi/uniffi_yttrium/FfiException$Execute;", "Luniffi/uniffi_yttrium/FfiException;", "v1", "", "(Ljava/lang/String;)V", "message", "getMessage", "()Ljava/lang/String;", "getV1", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Execute extends FfiException {

        @NotNull
        private final String v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Execute(@NotNull String v12) {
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

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Luniffi/uniffi_yttrium/FfiException$GetUiFields;", "Luniffi/uniffi_yttrium/FfiException;", "v1", "", "(Ljava/lang/String;)V", "message", "getMessage", "()Ljava/lang/String;", "getV1", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class GetUiFields extends FfiException {

        @NotNull
        private final String v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetUiFields(@NotNull String v12) {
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

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Luniffi/uniffi_yttrium/FfiException$GetWalletAssets;", "Luniffi/uniffi_yttrium/FfiException;", "v1", "", "(Ljava/lang/String;)V", "message", "getMessage", "()Ljava/lang/String;", "getV1", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class GetWalletAssets extends FfiException {

        @NotNull
        private final String v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetWalletAssets(@NotNull String v12) {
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

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Luniffi/uniffi_yttrium/FfiException$Prepare;", "Luniffi/uniffi_yttrium/FfiException;", "v1", "", "(Ljava/lang/String;)V", "message", "getMessage", "()Ljava/lang/String;", "getV1", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Prepare extends FfiException {

        @NotNull
        private final String v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Prepare(@NotNull String v12) {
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

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Luniffi/uniffi_yttrium/FfiException$PrepareDetailed;", "Luniffi/uniffi_yttrium/FfiException;", "v1", "", "(Ljava/lang/String;)V", "message", "getMessage", "()Ljava/lang/String;", "getV1", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class PrepareDetailed extends FfiException {

        @NotNull
        private final String v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PrepareDetailed(@NotNull String v12) {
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

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Luniffi/uniffi_yttrium/FfiException$Status;", "Luniffi/uniffi_yttrium/FfiException;", "v1", "", "(Ljava/lang/String;)V", "message", "getMessage", "()Ljava/lang/String;", "getV1", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Status extends FfiException {

        @NotNull
        private final String v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Status(@NotNull String v12) {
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

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Luniffi/uniffi_yttrium/FfiException$WaitForSuccessWithTimeout;", "Luniffi/uniffi_yttrium/FfiException;", "v1", "", "(Ljava/lang/String;)V", "message", "getMessage", "()Ljava/lang/String;", "getV1", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class WaitForSuccessWithTimeout extends FfiException {

        @NotNull
        private final String v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WaitForSuccessWithTimeout(@NotNull String v12) {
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

    public /* synthetic */ FfiException(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private FfiException() {
    }
}
