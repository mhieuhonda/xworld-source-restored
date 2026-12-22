package uniffi.yttrium;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00062\u00060\u0001j\u0002`\u0002:\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Luniffi/yttrium/SolanaDeriveKeypairFromMnemonicException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "DerivationPath", "Derive", "ErrorHandler", "Luniffi/yttrium/SolanaDeriveKeypairFromMnemonicException$DerivationPath;", "Luniffi/yttrium/SolanaDeriveKeypairFromMnemonicException$Derive;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class SolanaDeriveKeypairFromMnemonicException extends Exception {

    /* JADX INFO: renamed from: ErrorHandler, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Luniffi/yttrium/SolanaDeriveKeypairFromMnemonicException$DerivationPath;", "Luniffi/yttrium/SolanaDeriveKeypairFromMnemonicException;", "v1", "", "(Ljava/lang/String;)V", "message", "getMessage", "()Ljava/lang/String;", "getV1", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class DerivationPath extends SolanaDeriveKeypairFromMnemonicException {

        @NotNull
        private final String v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DerivationPath(@NotNull String v12) {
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

    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Luniffi/yttrium/SolanaDeriveKeypairFromMnemonicException$Derive;", "Luniffi/yttrium/SolanaDeriveKeypairFromMnemonicException;", "v1", "", "(Ljava/lang/String;)V", "message", "getMessage", "()Ljava/lang/String;", "getV1", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Derive extends SolanaDeriveKeypairFromMnemonicException {

        @NotNull
        private final String v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Derive(@NotNull String v12) {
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

    /* JADX INFO: renamed from: uniffi.yttrium.SolanaDeriveKeypairFromMnemonicException$ErrorHandler, reason: from kotlin metadata */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Luniffi/yttrium/SolanaDeriveKeypairFromMnemonicException$ErrorHandler;", "Luniffi/yttrium/UniffiRustCallStatusErrorHandler;", "Luniffi/yttrium/SolanaDeriveKeypairFromMnemonicException;", "()V", "lift", "error_buf", "Luniffi/yttrium/RustBuffer$ByValue;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements UniffiRustCallStatusErrorHandler<SolanaDeriveKeypairFromMnemonicException> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // uniffi.yttrium.UniffiRustCallStatusErrorHandler
        @NotNull
        public SolanaDeriveKeypairFromMnemonicException lift(@NotNull RustBuffer.ByValue error_buf) {
            Intrinsics.checkNotNullParameter(error_buf, "error_buf");
            return (SolanaDeriveKeypairFromMnemonicException) FfiConverterTypeSolanaDeriveKeypairFromMnemonicError.INSTANCE.lift2(error_buf);
        }
    }

    public /* synthetic */ SolanaDeriveKeypairFromMnemonicException(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SolanaDeriveKeypairFromMnemonicException() {
    }
}
