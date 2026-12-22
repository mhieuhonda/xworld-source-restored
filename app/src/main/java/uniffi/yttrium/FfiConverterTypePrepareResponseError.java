package uniffi.yttrium;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.r;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.FfiConverterRustBuffer;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"Luniffi/yttrium/FfiConverterTypePrepareResponseError;", "Luniffi/yttrium/FfiConverterRustBuffer;", "Luniffi/yttrium/PrepareResponseError;", "<init>", "()V", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Luniffi/yttrium/PrepareResponseError;", "value", "Lkotlin/r;", "allocationSize-I7RO_PI", "(Luniffi/yttrium/PrepareResponseError;)J", "allocationSize", "", "write", "(Luniffi/yttrium/PrepareResponseError;Ljava/nio/ByteBuffer;)V", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FfiConverterTypePrepareResponseError implements FfiConverterRustBuffer<PrepareResponseError> {

    @NotNull
    public static final FfiConverterTypePrepareResponseError INSTANCE = new FfiConverterTypePrepareResponseError();

    private FfiConverterTypePrepareResponseError() {
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: not valid java name and merged with bridge method [inline-methods] */
    public long mo6638allocationSizeI7RO_PI(@NotNull PrepareResponseError value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return r.m4997constructorimpl(FfiConverterTypeBridgingError.INSTANCE.mo6638allocationSizeI7RO_PI(value.getError()) + FfiConverterString.INSTANCE.mo6638allocationSizeI7RO_PI(value.getReason()));
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public PrepareResponseError liftFromRustBuffer(@NotNull RustBuffer.ByValue byValue) {
        return (PrepareResponseError) FfiConverterRustBuffer.DefaultImpls.liftFromRustBuffer(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public RustBuffer.ByValue lowerIntoRustBuffer(@NotNull PrepareResponseError prepareResponseError) {
        return FfiConverterRustBuffer.DefaultImpls.lowerIntoRustBuffer(this, prepareResponseError);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public PrepareResponseError read(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        return new PrepareResponseError(FfiConverterTypeBridgingError.INSTANCE.read(buf), FfiConverterString.INSTANCE.read(buf));
    }

    @Override // uniffi.yttrium.FfiConverter
    public void write(@NotNull PrepareResponseError value, @NotNull ByteBuffer buf) throws CharacterCodingException {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(buf, "buf");
        FfiConverterTypeBridgingError.INSTANCE.write(value.getError(), buf);
        FfiConverterString.INSTANCE.write(value.getReason(), buf);
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer
    @NotNull
    /* JADX INFO: renamed from: lift */
    public PrepareResponseError lift2(@NotNull RustBuffer.ByValue byValue) {
        return (PrepareResponseError) FfiConverterRustBuffer.DefaultImpls.lift(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer, uniffi.yttrium.FfiConverter
    @NotNull
    /* JADX INFO: renamed from: lower, reason: merged with bridge method [inline-methods] */
    public RustBuffer.ByValue lower2(@NotNull PrepareResponseError prepareResponseError) {
        return FfiConverterRustBuffer.DefaultImpls.lower(this, prepareResponseError);
    }
}
