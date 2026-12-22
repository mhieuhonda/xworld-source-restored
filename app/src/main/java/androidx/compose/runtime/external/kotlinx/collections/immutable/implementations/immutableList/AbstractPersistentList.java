package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import s3.g;
import s3.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractPersistentList extends kotlin.collections.d implements s3.i {
    public static final int $stable = 0;

    @Override // java.util.Collection, java.util.List, s3.i, s3.g
    @NotNull
    public abstract /* synthetic */ s3.g add(Object obj);

    @Override // java.util.List, s3.i
    @NotNull
    public abstract /* synthetic */ s3.i add(int i10, Object obj);

    @Override // java.util.Collection, java.util.List, s3.i, s3.g, s3.i
    @NotNull
    public abstract /* synthetic */ s3.i add(Object obj);

    @Override // java.util.Collection, java.util.List, s3.i, s3.g
    public /* bridge */ /* synthetic */ s3.g addAll(Collection collection) {
        return addAll((Collection<Object>) collection);
    }

    @Override // s3.i, s3.g
    @NotNull
    public abstract /* synthetic */ g.a builder();

    @Override // s3.i, s3.g
    @NotNull
    public abstract /* synthetic */ i.a builder();

    @Override // kotlin.collections.b, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // kotlin.collections.b, java.util.Collection, java.util.List
    public boolean containsAll(@NotNull Collection<? extends Object> collection) {
        Collection<? extends Object> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlin.collections.d, kotlin.collections.b, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<Object> iterator() {
        return listIterator();
    }

    @Override // kotlin.collections.d, java.util.List
    @NotNull
    public ListIterator<Object> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List, s3.i, s3.g
    public /* bridge */ /* synthetic */ s3.g removeAll(Collection collection) {
        return removeAll((Collection<Object>) collection);
    }

    @Override // s3.i, s3.g
    @NotNull
    public abstract /* synthetic */ s3.g removeAll(@NotNull Function1 function1);

    @Override // s3.i, s3.g
    @NotNull
    public abstract /* synthetic */ s3.i removeAll(@NotNull Function1 function1);

    @Override // s3.i
    @NotNull
    public abstract /* synthetic */ s3.i removeAt(int i10);

    @Override // java.util.Collection, java.util.List, s3.i, s3.g
    public /* bridge */ /* synthetic */ s3.g retainAll(Collection collection) {
        return retainAll((Collection<Object>) collection);
    }

    @Override // kotlin.collections.d, java.util.List, s3.i
    @NotNull
    public abstract /* synthetic */ s3.i set(int i10, Object obj);

    @Override // java.util.Collection, java.util.List, s3.i, s3.g, s3.i
    @NotNull
    public s3.i addAll(@NotNull Collection<Object> collection) {
        i.a aVarBuilder = builder();
        aVarBuilder.addAll(collection);
        return aVarBuilder.build();
    }

    @Override // java.util.Collection, java.util.List, s3.i, s3.g
    @NotNull
    public s3.i clear() {
        return j.persistentVectorOf();
    }

    @Override // java.util.Collection, java.util.List, s3.i, s3.g
    @NotNull
    public s3.i remove(Object obj) {
        int iIndexOf = indexOf(obj);
        return iIndexOf != -1 ? removeAt(iIndexOf) : this;
    }

    @Override // java.util.Collection, java.util.List, s3.i, s3.g, s3.i
    @NotNull
    public s3.i removeAll(@NotNull final Collection<Object> collection) {
        return removeAll((Function1) new Function1<Object, Boolean>() { // from class: androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList.removeAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(collection.contains(obj));
            }
        });
    }

    @Override // java.util.Collection, java.util.List, s3.i, s3.g, s3.i
    @NotNull
    public s3.i retainAll(@NotNull final Collection<Object> collection) {
        return removeAll((Function1) new Function1<Object, Boolean>() { // from class: androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList.retainAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(!collection.contains(obj));
            }
        });
    }

    @Override // kotlin.collections.d, java.util.List, s3.i, s3.d
    @NotNull
    public s3.d subList(int i10, int i11) {
        return s3.c.b(this, i10, i11);
    }

    @Override // java.util.List, s3.i
    @NotNull
    public s3.i addAll(int i10, @NotNull Collection<Object> collection) {
        i.a aVarBuilder = builder();
        aVarBuilder.addAll(i10, collection);
        return aVarBuilder.build();
    }
}
