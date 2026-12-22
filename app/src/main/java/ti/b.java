package ti;

import java.lang.reflect.Array;
import java.util.Arrays;
import org.junit.internal.ArrayComparisonFailure;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public final int a(Object obj, Object obj2, String str) {
        if (obj == null) {
            si.c.fail(str + "expected array was null");
        }
        if (obj2 == null) {
            si.c.fail(str + "actual array was null");
        }
        int length = Array.getLength(obj2);
        int length2 = Array.getLength(obj);
        if (length != length2) {
            si.c.fail(str + "array lengths differed, expected.length=" + length2 + " actual.length=" + length);
        }
        return length2;
    }

    public void arrayEquals(String str, Object obj, Object obj2) throws ArrayComparisonFailure {
        if (obj != obj2) {
            if (Arrays.deepEquals(new Object[]{obj}, new Object[]{obj2})) {
                return;
            }
            String str2 = str == null ? "" : str + ": ";
            int iA = a(obj, obj2, str2);
            for (int i10 = 0; i10 < iA; i10++) {
                Object obj3 = Array.get(obj, i10);
                Object obj4 = Array.get(obj2, i10);
                if (b(obj3) && b(obj4)) {
                    try {
                        arrayEquals(str, obj3, obj4);
                    } catch (ArrayComparisonFailure e10) {
                        e10.addDimension(i10);
                        throw e10;
                    }
                } else {
                    try {
                        assertElementsEqual(obj3, obj4);
                    } catch (AssertionError e11) {
                        throw new ArrayComparisonFailure(str2, e11, i10);
                    }
                }
            }
        }
    }

    public abstract void assertElementsEqual(Object obj, Object obj2);

    public final boolean b(Object obj) {
        return obj != null && obj.getClass().isArray();
    }
}
