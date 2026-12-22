package uniffi.yttrium;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.r;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.FfiConverterRustBuffer;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"Luniffi/yttrium/FfiConverterOptionalDouble;", "Luniffi/yttrium/FfiConverterRustBuffer;", "", "<init>", "()V", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Ljava/lang/Double;", "value", "Lkotlin/r;", "allocationSize-I7RO_PI", "(Ljava/lang/Double;)J", "allocationSize", "", "write", "(Ljava/lang/Double;Ljava/nio/ByteBuffer;)V", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FfiConverterOptionalDouble implements FfiConverterRustBuffer<Double> {

    @NotNull
    public static final FfiConverterOptionalDouble INSTANCE = new FfiConverterOptionalDouble();

    private FfiConverterOptionalDouble() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // uniffi.yttrium.FfiConverterRustBuffer
    /* JADX INFO: renamed from: lift */
    public Double lift2(@NotNull RustBuffer.ByValue byValue) {
        return (Double) FfiConverterRustBuffer.DefaultImpls.lift(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverter
    public Double liftFromRustBuffer(@NotNull RustBuffer.ByValue byValue) {
        return (Double) FfiConverterRustBuffer.DefaultImpls.liftFromRustBuffer(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public RustBuffer.ByValue lowerIntoRustBuffer(Double d10) {
        return FfiConverterRustBuffer.DefaultImpls.lowerIntoRustBuffer(this, d10);
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: not valid java name and merged with bridge method [inline-methods] */
    public long mo6638allocationSizeI7RO_PI(Double value) {
        if (value == null) {
            return 1L;
        }
        return r.m4997constructorimpl(FfiConverterDouble.INSTANCE.m6640allocationSizeI7RO_PI(value.doubleValue()) + 1);
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer, uniffi.yttrium.FfiConverter
    @NotNull
    /* JADX INFO: renamed from: lower, reason: merged with bridge method [inline-methods] */
    public RustBuffer.ByValue lower2(Double d10) {
        return FfiConverterRustBuffer.DefaultImpls.lower(this, d10);
    }

    @Override // uniffi.yttrium.FfiConverter
    public Double read(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        if (buf.get() == 0) {
            return null;
        }
        return FfiConverterDouble.INSTANCE.read(buf);
    }

    @Override // uniffi.yttrium.FfiConverter
    public void write(Double value, @NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        if (value == null) {
            buf.put((byte) 0);
        } else {
            buf.put((byte) 1);
            FfiConverterDouble.INSTANCE.write(value.doubleValue(), buf);
        }
    }
}
