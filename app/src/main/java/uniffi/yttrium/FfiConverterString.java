package uniffi.yttrium;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import kotlin.jvm.internal.Intrinsics;
import kotlin.r;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.FfiConverter;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, d2 = {"Luniffi/yttrium/FfiConverterString;", "Luniffi/yttrium/FfiConverter;", "", "Luniffi/yttrium/RustBuffer$ByValue;", "<init>", "()V", "value", "lift", "(Luniffi/yttrium/RustBuffer$ByValue;)Ljava/lang/String;", "Ljava/nio/ByteBuffer;", "buf", "read", "(Ljava/nio/ByteBuffer;)Ljava/lang/String;", "toUtf8", "(Ljava/lang/String;)Ljava/nio/ByteBuffer;", "lower", "(Ljava/lang/String;)Luniffi/yttrium/RustBuffer$ByValue;", "Lkotlin/r;", "allocationSize-I7RO_PI", "(Ljava/lang/String;)J", "allocationSize", "", "write", "(Ljava/lang/String;Ljava/nio/ByteBuffer;)V", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FfiConverterString implements FfiConverter<String, RustBuffer.ByValue> {

    @NotNull
    public static final FfiConverterString INSTANCE = new FfiConverterString();

    private FfiConverterString() {
    }

    @NotNull
    public final ByteBuffer toUtf8(@NotNull String value) throws CharacterCodingException {
        Intrinsics.checkNotNullParameter(value, "value");
        CharsetEncoder charsetEncoderNewEncoder = Charsets.UTF_8.newEncoder();
        charsetEncoderNewEncoder.onMalformedInput(CodingErrorAction.REPORT);
        ByteBuffer byteBufferEncode = charsetEncoderNewEncoder.encode(CharBuffer.wrap(value));
        Intrinsics.checkNotNullExpressionValue(byteBufferEncode, "run(...)");
        return byteBufferEncode;
    }

    @Override // uniffi.yttrium.FfiConverter
    /* JADX INFO: renamed from: allocationSize-I7RO_PI, reason: avoid collision after fix types in other method and not valid java name and merged with bridge method [inline-methods] */
    public long mo6638allocationSizeI7RO_PI(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return r.m4997constructorimpl(r.m4997constructorimpl(r.m4997constructorimpl(value.length()) * 3) + 4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E */
    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    /* JADX INFO: renamed from: lift, reason: avoid collision after fix types in other method */
    public String lift2(@NotNull RustBuffer.ByValue value) throws InternalException, E {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            byte[] bArr = new byte[(int) value.len];
            ByteBuffer byteBufferAsByteBuffer = value.asByteBuffer();
            Intrinsics.checkNotNull(byteBufferAsByteBuffer);
            byteBufferAsByteBuffer.get(bArr);
            return new String(bArr, Charsets.UTF_8);
        } finally {
            RustBuffer.INSTANCE.free$android_release(value);
        }
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public String liftFromRustBuffer(@NotNull RustBuffer.ByValue byValue) {
        return (String) FfiConverter.DefaultImpls.liftFromRustBuffer(this, byValue);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E */
    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    /* JADX INFO: renamed from: lower, reason: avoid collision after fix types in other method */
    public RustBuffer.ByValue lower2(@NotNull String value) throws CharacterCodingException, InternalException, E {
        Intrinsics.checkNotNullParameter(value, "value");
        ByteBuffer utf8 = toUtf8(value);
        RustBuffer.ByValue byValueM6761allocVKZWuLQ$android_release = RustBuffer.INSTANCE.m6761allocVKZWuLQ$android_release(r.m4997constructorimpl(utf8.limit()));
        ByteBuffer byteBufferAsByteBuffer = byValueM6761allocVKZWuLQ$android_release.asByteBuffer();
        Intrinsics.checkNotNull(byteBufferAsByteBuffer);
        byteBufferAsByteBuffer.put(utf8);
        return byValueM6761allocVKZWuLQ$android_release;
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public RustBuffer.ByValue lowerIntoRustBuffer(@NotNull String str) {
        return FfiConverter.DefaultImpls.lowerIntoRustBuffer(this, str);
    }

    @Override // uniffi.yttrium.FfiConverter
    @NotNull
    public String read(@NotNull ByteBuffer buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        byte[] bArr = new byte[buf.getInt()];
        buf.get(bArr);
        return new String(bArr, Charsets.UTF_8);
    }

    @Override // uniffi.yttrium.FfiConverter
    public void write(@NotNull String value, @NotNull ByteBuffer buf) throws CharacterCodingException {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(buf, "buf");
        ByteBuffer utf8 = toUtf8(value);
        buf.putInt(utf8.limit());
        buf.put(utf8);
    }
}
