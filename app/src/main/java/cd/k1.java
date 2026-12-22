package cd;

import bd.d;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class k1 extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yc.b f16640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yc.b f16641b;

    public /* synthetic */ k1(yc.b bVar, yc.b bVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, bVar2);
    }

    @Override // cd.a, yc.b, yc.n, yc.a
    @NotNull
    public abstract ad.f getDescriptor();

    @NotNull
    public final yc.b getKeySerializer() {
        return this.f16640a;
    }

    @NotNull
    public final yc.b getValueSerializer() {
        return this.f16641b;
    }

    public abstract void insertKeyValuePair(@NotNull Map<Object, Object> map, int i10, Object obj, Object obj2);

    @Override // cd.a, yc.b, yc.n
    public void serialize(@NotNull bd.g encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iCollectionSize = collectionSize(obj);
        ad.f descriptor = getDescriptor();
        bd.e eVarBeginCollection = encoder.beginCollection(descriptor, iCollectionSize);
        Iterator<Object> itCollectionIterator = collectionIterator(obj);
        int i10 = 0;
        while (itCollectionIterator.hasNext()) {
            Map.Entry entry = (Map.Entry) itCollectionIterator.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i11 = i10 + 1;
            eVarBeginCollection.encodeSerializableElement(getDescriptor(), i10, getKeySerializer(), key);
            i10 += 2;
            eVarBeginCollection.encodeSerializableElement(getDescriptor(), i11, getValueSerializer(), value);
        }
        eVarBeginCollection.endStructure(descriptor);
    }

    public k1(yc.b bVar, yc.b bVar2) {
        super(null);
        this.f16640a = bVar;
        this.f16641b = bVar2;
    }

    @Override // cd.a
    public final void readAll(@NotNull bd.d decoder, @NotNull Map<Object, Object> builder, int i10, int i11) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (i11 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        kotlin.ranges.c cVarStep = kotlin.ranges.f.step(kotlin.ranges.f.until(0, i11 * 2), 2);
        int first = cVarStep.getFirst();
        int last = cVarStep.getLast();
        int step = cVarStep.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return;
        }
        while (true) {
            readElement(decoder, i10 + first, builder, false);
            if (first == last) {
                return;
            } else {
                first += step;
            }
        }
    }

    @Override // cd.a
    public final void readElement(@NotNull bd.d decoder, int i10, @NotNull Map<Object, Object> builder, boolean z10) {
        int iDecodeElementIndex;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Object objDecodeSerializableElement$default = d.b.decodeSerializableElement$default(decoder, getDescriptor(), i10, this.f16640a, null, 8, null);
        if (z10) {
            iDecodeElementIndex = decoder.decodeElementIndex(getDescriptor());
            if (iDecodeElementIndex != i10 + 1) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + i10 + ", returned index for value: " + iDecodeElementIndex).toString());
            }
        } else {
            iDecodeElementIndex = i10 + 1;
        }
        int i11 = iDecodeElementIndex;
        builder.put(objDecodeSerializableElement$default, (!builder.containsKey(objDecodeSerializableElement$default) || (this.f16641b.getDescriptor().getKind() instanceof ad.e)) ? d.b.decodeSerializableElement$default(decoder, getDescriptor(), i11, this.f16641b, null, 8, null) : decoder.decodeSerializableElement(getDescriptor(), i11, this.f16641b, kotlin.collections.c1.getValue(builder, objDecodeSerializableElement$default)));
    }
}
