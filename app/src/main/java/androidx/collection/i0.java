package androidx.collection;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object[] f4200a = new Object[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ObjectList f4201b = new f0(0);

    public static final void a(List list, int i10) {
        int size = list.size();
        if (i10 < 0 || i10 >= size) {
            throw new IndexOutOfBoundsException("Index " + i10 + " is out of bounds. The list has " + size + " elements.");
        }
    }

    public static final void b(List list, int i10, int i11) {
        int size = list.size();
        if (i10 > i11) {
            throw new IllegalArgumentException("Indices are out of order. fromIndex (" + i10 + ") is greater than toIndex (" + i11 + ").");
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i10 + ") is less than 0.");
        }
        if (i11 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i11 + ") is more than than the list size (" + size + ')');
    }

    @NotNull
    public static final <E> ObjectList emptyObjectList() {
        ObjectList objectList = f4201b;
        Intrinsics.checkNotNull(objectList, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>");
        return objectList;
    }

    @NotNull
    public static final <E> f0 mutableObjectListOf() {
        return new f0(0, 1, null);
    }

    @NotNull
    public static final <E> ObjectList objectListOf() {
        ObjectList objectList = f4201b;
        Intrinsics.checkNotNull(objectList, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.objectListOf>");
        return objectList;
    }

    @NotNull
    public static final <E> f0 mutableObjectListOf(E e10) {
        f0 f0Var = new f0(1);
        f0Var.add(e10);
        return f0Var;
    }

    @NotNull
    public static final <E> ObjectList objectListOf(E e10) {
        return mutableObjectListOf(e10);
    }

    @NotNull
    public static final <E> ObjectList objectListOf(E e10, E e11) {
        return mutableObjectListOf(e10, e11);
    }

    @NotNull
    public static final <E> f0 mutableObjectListOf(E e10, E e11) {
        f0 f0Var = new f0(2);
        f0Var.add(e10);
        f0Var.add(e11);
        return f0Var;
    }

    @NotNull
    public static final <E> ObjectList objectListOf(E e10, E e11, E e12) {
        return mutableObjectListOf(e10, e11, e12);
    }

    @NotNull
    public static final <E> ObjectList objectListOf(@NotNull E... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        f0 f0Var = new f0(elements.length);
        f0Var.plusAssign((Object[]) elements);
        return f0Var;
    }

    @NotNull
    public static final <E> f0 mutableObjectListOf(E e10, E e11, E e12) {
        f0 f0Var = new f0(3);
        f0Var.add(e10);
        f0Var.add(e11);
        f0Var.add(e12);
        return f0Var;
    }

    @NotNull
    public static final <E> f0 mutableObjectListOf(@NotNull E... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        f0 f0Var = new f0(elements.length);
        f0Var.plusAssign((Object[]) elements);
        return f0Var;
    }
}
