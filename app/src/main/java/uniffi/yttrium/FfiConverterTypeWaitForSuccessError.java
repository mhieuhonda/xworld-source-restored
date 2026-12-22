package uniffi.yttrium;

import java.nio.ByteBuffer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.r;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.FfiConverterRustBuffer;
import uniffi.yttrium.RustBuffer;
import uniffi.yttrium.WaitForSuccessException;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"Luniffi/yttrium/FfiConverterTypeWaitForSuccessError;", "Luniffi/yttrium/FfiConverterRustBuffer;", "Luniffi/yttrium/WaitForSuccessException;", "<init>", "()V", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Luniffi/yttrium/WaitForSuccessException;", "value", "Lkotlin/r;", "allocationSize-I7RO_PI", "(Luniffi/yttrium/WaitForSuccessException;)J", "allocationSize", "", "write", "(Luniffi/yttrium/WaitForSuccessException;Ljava/nio/ByteBuffer;)V", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nyttrium.kt\nKotlin\n*S Kotlin\n*F\n+ 1 yttrium.kt\nuniffi/yttrium/FfiConverterTypeWaitForSuccessError\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,5441:1\n1#2:5442\n*E\n"})
public final class FfiConverterTypeWaitForSuccessError implements FfiConverterRustBuffer<WaitForSuccessException> {

    @NotNull
    public static final FfiConverterTypeWaitForSuccessError INSTANCE = new FfiConverterTypeWaitForSuccessError();

    private FfiConverterTypeWaitForSuccessError() {
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: not valid java name and merged with bridge method [inline-methods] */
    public long mo6638allocationSizeI7RO_PI(@NotNull WaitForSuccessException value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof WaitForSuccessException.Status) {
            return r.m4997constructorimpl(FfiConverterTypeStatusError.INSTANCE.mo6638allocationSizeI7RO_PI(((WaitForSuccessException.Status) value).getV1()) + 4);
        }
        if (value instanceof WaitForSuccessException.StatusResponseException) {
            return r.m4997constructorimpl(FfiConverterTypeStatusResponseError.INSTANCE.mo6638allocationSizeI7RO_PI(((WaitForSuccessException.StatusResponseException) value).getV1()) + 4);
        }
        if (value instanceof WaitForSuccessException.StatusResponsePending) {
            return r.m4997constructorimpl(FfiConverterTypeStatusResponsePendingObject.INSTANCE.mo6638allocationSizeI7RO_PI(((WaitForSuccessException.StatusResponsePending) value).getV1()) + 4);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public WaitForSuccessException liftFromRustBuffer(@NotNull RustBuffer.ByValue byValue) {
        return (WaitForSuccessException) FfiConverterRustBuffer.DefaultImpls.liftFromRustBuffer(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public RustBuffer.ByValue lowerIntoRustBuffer(@NotNull WaitForSuccessException waitForSuccessException) {
        return FfiConverterRustBuffer.DefaultImpls.lowerIntoRustBuffer(this, waitForSuccessException);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public WaitForSuccessException read(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        int i10 = buf.getInt();
        if (i10 == 1) {
            return new WaitForSuccessException.Status(FfiConverterTypeStatusError.INSTANCE.read(buf));
        }
        if (i10 == 2) {
            return new WaitForSuccessException.StatusResponseException(FfiConverterTypeStatusResponseError.INSTANCE.read(buf));
        }
        if (i10 == 3) {
            return new WaitForSuccessException.StatusResponsePending(FfiConverterTypeStatusResponsePendingObject.INSTANCE.read(buf));
        }
        throw new RuntimeException("invalid error enum value, something is very wrong!!");
    }

    @Override // uniffi.yttrium.FfiConverter
    public void write(@NotNull WaitForSuccessException value, @NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(buf, "buf");
        if (value instanceof WaitForSuccessException.Status) {
            buf.putInt(1);
            FfiConverterTypeStatusError.INSTANCE.write(((WaitForSuccessException.Status) value).getV1(), buf);
        } else if (value instanceof WaitForSuccessException.StatusResponseException) {
            buf.putInt(2);
            FfiConverterTypeStatusResponseError.INSTANCE.write(((WaitForSuccessException.StatusResponseException) value).getV1(), buf);
        } else {
            if (!(value instanceof WaitForSuccessException.StatusResponsePending)) {
                throw new NoWhenBranchMatchedException();
            }
            buf.putInt(3);
            FfiConverterTypeStatusResponsePendingObject.INSTANCE.write(((WaitForSuccessException.StatusResponsePending) value).getV1(), buf);
        }
        Unit unit = Unit.INSTANCE;
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer
    @NotNull
    /* JADX INFO: renamed from: lift */
    public WaitForSuccessException lift2(@NotNull RustBuffer.ByValue byValue) {
        return (WaitForSuccessException) FfiConverterRustBuffer.DefaultImpls.lift(this, byValue);
    }

    @Override // uniffi.yttrium.FfiConverterRustBuffer, uniffi.yttrium.FfiConverter
    @NotNull
    /* JADX INFO: renamed from: lower, reason: merged with bridge method [inline-methods] */
    public RustBuffer.ByValue lower2(@NotNull WaitForSuccessException waitForSuccessException) {
        return FfiConverterRustBuffer.DefaultImpls.lower(this, waitForSuccessException);
    }
}
