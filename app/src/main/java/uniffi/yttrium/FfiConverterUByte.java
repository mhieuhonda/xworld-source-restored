package uniffi.yttrium;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.FfiConverter;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0003H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0002H\u0016ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\"\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, d2 = {"Luniffi/yttrium/FfiConverterUByte;", "Luniffi/yttrium/FfiConverter;", "Lkotlin/n;", "", "<init>", "()V", "value", "lift-Wa3L5BU", "(B)B", "lift", "Ljava/nio/ByteBuffer;", "buf", "read-Wa3L5BU", "(Ljava/nio/ByteBuffer;)B", "read", "lower-7apg3OU", "(B)Ljava/lang/Byte;", "lower", "Lkotlin/r;", "allocationSize-qRK8ubM", "(B)J", "allocationSize", "", "write-0ky7B_Q", "(BLjava/nio/ByteBuffer;)V", "write", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FfiConverterUByte implements FfiConverter<n, Byte> {

    @NotNull
    public static final FfiConverterUByte INSTANCE = new FfiConverterUByte();

    private FfiConverterUByte() {
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI */
    public /* bridge */ /* synthetic */ long mo6638allocationSizeI7RO_PI(n nVar) {
        return m6719allocationSizeqRK8ubM(nVar.getData());
    }

    /* JADX INFO: renamed from: allocationSize-qRK8ubM, reason: not valid java name */
    public long m6719allocationSizeqRK8ubM(byte value) {
        return 1L;
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: lift */
    public /* bridge */ /* synthetic */ n lift2(Byte b10) {
        return n.m4946boximpl(m6720liftWa3L5BU(b10.byteValue()));
    }

    /* JADX INFO: renamed from: lift-Wa3L5BU, reason: not valid java name */
    public byte m6720liftWa3L5BU(byte value) {
        return n.m4947constructorimpl(value);
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ n liftFromRustBuffer(RustBuffer.ByValue byValue) {
        return n.m4946boximpl(m6721liftFromRustBufferWa3L5BU(byValue));
    }

    /* JADX INFO: renamed from: liftFromRustBuffer-Wa3L5BU, reason: not valid java name */
    public byte m6721liftFromRustBufferWa3L5BU(@NotNull RustBuffer.ByValue byValue) {
        return ((n) FfiConverter.DefaultImpls.liftFromRustBuffer(this, byValue)).getData();
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: lower */
    public /* bridge */ /* synthetic */ Byte lower2(n nVar) {
        return m6722lower7apg3OU(nVar.getData());
    }

    @NotNull
    /* JADX INFO: renamed from: lower-7apg3OU, reason: not valid java name */
    public Byte m6722lower7apg3OU(byte value) {
        return Byte.valueOf(value);
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ RustBuffer.ByValue lowerIntoRustBuffer(n nVar) {
        return m6723lowerIntoRustBuffer7apg3OU(nVar.getData());
    }

    @NotNull
    /* JADX INFO: renamed from: lowerIntoRustBuffer-7apg3OU, reason: not valid java name */
    public RustBuffer.ByValue m6723lowerIntoRustBuffer7apg3OU(byte b10) {
        return FfiConverter.DefaultImpls.lowerIntoRustBuffer(this, n.m4946boximpl(b10));
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ n read(ByteBuffer byteBuffer) {
        return n.m4946boximpl(m6724readWa3L5BU(byteBuffer));
    }

    /* JADX INFO: renamed from: read-Wa3L5BU, reason: not valid java name */
    public byte m6724readWa3L5BU(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        return m6720liftWa3L5BU(buf.get());
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ void write(n nVar, ByteBuffer byteBuffer) {
        m6725write0ky7B_Q(nVar.getData(), byteBuffer);
    }

    /* JADX INFO: renamed from: write-0ky7B_Q, reason: not valid java name */
    public void m6725write0ky7B_Q(byte value, @NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        buf.put(value);
    }
}
