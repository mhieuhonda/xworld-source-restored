package uniffi.yttrium;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.r;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.FfiConverter;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0003H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\bJ\"\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, d2 = {"Luniffi/yttrium/FfiConverterULong;", "Luniffi/yttrium/FfiConverter;", "Lkotlin/r;", "", "<init>", "()V", "value", "lift-I7RO_PI", "(J)J", "lift", "Ljava/nio/ByteBuffer;", "buf", "read-I7RO_PI", "(Ljava/nio/ByteBuffer;)J", "read", "lower-VKZWuLQ", "(J)Ljava/lang/Long;", "lower", "allocationSize-PUiSbYQ", "allocationSize", "", "write-4PLdz1A", "(JLjava/nio/ByteBuffer;)V", "write", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FfiConverterULong implements FfiConverter<r, Long> {

    @NotNull
    public static final FfiConverterULong INSTANCE = new FfiConverterULong();

    private FfiConverterULong() {
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI */
    public /* bridge */ /* synthetic */ long mo6638allocationSizeI7RO_PI(r rVar) {
        return m6726allocationSizePUiSbYQ(rVar.getData());
    }

    /* JADX INFO: renamed from: allocationSize-PUiSbYQ, reason: not valid java name */
    public long m6726allocationSizePUiSbYQ(long value) {
        return 8L;
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: lift */
    public /* bridge */ /* synthetic */ r lift2(Long l10) {
        return r.m4996boximpl(m6727liftI7RO_PI(l10.longValue()));
    }

    /* JADX INFO: renamed from: lift-I7RO_PI, reason: not valid java name */
    public long m6727liftI7RO_PI(long value) {
        return r.m4997constructorimpl(value);
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ r liftFromRustBuffer(RustBuffer.ByValue byValue) {
        return r.m4996boximpl(m6728liftFromRustBufferI7RO_PI(byValue));
    }

    /* JADX INFO: renamed from: liftFromRustBuffer-I7RO_PI, reason: not valid java name */
    public long m6728liftFromRustBufferI7RO_PI(@NotNull RustBuffer.ByValue byValue) {
        return ((r) FfiConverter.DefaultImpls.liftFromRustBuffer(this, byValue)).getData();
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: lower */
    public /* bridge */ /* synthetic */ Long lower2(r rVar) {
        return m6729lowerVKZWuLQ(rVar.getData());
    }

    @NotNull
    /* JADX INFO: renamed from: lower-VKZWuLQ, reason: not valid java name */
    public Long m6729lowerVKZWuLQ(long value) {
        return Long.valueOf(value);
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ RustBuffer.ByValue lowerIntoRustBuffer(r rVar) {
        return m6730lowerIntoRustBufferVKZWuLQ(rVar.getData());
    }

    @NotNull
    /* JADX INFO: renamed from: lowerIntoRustBuffer-VKZWuLQ, reason: not valid java name */
    public RustBuffer.ByValue m6730lowerIntoRustBufferVKZWuLQ(long j10) {
        return FfiConverter.DefaultImpls.lowerIntoRustBuffer(this, r.m4996boximpl(j10));
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ r read(ByteBuffer byteBuffer) {
        return r.m4996boximpl(m6731readI7RO_PI(byteBuffer));
    }

    /* JADX INFO: renamed from: read-I7RO_PI, reason: not valid java name */
    public long m6731readI7RO_PI(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        return m6727liftI7RO_PI(buf.getLong());
    }

    @Override // uniffi.yttrium.FfiConverter
    public /* bridge */ /* synthetic */ void write(r rVar, ByteBuffer byteBuffer) {
        m6732write4PLdz1A(rVar.getData(), byteBuffer);
    }

    /* JADX INFO: renamed from: write-4PLdz1A, reason: not valid java name */
    public void m6732write4PLdz1A(long value, @NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        buf.putLong(value);
    }
}
