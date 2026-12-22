package uniffi.yttrium;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.r;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.FfiConverterRustBuffer;
import uniffi.yttrium.RustBuffer;
import uniffi.yttrium.SolanaDeriveKeypairFromMnemonicException;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"Luniffi/yttrium/FfiConverterTypeSolanaDeriveKeypairFromMnemonicError;", "Luniffi/yttrium/FfiConverterRustBuffer;", "Luniffi/yttrium/SolanaDeriveKeypairFromMnemonicException;", "<init>", "()V", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Luniffi/yttrium/SolanaDeriveKeypairFromMnemonicException;", "value", "Lkotlin/r;", "allocationSize-I7RO_PI", "(Luniffi/yttrium/SolanaDeriveKeypairFromMnemonicException;)J", "allocationSize", "", "write", "(Luniffi/yttrium/SolanaDeriveKeypairFromMnemonicException;Ljava/nio/ByteBuffer;)V", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nyttrium.kt\nKotlin\n*S Kotlin\n*F\n+ 1 yttrium.kt\nuniffi/yttrium/FfiConverterTypeSolanaDeriveKeypairFromMnemonicError\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,5441:1\n1#2:5442\n*E\n"})
public final class FfiConverterTypeSolanaDeriveKeypairFromMnemonicError implements FfiConverterRustBuffer<SolanaDeriveKeypairFromMnemonicException> {

    @NotNull
    public static final FfiConverterTypeSolanaDeriveKeypairFromMnemonicError INSTANCE = new FfiConverterTypeSolanaDeriveKeypairFromMnemonicError();

    private FfiConverterTypeSolanaDeriveKeypairFromMnemonicError() {
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: not valid java name and merged with bridge method [inline-methods] */
    public long mo6638allocationSizeI7RO_PI(@NotNull SolanaDeriveKeypairFromMnemonicException value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof SolanaDeriveKeypairFromMnemonicException.DerivationPath) {
            return r.m4997constructorimpl(FfiConverterString.INSTANCE.mo6638allocationSizeI7RO_PI(((SolanaDeriveKeypairFromMnemonicException.DerivationPath) value).getV1()) + 4);
        }
        if (value instanceof SolanaDeriveKeypairFromMnemonicException.Derive) {
            return r.m4997constructorimpl(FfiConverterString.INSTANCE.mo6638allocationSizeI7RO_PI(((SolanaDeriveKeypairFromMnemonicException.Derive) value).getV1()) + 4);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public SolanaDeriveKeypairFromMnemonicException liftFromRustBuffer(@NotNull RustBuffer.ByValue byValue) {
        return (SolanaDeriveKeypairFromMnemonicException) FfiConverterRustBuffer.DefaultImpls.liftFromRustBuffer(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public RustBuffer.ByValue lowerIntoRustBuffer(@NotNull SolanaDeriveKeypairFromMnemonicException solanaDeriveKeypairFromMnemonicException) {
        return FfiConverterRustBuffer.DefaultImpls.lowerIntoRustBuffer(this, solanaDeriveKeypairFromMnemonicException);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public SolanaDeriveKeypairFromMnemonicException read(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        int i10 = buf.getInt();
        if (i10 == 1) {
            return new SolanaDeriveKeypairFromMnemonicException.DerivationPath(FfiConverterString.INSTANCE.read(buf));
        }
        if (i10 == 2) {
            return new SolanaDeriveKeypairFromMnemonicException.Derive(FfiConverterString.INSTANCE.read(buf));
        }
        throw new RuntimeException("invalid error enum value, something is very wrong!!");
    }

    @Override // uniffi.yttrium.FfiConverter
    public void write(@NotNull SolanaDeriveKeypairFromMnemonicException value, @NotNull ByteBuffer buf) throws CharacterCodingException {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(buf, "buf");
        if (value instanceof SolanaDeriveKeypairFromMnemonicException.DerivationPath) {
            buf.putInt(1);
            FfiConverterString.INSTANCE.write(((SolanaDeriveKeypairFromMnemonicException.DerivationPath) value).getV1(), buf);
        } else {
            if (!(value instanceof SolanaDeriveKeypairFromMnemonicException.Derive)) {
                throw new NoWhenBranchMatchedException();
            }
            buf.putInt(2);
            FfiConverterString.INSTANCE.write(((SolanaDeriveKeypairFromMnemonicException.Derive) value).getV1(), buf);
        }
        Unit unit = Unit.INSTANCE;
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer
    @NotNull
    /* JADX INFO: renamed from: lift */
    public SolanaDeriveKeypairFromMnemonicException lift2(@NotNull RustBuffer.ByValue byValue) {
        return (SolanaDeriveKeypairFromMnemonicException) FfiConverterRustBuffer.DefaultImpls.lift(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer, uniffi.yttrium.FfiConverter
    @NotNull
    /* JADX INFO: renamed from: lower, reason: merged with bridge method [inline-methods] */
    public RustBuffer.ByValue lower2(@NotNull SolanaDeriveKeypairFromMnemonicException solanaDeriveKeypairFromMnemonicException) {
        return FfiConverterRustBuffer.DefaultImpls.lower(this, solanaDeriveKeypairFromMnemonicException);
    }
}
