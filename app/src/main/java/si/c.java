package si;

import org.junit.ComparisonFailure;
import org.junit.internal.ArrayComparisonFailure;

/* JADX INFO: loaded from: classes7.dex */
public class c {
    public static boolean a(double d10, double d11, double d12) {
        return Double.compare(d10, d11) != 0 && Math.abs(d10 - d11) > d12;
    }

    public static void assertArrayEquals(String str, Object[] objArr, Object[] objArr2) throws ArrayComparisonFailure {
        k(str, objArr, objArr2);
    }

    public static void assertEquals(String str, Object obj, Object obj2) {
        if (b(obj, obj2)) {
            return;
        }
        if (!(obj instanceof String) || !(obj2 instanceof String)) {
            d(str, obj, obj2);
        } else {
            if (str == null) {
                str = "";
            }
            throw new ComparisonFailure(str, (String) obj, (String) obj2);
        }
    }

    public static void assertFalse(String str, boolean z10) {
        assertTrue(str, !z10);
    }

    public static void assertNotEquals(String str, Object obj, Object obj2) {
        if (b(obj, obj2)) {
            c(str, obj2);
        }
    }

    public static void assertNotNull(String str, Object obj) {
        assertTrue(str, obj != null);
    }

    public static void assertNotSame(String str, Object obj, Object obj2) {
        if (obj == obj2) {
            g(str);
        }
    }

    public static void assertNull(String str, Object obj) {
        if (obj == null) {
            return;
        }
        e(str, obj);
    }

    public static void assertSame(String str, Object obj, Object obj2) {
        if (obj == obj2) {
            return;
        }
        f(str, obj, obj2);
    }

    public static <T> void assertThat(T t10, qi.c cVar) {
        assertThat("", t10, cVar);
    }

    public static void assertTrue(String str, boolean z10) {
        if (z10) {
            return;
        }
        fail(str);
    }

    public static boolean b(Object obj, Object obj2) {
        return obj == null ? obj2 == null : l(obj, obj2);
    }

    public static void c(String str, Object obj) {
        String str2;
        if (str != null) {
            str2 = str + ". ";
        } else {
            str2 = "Values should be different. ";
        }
        fail(str2 + "Actual: " + obj);
    }

    public static void d(String str, Object obj, Object obj2) {
        fail(i(str, obj, obj2));
    }

    public static void e(String str, Object obj) {
        String str2;
        if (str != null) {
            str2 = str + " ";
        } else {
            str2 = "";
        }
        fail(str2 + "expected null, but was:<" + obj + ">");
    }

    public static void f(String str, Object obj, Object obj2) {
        String str2;
        if (str != null) {
            str2 = str + " ";
        } else {
            str2 = "";
        }
        fail(str2 + "expected same:<" + obj + "> was not:<" + obj2 + ">");
    }

    public static void fail(String str) {
        if (str != null) {
            throw new AssertionError(str);
        }
        throw new AssertionError();
    }

    public static void g(String str) {
        String str2;
        if (str != null) {
            str2 = str + " ";
        } else {
            str2 = "";
        }
        fail(str2 + "expected not same");
    }

    public static boolean h(float f10, float f11, float f12) {
        return Float.compare(f10, f11) != 0 && Math.abs(f10 - f11) > f12;
    }

    public static String i(String str, Object obj, Object obj2) {
        String str2 = "";
        if (str != null && !str.equals("")) {
            str2 = str + " ";
        }
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(obj2);
        if (strValueOf.equals(strValueOf2)) {
            return str2 + "expected: " + j(obj, strValueOf) + " but was: " + j(obj2, strValueOf2);
        }
        return str2 + "expected:<" + strValueOf + "> but was:<" + strValueOf2 + ">";
    }

    public static String j(Object obj, String str) {
        return (obj == null ? kotlinx.serialization.json.internal.b.NULL : obj.getClass().getName()) + "<" + str + ">";
    }

    public static void k(String str, Object obj, Object obj2) {
        new ti.c().arrayEquals(str, obj, obj2);
    }

    public static boolean l(Object obj, Object obj2) {
        return obj.equals(obj2);
    }

    public static void assertArrayEquals(Object[] objArr, Object[] objArr2) {
        assertArrayEquals((String) null, objArr, objArr2);
    }

    public static void assertFalse(boolean z10) {
        assertFalse(null, z10);
    }

    public static void assertNotNull(Object obj) {
        assertNotNull(null, obj);
    }

    public static void assertNotSame(Object obj, Object obj2) {
        assertNotSame(null, obj, obj2);
    }

    public static void assertNull(Object obj) {
        assertNull(null, obj);
    }

    public static void assertSame(Object obj, Object obj2) {
        assertSame(null, obj, obj2);
    }

    public static <T> void assertThat(String str, T t10, qi.c cVar) {
        qi.d.assertThat(str, t10, cVar);
    }

    public static void assertTrue(boolean z10) {
        assertTrue(null, z10);
    }

    public static void assertArrayEquals(String str, boolean[] zArr, boolean[] zArr2) throws ArrayComparisonFailure {
        k(str, zArr, zArr2);
    }

    public static void assertNotEquals(Object obj, Object obj2) {
        assertNotEquals((String) null, obj, obj2);
    }

    public static void fail() {
        fail(null);
    }

    public static void assertArrayEquals(boolean[] zArr, boolean[] zArr2) {
        assertArrayEquals((String) null, zArr, zArr2);
    }

    public static void assertNotEquals(String str, long j10, long j11) {
        if (j10 == j11) {
            c(str, Long.valueOf(j11));
        }
    }

    public static void assertArrayEquals(String str, byte[] bArr, byte[] bArr2) throws ArrayComparisonFailure {
        k(str, bArr, bArr2);
    }

    public static void assertNotEquals(long j10, long j11) {
        assertNotEquals((String) null, j10, j11);
    }

    public static void assertArrayEquals(byte[] bArr, byte[] bArr2) {
        assertArrayEquals((String) null, bArr, bArr2);
    }

    public static void assertEquals(Object obj, Object obj2) {
        assertEquals((String) null, obj, obj2);
    }

    public static void assertNotEquals(String str, double d10, double d11, double d12) {
        if (a(d10, d11, d12)) {
            return;
        }
        c(str, Double.valueOf(d11));
    }

    public static void assertArrayEquals(String str, char[] cArr, char[] cArr2) throws ArrayComparisonFailure {
        k(str, cArr, cArr2);
    }

    public static void assertEquals(String str, double d10, double d11, double d12) {
        if (a(d10, d11, d12)) {
            d(str, Double.valueOf(d10), Double.valueOf(d11));
        }
    }

    public static void assertArrayEquals(char[] cArr, char[] cArr2) {
        assertArrayEquals((String) null, cArr, cArr2);
    }

    public static void assertNotEquals(double d10, double d11, double d12) {
        assertNotEquals((String) null, d10, d11, d12);
    }

    public static void assertArrayEquals(String str, short[] sArr, short[] sArr2) throws ArrayComparisonFailure {
        k(str, sArr, sArr2);
    }

    public static void assertEquals(String str, float f10, float f11, float f12) {
        if (h(f10, f11, f12)) {
            d(str, Float.valueOf(f10), Float.valueOf(f11));
        }
    }

    public static void assertNotEquals(float f10, float f11, float f12) {
        assertNotEquals((String) null, f10, f11, f12);
    }

    public static void assertArrayEquals(short[] sArr, short[] sArr2) {
        assertArrayEquals((String) null, sArr, sArr2);
    }

    public static void assertNotEquals(String str, float f10, float f11, float f12) {
        if (h(f10, f11, f12)) {
            return;
        }
        c(str, Float.valueOf(f11));
    }

    public static void assertArrayEquals(String str, int[] iArr, int[] iArr2) throws ArrayComparisonFailure {
        k(str, iArr, iArr2);
    }

    public static void assertEquals(long j10, long j11) {
        assertEquals((String) null, j10, j11);
    }

    public static void assertArrayEquals(int[] iArr, int[] iArr2) {
        assertArrayEquals((String) null, iArr, iArr2);
    }

    public static void assertEquals(String str, long j10, long j11) {
        if (j10 != j11) {
            d(str, Long.valueOf(j10), Long.valueOf(j11));
        }
    }

    public static void assertArrayEquals(String str, long[] jArr, long[] jArr2) throws ArrayComparisonFailure {
        k(str, jArr, jArr2);
    }

    @Deprecated
    public static void assertEquals(double d10, double d11) {
        assertEquals((String) null, d10, d11);
    }

    public static void assertArrayEquals(long[] jArr, long[] jArr2) {
        assertArrayEquals((String) null, jArr, jArr2);
    }

    @Deprecated
    public static void assertEquals(String str, double d10, double d11) {
        fail("Use assertEquals(expected, actual, delta) to compare floating-point numbers");
    }

    public static void assertArrayEquals(String str, double[] dArr, double[] dArr2, double d10) throws ArrayComparisonFailure {
        new ti.d(d10).arrayEquals(str, dArr, dArr2);
    }

    public static void assertEquals(double d10, double d11, double d12) {
        assertEquals((String) null, d10, d11, d12);
    }

    public static void assertArrayEquals(double[] dArr, double[] dArr2, double d10) {
        assertArrayEquals((String) null, dArr, dArr2, d10);
    }

    public static void assertEquals(float f10, float f11, float f12) {
        assertEquals((String) null, f10, f11, f12);
    }

    public static void assertArrayEquals(String str, float[] fArr, float[] fArr2, float f10) throws ArrayComparisonFailure {
        new ti.d(f10).arrayEquals(str, fArr, fArr2);
    }

    @Deprecated
    public static void assertEquals(String str, Object[] objArr, Object[] objArr2) {
        assertArrayEquals(str, objArr, objArr2);
    }

    public static void assertArrayEquals(float[] fArr, float[] fArr2, float f10) {
        assertArrayEquals((String) null, fArr, fArr2, f10);
    }

    @Deprecated
    public static void assertEquals(Object[] objArr, Object[] objArr2) {
        assertArrayEquals(objArr, objArr2);
    }
}
