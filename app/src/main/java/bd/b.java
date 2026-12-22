package bd;

import bd.e;
import bd.g;
import cd.p1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;
import yc.n;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b implements g, e {
    @Override // bd.g
    @NotNull
    public e beginCollection(@NotNull ad.f fVar, int i10) {
        return g.a.beginCollection(this, fVar, i10);
    }

    @Override // bd.g
    @NotNull
    public e beginStructure(@NotNull ad.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // bd.g
    public void encodeBoolean(boolean z10) {
        encodeValue(Boolean.valueOf(z10));
    }

    @Override // bd.e
    public final void encodeBooleanElement(@NotNull ad.f descriptor, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (encodeElement(descriptor, i10)) {
            encodeBoolean(z10);
        }
    }

    @Override // bd.g
    public void encodeByte(byte b10) {
        encodeValue(Byte.valueOf(b10));
    }

    @Override // bd.e
    public final void encodeByteElement(@NotNull ad.f descriptor, int i10, byte b10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (encodeElement(descriptor, i10)) {
            encodeByte(b10);
        }
    }

    @Override // bd.g
    public void encodeChar(char c10) {
        encodeValue(Character.valueOf(c10));
    }

    @Override // bd.e
    public final void encodeCharElement(@NotNull ad.f descriptor, int i10, char c10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (encodeElement(descriptor, i10)) {
            encodeChar(c10);
        }
    }

    @Override // bd.g
    public void encodeDouble(double d10) {
        encodeValue(Double.valueOf(d10));
    }

    @Override // bd.e
    public final void encodeDoubleElement(@NotNull ad.f descriptor, int i10, double d10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (encodeElement(descriptor, i10)) {
            encodeDouble(d10);
        }
    }

    public boolean encodeElement(@NotNull ad.f descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return true;
    }

    @Override // bd.g
    public void encodeEnum(@NotNull ad.f enumDescriptor, int i10) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        encodeValue(Integer.valueOf(i10));
    }

    @Override // bd.g
    public void encodeFloat(float f10) {
        encodeValue(Float.valueOf(f10));
    }

    @Override // bd.e
    public final void encodeFloatElement(@NotNull ad.f descriptor, int i10, float f10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (encodeElement(descriptor, i10)) {
            encodeFloat(f10);
        }
    }

    @Override // bd.g
    @NotNull
    public g encodeInline(@NotNull ad.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // bd.e
    @NotNull
    public final g encodeInlineElement(@NotNull ad.f descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return encodeElement(descriptor, i10) ? encodeInline(descriptor.getElementDescriptor(i10)) : p1.INSTANCE;
    }

    @Override // bd.g
    public void encodeInt(int i10) {
        encodeValue(Integer.valueOf(i10));
    }

    @Override // bd.e
    public final void encodeIntElement(@NotNull ad.f descriptor, int i10, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (encodeElement(descriptor, i10)) {
            encodeInt(i11);
        }
    }

    @Override // bd.g
    public void encodeLong(long j10) {
        encodeValue(Long.valueOf(j10));
    }

    @Override // bd.e
    public final void encodeLongElement(@NotNull ad.f descriptor, int i10, long j10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (encodeElement(descriptor, i10)) {
            encodeLong(j10);
        }
    }

    @Override // bd.g
    public void encodeNotNullMark() {
        g.a.encodeNotNullMark(this);
    }

    @Override // bd.g
    public void encodeNull() {
        throw new SerializationException("'null' is not supported by default");
    }

    @Override // bd.e
    public <T> void encodeNullableSerializableElement(@NotNull ad.f descriptor, int i10, @NotNull n serializer, T t10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (encodeElement(descriptor, i10)) {
            encodeNullableSerializableValue(serializer, t10);
        }
    }

    @Override // bd.g
    public <T> void encodeNullableSerializableValue(@NotNull n nVar, T t10) {
        g.a.encodeNullableSerializableValue(this, nVar, t10);
    }

    @Override // bd.e
    public <T> void encodeSerializableElement(@NotNull ad.f descriptor, int i10, @NotNull n serializer, T t10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (encodeElement(descriptor, i10)) {
            encodeSerializableValue(serializer, t10);
        }
    }

    @Override // bd.g
    public <T> void encodeSerializableValue(@NotNull n nVar, T t10) {
        g.a.encodeSerializableValue(this, nVar, t10);
    }

    @Override // bd.g
    public void encodeShort(short s10) {
        encodeValue(Short.valueOf(s10));
    }

    @Override // bd.e
    public final void encodeShortElement(@NotNull ad.f descriptor, int i10, short s10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (encodeElement(descriptor, i10)) {
            encodeShort(s10);
        }
    }

    @Override // bd.g
    public void encodeString(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        encodeValue(value);
    }

    @Override // bd.e
    public final void encodeStringElement(@NotNull ad.f descriptor, int i10, @NotNull String value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(value, "value");
        if (encodeElement(descriptor, i10)) {
            encodeString(value);
        }
    }

    public void encodeValue(@NotNull Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new SerializationException("Non-serializable " + Reflection.getOrCreateKotlinClass(value.getClass()) + " is not supported by " + Reflection.getOrCreateKotlinClass(getClass()) + " encoder");
    }

    @Override // bd.e
    public void endStructure(@NotNull ad.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // bd.g, bd.e
    @NotNull
    public abstract /* synthetic */ kotlinx.serialization.modules.d getSerializersModule();

    @Override // bd.e
    public boolean shouldEncodeElementDefault(@NotNull ad.f fVar, int i10) {
        return e.a.shouldEncodeElementDefault(this, fVar, i10);
    }
}
