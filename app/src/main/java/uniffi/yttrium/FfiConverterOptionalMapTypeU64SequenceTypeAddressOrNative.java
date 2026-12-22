package uniffi.yttrium;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.r;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.FfiConverterRustBuffer;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002 \u0012\u001c\u0012\u001a\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000b\u001a\u001a\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u0011\u001a\u00020\u000e2\u001e\u0010\r\u001a\u001a\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0013\u001a\u00020\u00122\u001e\u0010\r\u001a\u001a\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, d2 = {"Luniffi/yttrium/FfiConverterOptionalMapTypeU64SequenceTypeAddressOrNative;", "Luniffi/yttrium/FfiConverterRustBuffer;", "", "", "Luniffi/yttrium/U64;", "", "Luniffi/yttrium/AddressOrNative;", "<init>", "()V", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Ljava/util/Map;", "value", "Lkotlin/r;", "allocationSize-I7RO_PI", "(Ljava/util/Map;)J", "allocationSize", "", "write", "(Ljava/util/Map;Ljava/nio/ByteBuffer;)V", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FfiConverterOptionalMapTypeU64SequenceTypeAddressOrNative implements FfiConverterRustBuffer<Map<String, ? extends List<? extends AddressOrNative>>> {

    @NotNull
    public static final FfiConverterOptionalMapTypeU64SequenceTypeAddressOrNative INSTANCE = new FfiConverterOptionalMapTypeU64SequenceTypeAddressOrNative();

    private FfiConverterOptionalMapTypeU64SequenceTypeAddressOrNative() {
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: not valid java name and merged with bridge method [inline-methods] */
    public long mo6638allocationSizeI7RO_PI(Map<String, ? extends List<? extends AddressOrNative>> value) {
        if (value == null) {
            return 1L;
        }
        return r.m4997constructorimpl(FfiConverterMapTypeU64SequenceTypeAddressOrNative.INSTANCE.mo6638allocationSizeI7RO_PI(value) + 1);
    }

    @Override // uniffi.yttrium.FfiConverter
    public Map<String, List<AddressOrNative>> liftFromRustBuffer(@NotNull RustBuffer.ByValue byValue) {
        return (Map) FfiConverterRustBuffer.DefaultImpls.liftFromRustBuffer(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public RustBuffer.ByValue lowerIntoRustBuffer(Map<String, ? extends List<? extends AddressOrNative>> map) {
        return FfiConverterRustBuffer.DefaultImpls.lowerIntoRustBuffer(this, map);
    }

    @Override // uniffi.yttrium.FfiConverter
    public Map<String, List<AddressOrNative>> read(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        if (buf.get() == 0) {
            return null;
        }
        return FfiConverterMapTypeU64SequenceTypeAddressOrNative.INSTANCE.read(buf);
    }

    @Override // uniffi.yttrium.FfiConverter
    public void write(Map<String, ? extends List<? extends AddressOrNative>> value, @NotNull ByteBuffer buf) throws CharacterCodingException {
        Intrinsics.checkNotNullParameter(buf, "buf");
        if (value == null) {
            buf.put((byte) 0);
        } else {
            buf.put((byte) 1);
            FfiConverterMapTypeU64SequenceTypeAddressOrNative.INSTANCE.write(value, buf);
        }
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer
    /* JADX INFO: renamed from: lift */
    public Map<String, ? extends List<? extends AddressOrNative>> lift2(@NotNull RustBuffer.ByValue byValue) {
        return (Map) FfiConverterRustBuffer.DefaultImpls.lift(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer, uniffi.yttrium.FfiConverter
    @NotNull
    /* JADX INFO: renamed from: lower, reason: merged with bridge method [inline-methods] */
    public RustBuffer.ByValue lower2(Map<String, ? extends List<? extends AddressOrNative>> map) {
        return FfiConverterRustBuffer.DefaultImpls.lower(this, map);
    }
}
