package uniffi.uniffi_yttrium;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.r;
import org.jetbrains.annotations.NotNull;
import uniffi.uniffi_yttrium.FfiConverterRustBuffer;
import uniffi.uniffi_yttrium.FfiException;
import uniffi.uniffi_yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"Luniffi/uniffi_yttrium/FfiConverterTypeFFIError;", "Luniffi/uniffi_yttrium/FfiConverterRustBuffer;", "Luniffi/uniffi_yttrium/FfiException;", "<init>", "()V", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Luniffi/uniffi_yttrium/FfiException;", "value", "Lkotlin/r;", "allocationSize-I7RO_PI", "(Luniffi/uniffi_yttrium/FfiException;)J", "allocationSize", "", "write", "(Luniffi/uniffi_yttrium/FfiException;Ljava/nio/ByteBuffer;)V", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nuniffi_yttrium.kt\nKotlin\n*S Kotlin\n*F\n+ 1 uniffi_yttrium.kt\nuniffi/uniffi_yttrium/FfiConverterTypeFFIError\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1266:1\n1#2:1267\n*E\n"})
public final class FfiConverterTypeFFIError implements FfiConverterRustBuffer<FfiException> {

    @NotNull
    public static final FfiConverterTypeFFIError INSTANCE = new FfiConverterTypeFFIError();

    private FfiConverterTypeFFIError() {
    }

    @Override // uniffi.uniffi_yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: not valid java name and merged with bridge method [inline-methods] */
    public long mo6616allocationSizeI7RO_PI(@NotNull FfiException value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof FfiException.Prepare) {
            return r.m4997constructorimpl(FfiConverterString.INSTANCE.mo6616allocationSizeI7RO_PI(((FfiException.Prepare) value).getV1()) + 4);
        }
        if (value instanceof FfiException.GetUiFields) {
            return r.m4997constructorimpl(FfiConverterString.INSTANCE.mo6616allocationSizeI7RO_PI(((FfiException.GetUiFields) value).getV1()) + 4);
        }
        if (value instanceof FfiException.PrepareDetailed) {
            return r.m4997constructorimpl(FfiConverterString.INSTANCE.mo6616allocationSizeI7RO_PI(((FfiException.PrepareDetailed) value).getV1()) + 4);
        }
        if (value instanceof FfiException.Status) {
            return r.m4997constructorimpl(FfiConverterString.INSTANCE.mo6616allocationSizeI7RO_PI(((FfiException.Status) value).getV1()) + 4);
        }
        if (value instanceof FfiException.WaitForSuccessWithTimeout) {
            return r.m4997constructorimpl(FfiConverterString.INSTANCE.mo6616allocationSizeI7RO_PI(((FfiException.WaitForSuccessWithTimeout) value).getV1()) + 4);
        }
        if (value instanceof FfiException.Execute) {
            return r.m4997constructorimpl(FfiConverterString.INSTANCE.mo6616allocationSizeI7RO_PI(((FfiException.Execute) value).getV1()) + 4);
        }
        if (value instanceof FfiException.EstimateFees) {
            return r.m4997constructorimpl(FfiConverterString.INSTANCE.mo6616allocationSizeI7RO_PI(((FfiException.EstimateFees) value).getV1()) + 4);
        }
        if (value instanceof FfiException.Erc20TokenBalance) {
            return r.m4997constructorimpl(FfiConverterString.INSTANCE.mo6616allocationSizeI7RO_PI(((FfiException.Erc20TokenBalance) value).getV1()) + 4);
        }
        if (value instanceof FfiException.GetWalletAssets) {
            return r.m4997constructorimpl(FfiConverterString.INSTANCE.mo6616allocationSizeI7RO_PI(((FfiException.GetWalletAssets) value).getV1()) + 4);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // uniffi.uniffi_yttrium.FfiConverter
    @NotNull
    public FfiException liftFromRustBuffer(@NotNull RustBuffer.ByValue byValue) {
        return (FfiException) FfiConverterRustBuffer.DefaultImpls.liftFromRustBuffer(this, byValue);
    }

    @Override // uniffi.uniffi_yttrium.FfiConverter
    @NotNull
    public RustBuffer.ByValue lowerIntoRustBuffer(@NotNull FfiException ffiException) {
        return FfiConverterRustBuffer.DefaultImpls.lowerIntoRustBuffer(this, ffiException);
    }

    @Override // uniffi.uniffi_yttrium.FfiConverter
    @NotNull
    public FfiException read(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        switch (buf.getInt()) {
            case 1:
                return new FfiException.Prepare(FfiConverterString.INSTANCE.read(buf));
            case 2:
                return new FfiException.GetUiFields(FfiConverterString.INSTANCE.read(buf));
            case 3:
                return new FfiException.PrepareDetailed(FfiConverterString.INSTANCE.read(buf));
            case 4:
                return new FfiException.Status(FfiConverterString.INSTANCE.read(buf));
            case 5:
                return new FfiException.WaitForSuccessWithTimeout(FfiConverterString.INSTANCE.read(buf));
            case 6:
                return new FfiException.Execute(FfiConverterString.INSTANCE.read(buf));
            case 7:
                return new FfiException.EstimateFees(FfiConverterString.INSTANCE.read(buf));
            case 8:
                return new FfiException.Erc20TokenBalance(FfiConverterString.INSTANCE.read(buf));
            case 9:
                return new FfiException.GetWalletAssets(FfiConverterString.INSTANCE.read(buf));
            default:
                throw new RuntimeException("invalid error enum value, something is very wrong!!");
        }
    }

    @Override // uniffi.uniffi_yttrium.FfiConverter
    public void write(@NotNull FfiException value, @NotNull ByteBuffer buf) throws CharacterCodingException {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(buf, "buf");
        if (value instanceof FfiException.Prepare) {
            buf.putInt(1);
            FfiConverterString.INSTANCE.write(((FfiException.Prepare) value).getV1(), buf);
        } else if (value instanceof FfiException.GetUiFields) {
            buf.putInt(2);
            FfiConverterString.INSTANCE.write(((FfiException.GetUiFields) value).getV1(), buf);
        } else if (value instanceof FfiException.PrepareDetailed) {
            buf.putInt(3);
            FfiConverterString.INSTANCE.write(((FfiException.PrepareDetailed) value).getV1(), buf);
        } else if (value instanceof FfiException.Status) {
            buf.putInt(4);
            FfiConverterString.INSTANCE.write(((FfiException.Status) value).getV1(), buf);
        } else if (value instanceof FfiException.WaitForSuccessWithTimeout) {
            buf.putInt(5);
            FfiConverterString.INSTANCE.write(((FfiException.WaitForSuccessWithTimeout) value).getV1(), buf);
        } else if (value instanceof FfiException.Execute) {
            buf.putInt(6);
            FfiConverterString.INSTANCE.write(((FfiException.Execute) value).getV1(), buf);
        } else if (value instanceof FfiException.EstimateFees) {
            buf.putInt(7);
            FfiConverterString.INSTANCE.write(((FfiException.EstimateFees) value).getV1(), buf);
        } else if (value instanceof FfiException.Erc20TokenBalance) {
            buf.putInt(8);
            FfiConverterString.INSTANCE.write(((FfiException.Erc20TokenBalance) value).getV1(), buf);
        } else {
            if (!(value instanceof FfiException.GetWalletAssets)) {
                throw new NoWhenBranchMatchedException();
            }
            buf.putInt(9);
            FfiConverterString.INSTANCE.write(((FfiException.GetWalletAssets) value).getV1(), buf);
        }
        Unit unit = Unit.INSTANCE;
    }

    @Override // uniffi.uniffi_yttrium.FfiConverterRustBuffer
    @NotNull
    public FfiException lift2(@NotNull RustBuffer.ByValue byValue) {
        return (FfiException) FfiConverterRustBuffer.DefaultImpls.lift(this, byValue);
    }

    @Override // uniffi.uniffi_yttrium.FfiConverterRustBuffer, uniffi.uniffi_yttrium.FfiConverter
    @NotNull
    public RustBuffer.ByValue lower2(@NotNull FfiException ffiException) {
        return FfiConverterRustBuffer.DefaultImpls.lower(this, ffiException);
    }
}
