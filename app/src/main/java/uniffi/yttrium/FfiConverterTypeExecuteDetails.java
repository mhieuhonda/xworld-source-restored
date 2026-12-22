package uniffi.yttrium;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.r;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.FfiConverterRustBuffer;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"Luniffi/yttrium/FfiConverterTypeExecuteDetails;", "Luniffi/yttrium/FfiConverterRustBuffer;", "Luniffi/yttrium/ExecuteDetails;", "<init>", "()V", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Luniffi/yttrium/ExecuteDetails;", "value", "Lkotlin/r;", "allocationSize-I7RO_PI", "(Luniffi/yttrium/ExecuteDetails;)J", "allocationSize", "", "write", "(Luniffi/yttrium/ExecuteDetails;Ljava/nio/ByteBuffer;)V", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FfiConverterTypeExecuteDetails implements FfiConverterRustBuffer<ExecuteDetails> {

    @NotNull
    public static final FfiConverterTypeExecuteDetails INSTANCE = new FfiConverterTypeExecuteDetails();

    private FfiConverterTypeExecuteDetails() {
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: not valid java name and merged with bridge method [inline-methods] */
    public long mo6638allocationSizeI7RO_PI(@NotNull ExecuteDetails value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FfiConverterString ffiConverterString = FfiConverterString.INSTANCE;
        return r.m4997constructorimpl(ffiConverterString.mo6638allocationSizeI7RO_PI(value.getInitialTxnReceipt()) + ffiConverterString.mo6638allocationSizeI7RO_PI(value.getInitialTxnHash()));
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public ExecuteDetails liftFromRustBuffer(@NotNull RustBuffer.ByValue byValue) {
        return (ExecuteDetails) FfiConverterRustBuffer.DefaultImpls.liftFromRustBuffer(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public RustBuffer.ByValue lowerIntoRustBuffer(@NotNull ExecuteDetails executeDetails) {
        return FfiConverterRustBuffer.DefaultImpls.lowerIntoRustBuffer(this, executeDetails);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public ExecuteDetails read(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        FfiConverterString ffiConverterString = FfiConverterString.INSTANCE;
        return new ExecuteDetails(ffiConverterString.read(buf), ffiConverterString.read(buf));
    }

    @Override // uniffi.yttrium.FfiConverter
    public void write(@NotNull ExecuteDetails value, @NotNull ByteBuffer buf) throws CharacterCodingException {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(buf, "buf");
        FfiConverterString ffiConverterString = FfiConverterString.INSTANCE;
        ffiConverterString.write(value.getInitialTxnReceipt(), buf);
        ffiConverterString.write(value.getInitialTxnHash(), buf);
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer
    @NotNull
    /* JADX INFO: renamed from: lift */
    public ExecuteDetails lift2(@NotNull RustBuffer.ByValue byValue) {
        return (ExecuteDetails) FfiConverterRustBuffer.DefaultImpls.lift(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer, uniffi.yttrium.FfiConverter
    @NotNull
    /* JADX INFO: renamed from: lower, reason: merged with bridge method [inline-methods] */
    public RustBuffer.ByValue lower2(@NotNull ExecuteDetails executeDetails) {
        return FfiConverterRustBuffer.DefaultImpls.lower(this, executeDetails);
    }
}
