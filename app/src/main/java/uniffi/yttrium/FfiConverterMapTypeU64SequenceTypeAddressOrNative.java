package uniffi.yttrium;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.b1;
import kotlin.collections.q1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.r;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.FfiConverterRustBuffer;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u001e\u0012\u001a\u0012\u0018\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000b\u001a\u0018\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0011\u001a\u00020\u000e2\u001c\u0010\r\u001a\u0018\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0013\u001a\u00020\u00122\u001c\u0010\r\u001a\u0018\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, d2 = {"Luniffi/yttrium/FfiConverterMapTypeU64SequenceTypeAddressOrNative;", "Luniffi/yttrium/FfiConverterRustBuffer;", "", "", "Luniffi/yttrium/U64;", "", "Luniffi/yttrium/AddressOrNative;", "<init>", "()V", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Ljava/util/Map;", "value", "Lkotlin/r;", "allocationSize-I7RO_PI", "(Ljava/util/Map;)J", "allocationSize", "", "write", "(Ljava/util/Map;Ljava/nio/ByteBuffer;)V", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nyttrium.kt\nKotlin\n*S Kotlin\n*F\n+ 1 yttrium.kt\nuniffi/yttrium/FfiConverterMapTypeU64SequenceTypeAddressOrNative\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,5441:1\n125#2:5442\n152#2,3:5443\n215#2,2:5446\n*S KotlinDebug\n*F\n+ 1 yttrium.kt\nuniffi/yttrium/FfiConverterMapTypeU64SequenceTypeAddressOrNative\n*L\n5116#1:5442\n5116#1:5443,3\n5128#1:5446,2\n*E\n"})
public final class FfiConverterMapTypeU64SequenceTypeAddressOrNative implements FfiConverterRustBuffer<Map<String, ? extends List<? extends AddressOrNative>>> {

    @NotNull
    public static final FfiConverterMapTypeU64SequenceTypeAddressOrNative INSTANCE = new FfiConverterMapTypeU64SequenceTypeAddressOrNative();

    private FfiConverterMapTypeU64SequenceTypeAddressOrNative() {
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: not valid java name and merged with bridge method [inline-methods] */
    public long mo6638allocationSizeI7RO_PI(@NotNull Map<String, ? extends List<? extends AddressOrNative>> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ArrayList arrayList = new ArrayList(value.size());
        for (Map.Entry<String, ? extends List<? extends AddressOrNative>> entry : value.entrySet()) {
            arrayList.add(r.m4996boximpl(r.m4997constructorimpl(FfiConverterString.INSTANCE.mo6638allocationSizeI7RO_PI(entry.getKey()) + FfiConverterSequenceTypeAddressOrNative.INSTANCE.mo6638allocationSizeI7RO_PI(entry.getValue()))));
        }
        return r.m4997constructorimpl(4 + q1.sumOfULong(arrayList));
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public Map<String, List<AddressOrNative>> liftFromRustBuffer(@NotNull RustBuffer.ByValue byValue) {
        return (Map) FfiConverterRustBuffer.DefaultImpls.liftFromRustBuffer(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public RustBuffer.ByValue lowerIntoRustBuffer(@NotNull Map<String, ? extends List<? extends AddressOrNative>> map) {
        return FfiConverterRustBuffer.DefaultImpls.lowerIntoRustBuffer(this, map);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public Map<String, List<AddressOrNative>> read(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        int i10 = buf.getInt();
        Map mapCreateMapBuilder = b1.createMapBuilder(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            mapCreateMapBuilder.put(FfiConverterString.INSTANCE.read(buf), FfiConverterSequenceTypeAddressOrNative.INSTANCE.read(buf));
        }
        return b1.build(mapCreateMapBuilder);
    }

    @Override // uniffi.yttrium.FfiConverter
    public void write(@NotNull Map<String, ? extends List<? extends AddressOrNative>> value, @NotNull ByteBuffer buf) throws CharacterCodingException {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(buf, "buf");
        buf.putInt(value.size());
        for (Map.Entry<String, ? extends List<? extends AddressOrNative>> entry : value.entrySet()) {
            String key = entry.getKey();
            List<? extends AddressOrNative> value2 = entry.getValue();
            FfiConverterString.INSTANCE.write(key, buf);
            FfiConverterSequenceTypeAddressOrNative.INSTANCE.write(value2, buf);
        }
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer
    @NotNull
    /* JADX INFO: renamed from: lift */
    public Map<String, ? extends List<? extends AddressOrNative>> lift2(@NotNull RustBuffer.ByValue byValue) {
        return (Map) FfiConverterRustBuffer.DefaultImpls.lift(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer, uniffi.yttrium.FfiConverter
    @NotNull
    /* JADX INFO: renamed from: lower, reason: merged with bridge method [inline-methods] */
    public RustBuffer.ByValue lower2(@NotNull Map<String, ? extends List<? extends AddressOrNative>> map) {
        return FfiConverterRustBuffer.DefaultImpls.lower(this, map);
    }
}
