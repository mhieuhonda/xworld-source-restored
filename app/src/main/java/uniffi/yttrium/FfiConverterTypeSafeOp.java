package uniffi.yttrium;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.r;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.FfiConverterRustBuffer;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"Luniffi/yttrium/FfiConverterTypeSafeOp;", "Luniffi/yttrium/FfiConverterRustBuffer;", "Luniffi/yttrium/SafeOp;", "<init>", "()V", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Luniffi/yttrium/SafeOp;", "value", "Lkotlin/r;", "allocationSize-I7RO_PI", "(Luniffi/yttrium/SafeOp;)J", "allocationSize", "", "write", "(Luniffi/yttrium/SafeOp;Ljava/nio/ByteBuffer;)V", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FfiConverterTypeSafeOp implements FfiConverterRustBuffer<SafeOp> {

    @NotNull
    public static final FfiConverterTypeSafeOp INSTANCE = new FfiConverterTypeSafeOp();

    private FfiConverterTypeSafeOp() {
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: not valid java name and merged with bridge method [inline-methods] */
    public long mo6638allocationSizeI7RO_PI(@NotNull SafeOp value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FfiConverterString ffiConverterString = FfiConverterString.INSTANCE;
        return r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(ffiConverterString.mo6638allocationSizeI7RO_PI(value.getSafe()) + ffiConverterString.mo6638allocationSizeI7RO_PI(value.getNonce())) + ffiConverterString.mo6638allocationSizeI7RO_PI(value.getInitCode())) + ffiConverterString.mo6638allocationSizeI7RO_PI(value.getCallData())) + ffiConverterString.mo6638allocationSizeI7RO_PI(value.getVerificationGasLimit())) + ffiConverterString.mo6638allocationSizeI7RO_PI(value.getCallGasLimit())) + ffiConverterString.mo6638allocationSizeI7RO_PI(value.getPreVerificationGas())) + ffiConverterString.mo6638allocationSizeI7RO_PI(value.getMaxPriorityFeePerGas())) + ffiConverterString.mo6638allocationSizeI7RO_PI(value.getMaxFeePerGas())) + ffiConverterString.mo6638allocationSizeI7RO_PI(value.getPaymasterAndData())) + ffiConverterString.mo6638allocationSizeI7RO_PI(value.getValidAfter())) + ffiConverterString.mo6638allocationSizeI7RO_PI(value.getValidUntil())) + ffiConverterString.mo6638allocationSizeI7RO_PI(value.getEntryPoint()));
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public SafeOp liftFromRustBuffer(@NotNull RustBuffer.ByValue byValue) {
        return (SafeOp) FfiConverterRustBuffer.DefaultImpls.liftFromRustBuffer(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public RustBuffer.ByValue lowerIntoRustBuffer(@NotNull SafeOp safeOp) {
        return FfiConverterRustBuffer.DefaultImpls.lowerIntoRustBuffer(this, safeOp);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public SafeOp read(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        FfiConverterString ffiConverterString = FfiConverterString.INSTANCE;
        return new SafeOp(ffiConverterString.read(buf), ffiConverterString.read(buf), ffiConverterString.read(buf), ffiConverterString.read(buf), ffiConverterString.read(buf), ffiConverterString.read(buf), ffiConverterString.read(buf), ffiConverterString.read(buf), ffiConverterString.read(buf), ffiConverterString.read(buf), ffiConverterString.read(buf), ffiConverterString.read(buf), ffiConverterString.read(buf));
    }

    @Override // uniffi.yttrium.FfiConverter
    public void write(@NotNull SafeOp value, @NotNull ByteBuffer buf) throws CharacterCodingException {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(buf, "buf");
        FfiConverterString ffiConverterString = FfiConverterString.INSTANCE;
        ffiConverterString.write(value.getSafe(), buf);
        ffiConverterString.write(value.getNonce(), buf);
        ffiConverterString.write(value.getInitCode(), buf);
        ffiConverterString.write(value.getCallData(), buf);
        ffiConverterString.write(value.getVerificationGasLimit(), buf);
        ffiConverterString.write(value.getCallGasLimit(), buf);
        ffiConverterString.write(value.getPreVerificationGas(), buf);
        ffiConverterString.write(value.getMaxPriorityFeePerGas(), buf);
        ffiConverterString.write(value.getMaxFeePerGas(), buf);
        ffiConverterString.write(value.getPaymasterAndData(), buf);
        ffiConverterString.write(value.getValidAfter(), buf);
        ffiConverterString.write(value.getValidUntil(), buf);
        ffiConverterString.write(value.getEntryPoint(), buf);
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer
    @NotNull
    /* JADX INFO: renamed from: lift */
    public SafeOp lift2(@NotNull RustBuffer.ByValue byValue) {
        return (SafeOp) FfiConverterRustBuffer.DefaultImpls.lift(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer, uniffi.yttrium.FfiConverter
    @NotNull
    /* JADX INFO: renamed from: lower, reason: merged with bridge method [inline-methods] */
    public RustBuffer.ByValue lower2(@NotNull SafeOp safeOp) {
        return FfiConverterRustBuffer.DefaultImpls.lower(this, safeOp);
    }
}
