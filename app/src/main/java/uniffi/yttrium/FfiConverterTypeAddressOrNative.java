package uniffi.yttrium;

import java.nio.ByteBuffer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.r;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.AddressOrNative;
import uniffi.yttrium.FfiConverterRustBuffer;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"Luniffi/yttrium/FfiConverterTypeAddressOrNative;", "Luniffi/yttrium/FfiConverterRustBuffer;", "Luniffi/yttrium/AddressOrNative;", "<init>", "()V", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Luniffi/yttrium/AddressOrNative;", "value", "Lkotlin/r;", "allocationSize-I7RO_PI", "(Luniffi/yttrium/AddressOrNative;)J", "allocationSize", "", "write", "(Luniffi/yttrium/AddressOrNative;Ljava/nio/ByteBuffer;)V", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nyttrium.kt\nKotlin\n*S Kotlin\n*F\n+ 1 yttrium.kt\nuniffi/yttrium/FfiConverterTypeAddressOrNative\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,5441:1\n1#2:5442\n*E\n"})
public final class FfiConverterTypeAddressOrNative implements FfiConverterRustBuffer<AddressOrNative> {

    @NotNull
    public static final FfiConverterTypeAddressOrNative INSTANCE = new FfiConverterTypeAddressOrNative();

    private FfiConverterTypeAddressOrNative() {
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: not valid java name and merged with bridge method [inline-methods] */
    public long mo6638allocationSizeI7RO_PI(@NotNull AddressOrNative value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof AddressOrNative.AddressVariant) {
            return r.m4997constructorimpl(FfiConverterString.INSTANCE.mo6638allocationSizeI7RO_PI(((AddressOrNative.AddressVariant) value).getV1()) + 4);
        }
        if (value instanceof AddressOrNative.Native) {
            return 4L;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public AddressOrNative liftFromRustBuffer(@NotNull RustBuffer.ByValue byValue) {
        return (AddressOrNative) FfiConverterRustBuffer.DefaultImpls.liftFromRustBuffer(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public RustBuffer.ByValue lowerIntoRustBuffer(@NotNull AddressOrNative addressOrNative) {
        return FfiConverterRustBuffer.DefaultImpls.lowerIntoRustBuffer(this, addressOrNative);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public AddressOrNative read(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        int i10 = buf.getInt();
        if (i10 == 1) {
            return new AddressOrNative.AddressVariant(FfiConverterString.INSTANCE.read(buf));
        }
        if (i10 == 2) {
            return AddressOrNative.Native.INSTANCE;
        }
        throw new RuntimeException("invalid enum value, something is very wrong!!");
    }

    @Override // uniffi.yttrium.FfiConverter
    public void write(@NotNull AddressOrNative value, @NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(buf, "buf");
        if (value instanceof AddressOrNative.AddressVariant) {
            buf.putInt(1);
            FfiConverterString.INSTANCE.write(((AddressOrNative.AddressVariant) value).getV1(), buf);
        } else {
            if (!(value instanceof AddressOrNative.Native)) {
                throw new NoWhenBranchMatchedException();
            }
            buf.putInt(2);
        }
        Unit unit = Unit.INSTANCE;
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer
    @NotNull
    /* JADX INFO: renamed from: lift */
    public AddressOrNative lift2(@NotNull RustBuffer.ByValue byValue) {
        return (AddressOrNative) FfiConverterRustBuffer.DefaultImpls.lift(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer, uniffi.yttrium.FfiConverter
    @NotNull
    /* JADX INFO: renamed from: lower, reason: merged with bridge method [inline-methods] */
    public RustBuffer.ByValue lower2(@NotNull AddressOrNative addressOrNative) {
        return FfiConverterRustBuffer.DefaultImpls.lower(this, addressOrNative);
    }
}
