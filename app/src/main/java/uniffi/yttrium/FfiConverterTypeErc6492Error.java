package uniffi.yttrium;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.r;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.Erc6492Exception;
import uniffi.yttrium.FfiConverterRustBuffer;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"Luniffi/yttrium/FfiConverterTypeErc6492Error;", "Luniffi/yttrium/FfiConverterRustBuffer;", "Luniffi/yttrium/Erc6492Exception;", "<init>", "()V", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Luniffi/yttrium/Erc6492Exception;", "value", "Lkotlin/r;", "allocationSize-I7RO_PI", "(Luniffi/yttrium/Erc6492Exception;)J", "allocationSize", "", "write", "(Luniffi/yttrium/Erc6492Exception;Ljava/nio/ByteBuffer;)V", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nyttrium.kt\nKotlin\n*S Kotlin\n*F\n+ 1 yttrium.kt\nuniffi/yttrium/FfiConverterTypeErc6492Error\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,5441:1\n1#2:5442\n*E\n"})
public final class FfiConverterTypeErc6492Error implements FfiConverterRustBuffer<Erc6492Exception> {

    @NotNull
    public static final FfiConverterTypeErc6492Error INSTANCE = new FfiConverterTypeErc6492Error();

    private FfiConverterTypeErc6492Error() {
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: not valid java name and merged with bridge method [inline-methods] */
    public long mo6638allocationSizeI7RO_PI(@NotNull Erc6492Exception value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof Erc6492Exception.RpcException) {
            return r.m4997constructorimpl(FfiConverterString.INSTANCE.mo6638allocationSizeI7RO_PI(((Erc6492Exception.RpcException) value).getV1()) + 4);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public Erc6492Exception liftFromRustBuffer(@NotNull RustBuffer.ByValue byValue) {
        return (Erc6492Exception) FfiConverterRustBuffer.DefaultImpls.liftFromRustBuffer(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public RustBuffer.ByValue lowerIntoRustBuffer(@NotNull Erc6492Exception erc6492Exception) {
        return FfiConverterRustBuffer.DefaultImpls.lowerIntoRustBuffer(this, erc6492Exception);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public Erc6492Exception read(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        if (buf.getInt() == 1) {
            return new Erc6492Exception.RpcException(FfiConverterString.INSTANCE.read(buf));
        }
        throw new RuntimeException("invalid error enum value, something is very wrong!!");
    }

    @Override // uniffi.yttrium.FfiConverter
    public void write(@NotNull Erc6492Exception value, @NotNull ByteBuffer buf) throws CharacterCodingException {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(buf, "buf");
        if (!(value instanceof Erc6492Exception.RpcException)) {
            throw new NoWhenBranchMatchedException();
        }
        buf.putInt(1);
        FfiConverterString.INSTANCE.write(((Erc6492Exception.RpcException) value).getV1(), buf);
        Unit unit = Unit.INSTANCE;
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer
    @NotNull
    /* JADX INFO: renamed from: lift */
    public Erc6492Exception lift2(@NotNull RustBuffer.ByValue byValue) {
        return (Erc6492Exception) FfiConverterRustBuffer.DefaultImpls.lift(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer, uniffi.yttrium.FfiConverter
    @NotNull
    /* JADX INFO: renamed from: lower, reason: merged with bridge method [inline-methods] */
    public RustBuffer.ByValue lower2(@NotNull Erc6492Exception erc6492Exception) {
        return FfiConverterRustBuffer.DefaultImpls.lower(this, erc6492Exception);
    }
}
