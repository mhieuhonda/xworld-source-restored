package cd;

import bd.e;
import bd.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a3 implements bd.g, bd.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f16569a = new ArrayList();

    private final boolean a(ad.f fVar, int i10) {
        pushTag(getTag(fVar, i10));
        return true;
    }

    @Override // bd.g
    @NotNull
    public bd.e beginCollection(@NotNull ad.f fVar, int i10) {
        return g.a.beginCollection(this, fVar, i10);
    }

    @Override // bd.g
    @NotNull
    public bd.e beginStructure(@NotNull ad.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // bd.g
    public final void encodeBoolean(boolean z10) {
        encodeTaggedBoolean(popTag(), z10);
    }

    @Override // bd.e
    public final void encodeBooleanElement(@NotNull ad.f descriptor, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        encodeTaggedBoolean(getTag(descriptor, i10), z10);
    }

    @Override // bd.g
    public final void encodeByte(byte b10) {
        encodeTaggedByte(popTag(), b10);
    }

    @Override // bd.e
    public final void encodeByteElement(@NotNull ad.f descriptor, int i10, byte b10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        encodeTaggedByte(getTag(descriptor, i10), b10);
    }

    @Override // bd.g
    public final void encodeChar(char c10) {
        encodeTaggedChar(popTag(), c10);
    }

    @Override // bd.e
    public final void encodeCharElement(@NotNull ad.f descriptor, int i10, char c10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        encodeTaggedChar(getTag(descriptor, i10), c10);
    }

    @Override // bd.g
    public final void encodeDouble(double d10) {
        encodeTaggedDouble(popTag(), d10);
    }

    @Override // bd.e
    public final void encodeDoubleElement(@NotNull ad.f descriptor, int i10, double d10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        encodeTaggedDouble(getTag(descriptor, i10), d10);
    }

    @Override // bd.g
    public final void encodeEnum(@NotNull ad.f enumDescriptor, int i10) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        encodeTaggedEnum(popTag(), enumDescriptor, i10);
    }

    @Override // bd.g
    public final void encodeFloat(float f10) {
        encodeTaggedFloat(popTag(), f10);
    }

    @Override // bd.e
    public final void encodeFloatElement(@NotNull ad.f descriptor, int i10, float f10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        encodeTaggedFloat(getTag(descriptor, i10), f10);
    }

    @Override // bd.g
    @NotNull
    public bd.g encodeInline(@NotNull ad.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return encodeTaggedInline(popTag(), descriptor);
    }

    @Override // bd.e
    @NotNull
    public final bd.g encodeInlineElement(@NotNull ad.f descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return encodeTaggedInline(getTag(descriptor, i10), descriptor.getElementDescriptor(i10));
    }

    @Override // bd.g
    public final void encodeInt(int i10) {
        encodeTaggedInt(popTag(), i10);
    }

    @Override // bd.e
    public final void encodeIntElement(@NotNull ad.f descriptor, int i10, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        encodeTaggedInt(getTag(descriptor, i10), i11);
    }

    @Override // bd.g
    public final void encodeLong(long j10) {
        encodeTaggedLong(popTag(), j10);
    }

    @Override // bd.e
    public final void encodeLongElement(@NotNull ad.f descriptor, int i10, long j10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        encodeTaggedLong(getTag(descriptor, i10), j10);
    }

    @Override // bd.g
    public void encodeNotNullMark() {
        encodeTaggedNonNullMark(getCurrentTag());
    }

    @Override // bd.g
    public void encodeNull() {
        encodeTaggedNull(popTag());
    }

    @Override // bd.e
    public <T> void encodeNullableSerializableElement(@NotNull ad.f descriptor, int i10, @NotNull yc.n serializer, T t10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (a(descriptor, i10)) {
            encodeNullableSerializableValue(serializer, t10);
        }
    }

    @Override // bd.g
    public <T> void encodeNullableSerializableValue(@NotNull yc.n nVar, T t10) {
        g.a.encodeNullableSerializableValue(this, nVar, t10);
    }

    @Override // bd.e
    public <T> void encodeSerializableElement(@NotNull ad.f descriptor, int i10, @NotNull yc.n serializer, T t10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (a(descriptor, i10)) {
            encodeSerializableValue(serializer, t10);
        }
    }

    @Override // bd.g
    public <T> void encodeSerializableValue(@NotNull yc.n nVar, T t10) {
        g.a.encodeSerializableValue(this, nVar, t10);
    }

    @Override // bd.g
    public final void encodeShort(short s10) {
        encodeTaggedShort(popTag(), s10);
    }

    @Override // bd.e
    public final void encodeShortElement(@NotNull ad.f descriptor, int i10, short s10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        encodeTaggedShort(getTag(descriptor, i10), s10);
    }

    @Override // bd.g
    public final void encodeString(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        encodeTaggedString(popTag(), value);
    }

    @Override // bd.e
    public final void encodeStringElement(@NotNull ad.f descriptor, int i10, @NotNull String value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(value, "value");
        encodeTaggedString(getTag(descriptor, i10), value);
    }

    public void encodeTaggedBoolean(Object obj, boolean z10) {
        encodeTaggedValue(obj, Boolean.valueOf(z10));
    }

    public void encodeTaggedByte(Object obj, byte b10) {
        encodeTaggedValue(obj, Byte.valueOf(b10));
    }

    public void encodeTaggedChar(Object obj, char c10) {
        encodeTaggedValue(obj, Character.valueOf(c10));
    }

    public void encodeTaggedDouble(Object obj, double d10) {
        encodeTaggedValue(obj, Double.valueOf(d10));
    }

    public void encodeTaggedEnum(Object obj, @NotNull ad.f enumDescriptor, int i10) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        encodeTaggedValue(obj, Integer.valueOf(i10));
    }

    public void encodeTaggedFloat(Object obj, float f10) {
        encodeTaggedValue(obj, Float.valueOf(f10));
    }

    @NotNull
    public bd.g encodeTaggedInline(Object obj, @NotNull ad.f inlineDescriptor) {
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        pushTag(obj);
        return this;
    }

    public void encodeTaggedInt(Object obj, int i10) {
        encodeTaggedValue(obj, Integer.valueOf(i10));
    }

    public void encodeTaggedLong(Object obj, long j10) {
        encodeTaggedValue(obj, Long.valueOf(j10));
    }

    public void encodeTaggedNull(Object obj) {
        throw new SerializationException("null is not supported");
    }

    public void encodeTaggedShort(Object obj, short s10) {
        encodeTaggedValue(obj, Short.valueOf(s10));
    }

    public void encodeTaggedString(Object obj, @NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        encodeTaggedValue(obj, value);
    }

    public void encodeTaggedValue(Object obj, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new SerializationException("Non-serializable " + Reflection.getOrCreateKotlinClass(value.getClass()) + " is not supported by " + Reflection.getOrCreateKotlinClass(getClass()) + " encoder");
    }

    public void endEncode(@NotNull ad.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // bd.e
    public final void endStructure(@NotNull ad.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (!this.f16569a.isEmpty()) {
            popTag();
        }
        endEncode(descriptor);
    }

    public final Object getCurrentTag() {
        return kotlin.collections.p0.last((List) this.f16569a);
    }

    public final Object getCurrentTagOrNull() {
        return kotlin.collections.p0.lastOrNull((List) this.f16569a);
    }

    @Override // bd.g, bd.e
    @NotNull
    public kotlinx.serialization.modules.d getSerializersModule() {
        return kotlinx.serialization.modules.f.EmptySerializersModule();
    }

    public abstract Object getTag(@NotNull ad.f fVar, int i10);

    public final Object popTag() {
        if (this.f16569a.isEmpty()) {
            throw new SerializationException("No tag in stack for requested element");
        }
        ArrayList arrayList = this.f16569a;
        return arrayList.remove(kotlin.collections.f0.getLastIndex(arrayList));
    }

    public final void pushTag(Object obj) {
        this.f16569a.add(obj);
    }

    @Override // bd.e
    public boolean shouldEncodeElementDefault(@NotNull ad.f fVar, int i10) {
        return e.a.shouldEncodeElementDefault(this, fVar, i10);
    }

    public void encodeTaggedNonNullMark(Object obj) {
    }
}
