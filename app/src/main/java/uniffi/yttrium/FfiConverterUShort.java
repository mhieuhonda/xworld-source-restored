package uniffi.yttrium;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.u;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.FfiConverter;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0003H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0002H\u0016ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\"\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, d2 = {"Luniffi/yttrium/FfiConverterUShort;", "Luniffi/yttrium/FfiConverter;", "Lkotlin/u;", "", "<init>", "()V", "value", "lift-BwKQO78", "(S)S", "lift", "Ljava/nio/ByteBuffer;", "buf", "read-BwKQO78", "(Ljava/nio/ByteBuffer;)S", "read", "lower-xj2QHRw", "(S)Ljava/lang/Short;", "lower", "Lkotlin/r;", "allocationSize-AGRhNks", "(S)J", "allocationSize", "", "write-vckuEUM", "(SLjava/nio/ByteBuffer;)V", "write", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FfiConverterUShort implements FfiConverter<u, Short> {

    @NotNull
    public static final FfiConverterUShort INSTANCE = new FfiConverterUShort();

    private FfiConverterUShort() {
    }

    /* JADX INFO: renamed from: allocationSize-AGRhNks, reason: not valid java name */
    public long m6733allocationSizeAGRhNks(short value) {
        return 2L;
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI */
    public /* bridge */ /* synthetic */ long mo6638allocationSizeI7RO_PI(u uVar) {
        return m6733allocationSizeAGRhNks(uVar.getData());
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: lift */
    public /* bridge */ /* synthetic */ u lift2(Short sh2) {
        return u.m5163boximpl(m6734liftBwKQO78(sh2.shortValue()));
    }

    /* JADX INFO: renamed from: lift-BwKQO78, reason: not valid java name */
    public short m6734liftBwKQO78(short value) {
        return u.m5164constructorimpl(value);
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ u liftFromRustBuffer(RustBuffer.ByValue byValue) {
        return u.m5163boximpl(m6735liftFromRustBufferBwKQO78(byValue));
    }

    /* JADX INFO: renamed from: liftFromRustBuffer-BwKQO78, reason: not valid java name */
    public short m6735liftFromRustBufferBwKQO78(@NotNull RustBuffer.ByValue byValue) {
        return ((u) FfiConverter.DefaultImpls.liftFromRustBuffer(this, byValue)).getData();
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: lower */
    public /* bridge */ /* synthetic */ Short lower2(u uVar) {
        return m6736lowerxj2QHRw(uVar.getData());
    }

    @NotNull
    /* JADX INFO: renamed from: lower-xj2QHRw, reason: not valid java name */
    public Short m6736lowerxj2QHRw(short value) {
        return Short.valueOf(value);
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ RustBuffer.ByValue lowerIntoRustBuffer(u uVar) {
        return m6737lowerIntoRustBufferxj2QHRw(uVar.getData());
    }

    @NotNull
    /* JADX INFO: renamed from: lowerIntoRustBuffer-xj2QHRw, reason: not valid java name */
    public RustBuffer.ByValue m6737lowerIntoRustBufferxj2QHRw(short s10) {
        return FfiConverter.DefaultImpls.lowerIntoRustBuffer(this, u.m5163boximpl(s10));
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ u read(ByteBuffer byteBuffer) {
        return u.m5163boximpl(m6738readBwKQO78(byteBuffer));
    }

    /* JADX INFO: renamed from: read-BwKQO78, reason: not valid java name */
    public short m6738readBwKQO78(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        return m6734liftBwKQO78(buf.getShort());
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ void write(u uVar, ByteBuffer byteBuffer) {
        m6739writevckuEUM(uVar.getData(), byteBuffer);
    }

    /* JADX INFO: renamed from: write-vckuEUM, reason: not valid java name */
    public void m6739writevckuEUM(short value, @NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        buf.putShort(value);
    }
}
