package cd;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class x extends w {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(@NotNull yc.b element) {
        super(element, null);
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // cd.a
    @NotNull
    public Iterator<Object> collectionIterator(@NotNull Collection<Object> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        return collection.iterator();
    }

    @Override // cd.a
    public int collectionSize(@NotNull Collection<Object> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        return collection.size();
    }
}
