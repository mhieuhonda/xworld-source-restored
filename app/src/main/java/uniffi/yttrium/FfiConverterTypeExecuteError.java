package uniffi.yttrium;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.r;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.ExecuteException;
import uniffi.yttrium.FfiConverterRustBuffer;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"Luniffi/yttrium/FfiConverterTypeExecuteError;", "Luniffi/yttrium/FfiConverterRustBuffer;", "Luniffi/yttrium/ExecuteException;", "<init>", "()V", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Luniffi/yttrium/ExecuteException;", "value", "Lkotlin/r;", "allocationSize-I7RO_PI", "(Luniffi/yttrium/ExecuteException;)J", "allocationSize", "", "write", "(Luniffi/yttrium/ExecuteException;Ljava/nio/ByteBuffer;)V", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nyttrium.kt\nKotlin\n*S Kotlin\n*F\n+ 1 yttrium.kt\nuniffi/yttrium/FfiConverterTypeExecuteError\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,5441:1\n1#2:5442\n*E\n"})
public final class FfiConverterTypeExecuteError implements FfiConverterRustBuffer<ExecuteException> {

    @NotNull
    public static final FfiConverterTypeExecuteError INSTANCE = new FfiConverterTypeExecuteError();

    private FfiConverterTypeExecuteError() {
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: not valid java name and merged with bridge method [inline-methods] */
    public long mo6638allocationSizeI7RO_PI(@NotNull ExecuteException value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!(value instanceof ExecuteException.WithOrchestrationId)) {
            throw new NoWhenBranchMatchedException();
        }
        ExecuteException.WithOrchestrationId withOrchestrationId = (ExecuteException.WithOrchestrationId) value;
        return r.m4997constructorimpl(r.m4997constructorimpl(FfiConverterString.INSTANCE.mo6638allocationSizeI7RO_PI(withOrchestrationId.getOrchestrationId()) + 4) + FfiConverterTypeExecuteErrorReason.INSTANCE.mo6638allocationSizeI7RO_PI(withOrchestrationId.getReason()));
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public ExecuteException liftFromRustBuffer(@NotNull RustBuffer.ByValue byValue) {
        return (ExecuteException) FfiConverterRustBuffer.DefaultImpls.liftFromRustBuffer(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public RustBuffer.ByValue lowerIntoRustBuffer(@NotNull ExecuteException executeException) {
        return FfiConverterRustBuffer.DefaultImpls.lowerIntoRustBuffer(this, executeException);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public ExecuteException read(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        if (buf.getInt() == 1) {
            return new ExecuteException.WithOrchestrationId(FfiConverterString.INSTANCE.read(buf), FfiConverterTypeExecuteErrorReason.INSTANCE.read(buf));
        }
        throw new RuntimeException("invalid error enum value, something is very wrong!!");
    }

    @Override // uniffi.yttrium.FfiConverter
    public void write(@NotNull ExecuteException value, @NotNull ByteBuffer buf) throws CharacterCodingException {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(buf, "buf");
        if (!(value instanceof ExecuteException.WithOrchestrationId)) {
            throw new NoWhenBranchMatchedException();
        }
        buf.putInt(1);
        ExecuteException.WithOrchestrationId withOrchestrationId = (ExecuteException.WithOrchestrationId) value;
        FfiConverterString.INSTANCE.write(withOrchestrationId.getOrchestrationId(), buf);
        FfiConverterTypeExecuteErrorReason.INSTANCE.write(withOrchestrationId.getReason(), buf);
        Unit unit = Unit.INSTANCE;
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer
    @NotNull
    /* JADX INFO: renamed from: lift */
    public ExecuteException lift2(@NotNull RustBuffer.ByValue byValue) {
        return (ExecuteException) FfiConverterRustBuffer.DefaultImpls.lift(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer, uniffi.yttrium.FfiConverter
    @NotNull
    /* JADX INFO: renamed from: lower, reason: merged with bridge method [inline-methods] */
    public RustBuffer.ByValue lower2(@NotNull ExecuteException executeException) {
        return FfiConverterRustBuffer.DefaultImpls.lower(this, executeException);
    }
}
