package u3;

import kotlin.collections.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final int LOG_MAX_BRANCHING_FACTOR = 5;
    public static final int MAX_BRANCHING_FACTOR = 32;
    public static final int MAX_BRANCHING_FACTOR_MINUS_ONE = 31;
    public static final int MAX_SHIFT = 30;

    public static final Object[] a(Object[] objArr, int i10, Object obj) {
        Object[] objArr2 = new Object[objArr.length + 1];
        p.copyInto$default(objArr, objArr2, 0, 0, i10, 6, (Object) null);
        p.copyInto(objArr, objArr2, i10 + 1, i10, objArr.length);
        objArr2[i10] = obj;
        return objArr2;
    }

    public static final Object[] b(Object[] objArr, int i10) {
        Object[] objArr2 = new Object[objArr.length - 1];
        p.copyInto$default(objArr, objArr2, 0, 0, i10, 6, (Object) null);
        p.copyInto(objArr, objArr2, i10, i10 + 1, objArr.length);
        return objArr2;
    }

    public static final int indexSegment(int i10, int i11) {
        return (i10 >> i11) & 31;
    }
}
