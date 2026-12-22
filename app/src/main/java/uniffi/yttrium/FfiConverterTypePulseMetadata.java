package uniffi.yttrium;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.r;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.FfiConverterRustBuffer;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"Luniffi/yttrium/FfiConverterTypePulseMetadata;", "Luniffi/yttrium/FfiConverterRustBuffer;", "Luniffi/yttrium/PulseMetadata;", "<init>", "()V", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Luniffi/yttrium/PulseMetadata;", "value", "Lkotlin/r;", "allocationSize-I7RO_PI", "(Luniffi/yttrium/PulseMetadata;)J", "allocationSize", "", "write", "(Luniffi/yttrium/PulseMetadata;Ljava/nio/ByteBuffer;)V", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FfiConverterTypePulseMetadata implements FfiConverterRustBuffer<PulseMetadata> {

    @NotNull
    public static final FfiConverterTypePulseMetadata INSTANCE = new FfiConverterTypePulseMetadata();

    private FfiConverterTypePulseMetadata() {
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: not valid java name and merged with bridge method [inline-methods] */
    public long mo6638allocationSizeI7RO_PI(@NotNull PulseMetadata value) {
        Intrinsics.checkNotNullParameter(value, "value");
        long jM4997constructorimpl = r.m4997constructorimpl(FfiConverterOptionalTypeUrl.INSTANCE.mo6638allocationSizeI7RO_PI(value.getUrl()) + FfiConverterOptionalString.INSTANCE.mo6638allocationSizeI7RO_PI(value.getBundleId()));
        FfiConverterString ffiConverterString = FfiConverterString.INSTANCE;
        return r.m4997constructorimpl(r.m4997constructorimpl(jM4997constructorimpl + ffiConverterString.mo6638allocationSizeI7RO_PI(value.getSdkVersion())) + ffiConverterString.mo6638allocationSizeI7RO_PI(value.getSdkPlatform()));
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public PulseMetadata liftFromRustBuffer(@NotNull RustBuffer.ByValue byValue) {
        return (PulseMetadata) FfiConverterRustBuffer.DefaultImpls.liftFromRustBuffer(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public RustBuffer.ByValue lowerIntoRustBuffer(@NotNull PulseMetadata pulseMetadata) {
        return FfiConverterRustBuffer.DefaultImpls.lowerIntoRustBuffer(this, pulseMetadata);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public PulseMetadata read(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        String str = FfiConverterOptionalTypeUrl.INSTANCE.read(buf);
        String str2 = FfiConverterOptionalString.INSTANCE.read(buf);
        FfiConverterString ffiConverterString = FfiConverterString.INSTANCE;
        return new PulseMetadata(str, str2, ffiConverterString.read(buf), ffiConverterString.read(buf));
    }

    @Override // uniffi.yttrium.FfiConverter
    public void write(@NotNull PulseMetadata value, @NotNull ByteBuffer buf) throws CharacterCodingException {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(buf, "buf");
        FfiConverterOptionalTypeUrl.INSTANCE.write(value.getUrl(), buf);
        FfiConverterOptionalString.INSTANCE.write(value.getBundleId(), buf);
        FfiConverterString ffiConverterString = FfiConverterString.INSTANCE;
        ffiConverterString.write(value.getSdkVersion(), buf);
        ffiConverterString.write(value.getSdkPlatform(), buf);
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer
    @NotNull
    /* JADX INFO: renamed from: lift */
    public PulseMetadata lift2(@NotNull RustBuffer.ByValue byValue) {
        return (PulseMetadata) FfiConverterRustBuffer.DefaultImpls.lift(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer, uniffi.yttrium.FfiConverter
    @NotNull
    /* JADX INFO: renamed from: lower, reason: merged with bridge method [inline-methods] */
    public RustBuffer.ByValue lower2(@NotNull PulseMetadata pulseMetadata) {
        return FfiConverterRustBuffer.DefaultImpls.lower(this, pulseMetadata);
    }
}
