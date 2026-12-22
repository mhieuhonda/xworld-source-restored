package uniffi.yttrium;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.FfiConverter;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0007J\u001d\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, d2 = {"Luniffi/yttrium/FfiConverterDouble;", "Luniffi/yttrium/FfiConverter;", "", "<init>", "()V", "value", "lift", "(D)Ljava/lang/Double;", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Ljava/lang/Double;", "lower", "Lkotlin/r;", "allocationSize-I7RO_PI", "(D)J", "allocationSize", "", "write", "(DLjava/nio/ByteBuffer;)V", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FfiConverterDouble implements FfiConverter<Double, Double> {

    @NotNull
    public static final FfiConverterDouble INSTANCE = new FfiConverterDouble();

    private FfiConverterDouble() {
    }

    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: not valid java name */
    public long m6640allocationSizeI7RO_PI(double value) {
        return 8L;
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ Double lift(Double d10) {
        return lift(d10.doubleValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public Double liftFromRustBuffer(@NotNull RustBuffer.ByValue byValue) {
        return (Double) FfiConverter.DefaultImpls.liftFromRustBuffer(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ Double lower(Double d10) {
        return lower(d10.doubleValue());
    }

    @NotNull
    public RustBuffer.ByValue lowerIntoRustBuffer(double d10) {
        return FfiConverter.DefaultImpls.lowerIntoRustBuffer(this, Double.valueOf(d10));
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ void write(Double d10, ByteBuffer byteBuffer) {
        write(d10.doubleValue(), byteBuffer);
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI */
    public /* bridge */ /* synthetic */ long mo6638allocationSizeI7RO_PI(Double d10) {
        return m6640allocationSizeI7RO_PI(d10.doubleValue());
    }

    @NotNull
    public Double lift(double value) {
        return Double.valueOf(value);
    }

    @NotNull
    public Double lower(double value) {
        return Double.valueOf(value);
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ RustBuffer.ByValue lowerIntoRustBuffer(Double d10) {
        return lowerIntoRustBuffer(d10.doubleValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public Double read(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        return Double.valueOf(buf.getDouble());
    }

    public void write(double value, @NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        buf.putDouble(value);
    }
}
