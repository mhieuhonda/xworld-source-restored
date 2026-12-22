package t3;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {
    public static final int ENTRY_SIZE = 2;
    public static final int LOG_MAX_BRANCHING_FACTOR = 5;
    public static final int MAX_BRANCHING_FACTOR = 32;
    public static final int MAX_BRANCHING_FACTOR_MINUS_ONE = 31;
    public static final int MAX_SHIFT = 30;

    public static final Object[] a(Object[] objArr, int i10, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        kotlin.collections.p.copyInto$default(objArr, objArr2, 0, 0, i10, 6, (Object) null);
        kotlin.collections.p.copyInto(objArr, objArr2, i10 + 2, i10, objArr.length);
        objArr2[i10] = obj;
        objArr2[i10 + 1] = obj2;
        return objArr2;
    }

    public static final Object[] b(Object[] objArr, int i10) {
        Object[] objArr2 = new Object[objArr.length - 2];
        kotlin.collections.p.copyInto$default(objArr, objArr2, 0, 0, i10, 6, (Object) null);
        kotlin.collections.p.copyInto(objArr, objArr2, i10, i10 + 2, objArr.length);
        return objArr2;
    }

    public static final Object[] c(Object[] objArr, int i10) {
        Object[] objArr2 = new Object[objArr.length - 1];
        kotlin.collections.p.copyInto$default(objArr, objArr2, 0, 0, i10, 6, (Object) null);
        kotlin.collections.p.copyInto(objArr, objArr2, i10, i10 + 1, objArr.length);
        return objArr2;
    }

    public static final Object[] d(Object[] objArr, int i10, int i11, t tVar) {
        Object[] objArr2 = new Object[objArr.length - 1];
        kotlin.collections.p.copyInto$default(objArr, objArr2, 0, 0, i10, 6, (Object) null);
        kotlin.collections.p.copyInto(objArr, objArr2, i10, i10 + 2, i11);
        objArr2[i11 - 2] = tVar;
        kotlin.collections.p.copyInto(objArr, objArr2, i11 - 1, i11, objArr.length);
        return objArr2;
    }

    public static final Object[] e(Object[] objArr, int i10, int i11, Object obj, Object obj2) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        kotlin.collections.p.copyInto(objArrCopyOf, objArrCopyOf, i10 + 2, i10 + 1, objArr.length);
        kotlin.collections.p.copyInto(objArrCopyOf, objArrCopyOf, i11 + 2, i11, i10);
        objArrCopyOf[i11] = obj;
        objArrCopyOf[i11 + 1] = obj2;
        return objArrCopyOf;
    }

    public static final int indexSegment(int i10, int i11) {
        return (i10 >> i11) & 31;
    }
}
