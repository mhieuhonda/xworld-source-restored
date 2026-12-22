package uniffi.yttrium;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.FfiConverter;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, d2 = {"Luniffi/yttrium/FfiConverterBoolean;", "Luniffi/yttrium/FfiConverter;", "", "", "<init>", "()V", "value", "lift", "(B)Ljava/lang/Boolean;", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Ljava/lang/Boolean;", "lower", "(Z)Ljava/lang/Byte;", "Lkotlin/r;", "allocationSize-I7RO_PI", "(Z)J", "allocationSize", "", "write", "(ZLjava/nio/ByteBuffer;)V", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FfiConverterBoolean implements FfiConverter<Boolean, Byte> {

    @NotNull
    public static final FfiConverterBoolean INSTANCE = new FfiConverterBoolean();

    private FfiConverterBoolean() {
    }

    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: not valid java name */
    public long m6639allocationSizeI7RO_PI(boolean value) {
        return 1L;
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ Boolean lift(Byte b10) {
        return lift(b10.byteValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public Boolean liftFromRustBuffer(@NotNull RustBuffer.ByValue byValue) {
        return (Boolean) FfiConverter.DefaultImpls.liftFromRustBuffer(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ Byte lower(Boolean bool) {
        return lower(bool.booleanValue());
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ RustBuffer.ByValue lowerIntoRustBuffer(Boolean bool) {
        return lowerIntoRustBuffer(bool.booleanValue());
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ void write(Boolean bool, ByteBuffer byteBuffer) {
        write(bool.booleanValue(), byteBuffer);
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI */
    public /* bridge */ /* synthetic */ long mo6638allocationSizeI7RO_PI(Boolean bool) {
        return m6639allocationSizeI7RO_PI(bool.booleanValue());
    }

    @NotNull
    public Boolean lift(byte value) {
        return Boolean.valueOf(value != 0);
    }

    @NotNull
    public Byte lower(boolean value) {
        return Byte.valueOf(value ? (byte) 1 : (byte) 0);
    }

    @NotNull
    public RustBuffer.ByValue lowerIntoRustBuffer(boolean z10) {
        return FfiConverter.DefaultImpls.lowerIntoRustBuffer(this, Boolean.valueOf(z10));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public Boolean read(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        return lift(buf.get());
    }

    public void write(boolean value, @NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        buf.put(lower(value).byteValue());
    }
}
