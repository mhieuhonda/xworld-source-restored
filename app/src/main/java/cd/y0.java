package cd;

import bd.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class y0 implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yc.b f16706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yc.b f16707b;

    public /* synthetic */ y0(yc.b bVar, yc.b bVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, bVar2);
    }

    @Override // yc.b, yc.a
    public Object deserialize(@NotNull bd.f decoder) {
        Object result;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        ad.f descriptor = getDescriptor();
        bd.d dVarBeginStructure = decoder.beginStructure(descriptor);
        if (dVarBeginStructure.decodeSequentially()) {
            result = toResult(d.b.decodeSerializableElement$default(dVarBeginStructure, getDescriptor(), 0, getKeySerializer(), null, 8, null), d.b.decodeSerializableElement$default(dVarBeginStructure, getDescriptor(), 1, getValueSerializer(), null, 8, null));
        } else {
            Object objDecodeSerializableElement$default = d3.f16582a;
            Object objDecodeSerializableElement$default2 = d3.f16582a;
            while (true) {
                int iDecodeElementIndex = dVarBeginStructure.decodeElementIndex(getDescriptor());
                if (iDecodeElementIndex != -1) {
                    if (iDecodeElementIndex == 0) {
                        objDecodeSerializableElement$default = d.b.decodeSerializableElement$default(dVarBeginStructure, getDescriptor(), 0, getKeySerializer(), null, 8, null);
                    } else {
                        if (iDecodeElementIndex != 1) {
                            throw new SerializationException("Invalid index: " + iDecodeElementIndex);
                        }
                        objDecodeSerializableElement$default2 = d.b.decodeSerializableElement$default(dVarBeginStructure, getDescriptor(), 1, getValueSerializer(), null, 8, null);
                    }
                } else {
                    if (objDecodeSerializableElement$default == d3.f16582a) {
                        throw new SerializationException("Element 'key' is missing");
                    }
                    if (objDecodeSerializableElement$default2 == d3.f16582a) {
                        throw new SerializationException("Element 'value' is missing");
                    }
                    result = toResult(objDecodeSerializableElement$default, objDecodeSerializableElement$default2);
                }
            }
        }
        dVarBeginStructure.endStructure(descriptor);
        return result;
    }

    @Override // yc.b, yc.n, yc.a
    @NotNull
    public abstract /* synthetic */ ad.f getDescriptor();

    public abstract Object getKey(Object obj);

    @NotNull
    public final yc.b getKeySerializer() {
        return this.f16706a;
    }

    public abstract Object getValue(Object obj);

    @NotNull
    public final yc.b getValueSerializer() {
        return this.f16707b;
    }

    @Override // yc.b, yc.n
    public void serialize(@NotNull bd.g encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        bd.e eVarBeginStructure = encoder.beginStructure(getDescriptor());
        eVarBeginStructure.encodeSerializableElement(getDescriptor(), 0, this.f16706a, getKey(obj));
        eVarBeginStructure.encodeSerializableElement(getDescriptor(), 1, this.f16707b, getValue(obj));
        eVarBeginStructure.endStructure(getDescriptor());
    }

    public abstract Object toResult(Object obj, Object obj2);

    public y0(yc.b bVar, yc.b bVar2) {
        this.f16706a = bVar;
        this.f16707b = bVar2;
    }
}
