package androidx.compose.runtime.collection;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final /* synthetic */ <T> b MutableVector(int i10) {
        Intrinsics.reifiedOperationMarker(0, "T?");
        return new b(new Object[i10], 0);
    }

    public static /* synthetic */ b MutableVector$default(int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 16;
        }
        Intrinsics.reifiedOperationMarker(0, "T?");
        return new b(new Object[i10], 0);
    }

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

    public static final /* synthetic */ <T> b mutableVectorOf(T... tArr) {
        return new b(tArr, tArr.length);
    }

    public static final /* synthetic */ <T> b MutableVector(int i10, Function1<? super Integer, ? extends T> function1) {
        Intrinsics.reifiedOperationMarker(0, o5.a.GPS_DIRECTION_TRUE);
        Object[] objArr = new Object[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = function1.invoke(Integer.valueOf(i11));
        }
        return new b(objArr, i10);
    }

    public static final /* synthetic */ <T> b mutableVectorOf() {
        Intrinsics.reifiedOperationMarker(0, "T?");
        return new b(new Object[16], 0);
    }
}
