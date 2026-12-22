package uniffi.uniffi_yttrium;

import com.sun.jna.Pointer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uniffi.uniffi_yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003J\u0017\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u0001H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00028\u00012\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00028\u0000H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, d2 = {"Luniffi/uniffi_yttrium/FfiConverter;", "KotlinType", "FfiType", "", "value", "lift", "(Ljava/lang/Object;)Ljava/lang/Object;", "lower", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Ljava/lang/Object;", "Lkotlin/r;", "allocationSize-I7RO_PI", "(Ljava/lang/Object;)J", "allocationSize", "", "write", "(Ljava/lang/Object;Ljava/nio/ByteBuffer;)V", "Luniffi/uniffi_yttrium/RustBuffer$ByValue;", "lowerIntoRustBuffer", "(Ljava/lang/Object;)Luniffi/uniffi_yttrium/RustBuffer$ByValue;", "rbuf", "liftFromRustBuffer", "(Luniffi/uniffi_yttrium/RustBuffer$ByValue;)Ljava/lang/Object;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface FfiConverter<KotlinType, FfiType> {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: Thrown type has an unknown type hierarchy: E */
        public static <KotlinType, FfiType> KotlinType liftFromRustBuffer(@NotNull FfiConverter<KotlinType, FfiType> ffiConverter, @NotNull RustBuffer.ByValue rbuf) throws InternalException, E {
            Intrinsics.checkNotNullParameter(rbuf, "rbuf");
            ByteBuffer byteBufferAsByteBuffer = rbuf.asByteBuffer();
            Intrinsics.checkNotNull(byteBufferAsByteBuffer);
            try {
                KotlinType kotlintype = ffiConverter.read(byteBufferAsByteBuffer);
                if (byteBufferAsByteBuffer.hasRemaining()) {
                    throw new RuntimeException("junk remaining in buffer after lifting, something is very wrong!!");
                }
                return kotlintype;
            } finally {
                RustBuffer.INSTANCE.free$android_release(rbuf);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: E */
        @NotNull
        public static <KotlinType, FfiType> RustBuffer.ByValue lowerIntoRustBuffer(@NotNull FfiConverter<KotlinType, FfiType> ffiConverter, KotlinType kotlintype) throws InternalException, E {
            RustBuffer.ByValue byValueM6621allocVKZWuLQ$android_release = RustBuffer.INSTANCE.m6621allocVKZWuLQ$android_release(ffiConverter.mo6616allocationSizeI7RO_PI(kotlintype));
            try {
                Pointer pointer = byValueM6621allocVKZWuLQ$android_release.data;
                Intrinsics.checkNotNull(pointer);
                ByteBuffer byteBuffer = pointer.getByteBuffer(0L, byValueM6621allocVKZWuLQ$android_release.capacity);
                byteBuffer.order(ByteOrder.BIG_ENDIAN);
                Intrinsics.checkNotNull(byteBuffer);
                ffiConverter.write(kotlintype, byteBuffer);
                byValueM6621allocVKZWuLQ$android_release.writeField("len", Long.valueOf(byteBuffer.position()));
                return byValueM6621allocVKZWuLQ$android_release;
            } catch (Throwable th2) {
                RustBuffer.INSTANCE.free$android_release(byValueM6621allocVKZWuLQ$android_release);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: not valid java name */
    long mo6616allocationSizeI7RO_PI(KotlinType value);

    KotlinType lift(FfiType value);

    KotlinType liftFromRustBuffer(@NotNull RustBuffer.ByValue rbuf);

    FfiType lower(KotlinType value);

    @NotNull
    RustBuffer.ByValue lowerIntoRustBuffer(KotlinType value);

    KotlinType read(@NotNull ByteBuffer buf);

    void write(KotlinType value, @NotNull ByteBuffer buf);
}
