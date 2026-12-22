package cd;

import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements yc.b {
    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void readElement$default(a aVar, bd.d dVar, int i10, Object obj, boolean z10, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if ((i11 & 8) != 0) {
            z10 = true;
        }
        aVar.readElement(dVar, i10, obj, z10);
    }

    public final int a(bd.d dVar, Object obj) {
        int iDecodeCollectionSize = dVar.decodeCollectionSize(getDescriptor());
        checkCapacity(obj, iDecodeCollectionSize);
        return iDecodeCollectionSize;
    }

    public abstract Object builder();

    public abstract int builderSize(Object obj);

    public abstract void checkCapacity(Object obj, int i10);

    @NotNull
    public abstract Iterator<Object> collectionIterator(Object obj);

    public abstract int collectionSize(Object obj);

    @Override // yc.b, yc.a
    public Object deserialize(@NotNull bd.f decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return merge(decoder, null);
    }

    @Override // yc.b, yc.n, yc.a
    @NotNull
    public abstract /* synthetic */ ad.f getDescriptor();

    public final Object merge(@NotNull bd.f decoder, Object obj) {
        Object objBuilder;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if (obj == null || (objBuilder = toBuilder(obj)) == null) {
            objBuilder = builder();
        }
        Object obj2 = objBuilder;
        int iBuilderSize = builderSize(obj2);
        bd.d dVarBeginStructure = decoder.beginStructure(getDescriptor());
        if (!dVarBeginStructure.decodeSequentially()) {
            while (true) {
                int iDecodeElementIndex = dVarBeginStructure.decodeElementIndex(getDescriptor());
                if (iDecodeElementIndex == -1) {
                    break;
                }
                readElement$default(this, dVarBeginStructure, iBuilderSize + iDecodeElementIndex, obj2, false, 8, null);
            }
        } else {
            readAll(dVarBeginStructure, obj2, iBuilderSize, a(dVarBeginStructure, obj2));
        }
        dVarBeginStructure.endStructure(getDescriptor());
        return toResult(obj2);
    }

    public abstract void readAll(@NotNull bd.d dVar, Object obj, int i10, int i11);

    public abstract void readElement(@NotNull bd.d dVar, int i10, Object obj, boolean z10);

    @Override // yc.b, yc.n
    public abstract void serialize(@NotNull bd.g gVar, Object obj);

    public abstract Object toBuilder(Object obj);

    public abstract Object toResult(Object obj);

    public a() {
    }
}
