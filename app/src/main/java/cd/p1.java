package cd;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class p1 extends bd.b {

    @NotNull
    public static final p1 INSTANCE = new p1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlinx.serialization.modules.d f16658a = kotlinx.serialization.modules.f.EmptySerializersModule();

    @Override // bd.b, bd.g
    public void encodeEnum(@NotNull ad.f enumDescriptor, int i10) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
    }

    @Override // bd.b, bd.g
    public void encodeString(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // bd.b
    public void encodeValue(@NotNull Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // bd.b, bd.g, bd.e
    @NotNull
    public kotlinx.serialization.modules.d getSerializersModule() {
        return f16658a;
    }

    @Override // bd.b, bd.g
    public void encodeNull() {
    }

    @Override // bd.b, bd.g
    public void encodeBoolean(boolean z10) {
    }

    @Override // bd.b, bd.g
    public void encodeByte(byte b10) {
    }

    @Override // bd.b, bd.g
    public void encodeChar(char c10) {
    }

    @Override // bd.b, bd.g
    public void encodeDouble(double d10) {
    }

    @Override // bd.b, bd.g
    public void encodeFloat(float f10) {
    }

    @Override // bd.b, bd.g
    public void encodeInt(int i10) {
    }

    @Override // bd.b, bd.g
    public void encodeLong(long j10) {
    }

    @Override // bd.b, bd.g
    public void encodeShort(short s10) {
    }
}
