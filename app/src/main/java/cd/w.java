package cd;

import bd.d;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class w extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yc.b f16695a;

    public /* synthetic */ w(yc.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    @Override // cd.a, yc.b, yc.n, yc.a
    @NotNull
    public abstract ad.f getDescriptor();

    public abstract void insert(Object obj, int i10, Object obj2);

    @Override // cd.a
    public final void readAll(@NotNull bd.d decoder, Object obj, int i10, int i11) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if (i11 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            readElement(decoder, i10 + i12, obj, false);
        }
    }

    @Override // cd.a
    public void readElement(@NotNull bd.d decoder, int i10, Object obj, boolean z10) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        insert(obj, i10, d.b.decodeSerializableElement$default(decoder, getDescriptor(), i10, this.f16695a, null, 8, null));
    }

    @Override // cd.a, yc.b, yc.n
    public void serialize(@NotNull bd.g encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iCollectionSize = collectionSize(obj);
        ad.f descriptor = getDescriptor();
        bd.e eVarBeginCollection = encoder.beginCollection(descriptor, iCollectionSize);
        Iterator<Object> itCollectionIterator = collectionIterator(obj);
        for (int i10 = 0; i10 < iCollectionSize; i10++) {
            eVarBeginCollection.encodeSerializableElement(getDescriptor(), i10, this.f16695a, itCollectionIterator.next());
        }
        eVarBeginCollection.endStructure(descriptor);
    }

    public w(yc.b bVar) {
        super(null);
        this.f16695a = bVar;
    }
}
