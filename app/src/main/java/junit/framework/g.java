package junit.framework;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g extends a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f29809a;

    public g() {
        this.f29809a = null;
    }

    public static void assertEquals(String str, Object obj, Object obj2) {
        a.assertEquals(str, obj, obj2);
    }

    public static void assertFalse(String str, boolean z10) {
        a.assertFalse(str, z10);
    }

    public static void assertNotNull(Object obj) {
        a.assertNotNull(obj);
    }

    public static void assertNotSame(String str, Object obj, Object obj2) {
        a.assertNotSame(str, obj, obj2);
    }

    public static void assertNull(Object obj) {
        a.assertNull(obj);
    }

    public static void assertSame(String str, Object obj, Object obj2) {
        a.assertSame(str, obj, obj2);
    }

    public static void assertTrue(String str, boolean z10) {
        a.assertTrue(str, z10);
    }

    public static void fail(String str) {
        a.fail(str);
    }

    public static void failNotEquals(String str, Object obj, Object obj2) {
        a.failNotEquals(str, obj, obj2);
    }

    public static void failNotSame(String str, Object obj, Object obj2) {
        a.failNotSame(str, obj, obj2);
    }

    public static void failSame(String str) {
        a.failSame(str);
    }

    public static String format(String str, Object obj, Object obj2) {
        return a.format(str, obj, obj2);
    }

    @Override // junit.framework.f
    public int countTestCases() {
        return 1;
    }

    public j createResult() {
        return new j();
    }

    public String getName() {
        return this.f29809a;
    }

    public j run() {
        j jVarCreateResult = createResult();
        run(jVarCreateResult);
        return jVarCreateResult;
    }

    public void runBare() throws Throwable {
        setUp();
        try {
            runTest();
            try {
                tearDown();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            try {
                tearDown();
            } catch (Throwable unused) {
            }
        }
        if (th != null) {
            throw th;
        }
    }

    public void runTest() throws Throwable {
        Method method;
        assertNotNull("TestCase.fName cannot be null", this.f29809a);
        try {
            method = getClass().getMethod(this.f29809a, null);
        } catch (NoSuchMethodException unused) {
            fail("Method \"" + this.f29809a + "\" not found");
            method = null;
        }
        if (!Modifier.isPublic(method.getModifiers())) {
            fail("Method \"" + this.f29809a + "\" should be public");
        }
        try {
            method.invoke(this, null);
        } catch (IllegalAccessException e10) {
            e10.fillInStackTrace();
            throw e10;
        } catch (InvocationTargetException e11) {
            e11.fillInStackTrace();
            throw e11.getTargetException();
        }
    }

    public void setName(String str) {
        this.f29809a = str;
    }

    public void setUp() throws Exception {
    }

    public void tearDown() throws Exception {
    }

    public String toString() {
        return getName() + "(" + getClass().getName() + ")";
    }

    public static void assertEquals(Object obj, Object obj2) {
        a.assertEquals(obj, obj2);
    }

    public static void assertFalse(boolean z10) {
        a.assertFalse(z10);
    }

    public static void assertNotNull(String str, Object obj) {
        a.assertNotNull(str, obj);
    }

    public static void assertNotSame(Object obj, Object obj2) {
        a.assertNotSame(obj, obj2);
    }

    public static void assertNull(String str, Object obj) {
        a.assertNull(str, obj);
    }

    public static void assertSame(Object obj, Object obj2) {
        a.assertSame(obj, obj2);
    }

    public static void assertTrue(boolean z10) {
        a.assertTrue(z10);
    }

    public static void fail() {
        a.fail();
    }

    public g(String str) {
        this.f29809a = str;
    }

    public static void assertEquals(String str, String str2, String str3) {
        a.assertEquals(str, str2, str3);
    }

    @Override // junit.framework.f
    public void run(j jVar) {
        jVar.run(this);
    }

    public static void assertEquals(String str, String str2) {
        a.assertEquals(str, str2);
    }

    public static void assertEquals(String str, double d10, double d11, double d12) {
        a.assertEquals(str, d10, d11, d12);
    }

    public static void assertEquals(double d10, double d11, double d12) {
        a.assertEquals(d10, d11, d12);
    }

    public static void assertEquals(String str, float f10, float f11, float f12) {
        a.assertEquals(str, f10, f11, f12);
    }

    public static void assertEquals(float f10, float f11, float f12) {
        a.assertEquals(f10, f11, f12);
    }

    public static void assertEquals(String str, long j10, long j11) {
        a.assertEquals(str, j10, j11);
    }

    public static void assertEquals(long j10, long j11) {
        a.assertEquals(j10, j11);
    }

    public static void assertEquals(String str, boolean z10, boolean z11) {
        a.assertEquals(str, z10, z11);
    }

    public static void assertEquals(boolean z10, boolean z11) {
        a.assertEquals(z10, z11);
    }

    public static void assertEquals(String str, byte b10, byte b11) {
        a.assertEquals(str, b10, b11);
    }

    public static void assertEquals(byte b10, byte b11) {
        a.assertEquals(b10, b11);
    }

    public static void assertEquals(String str, char c10, char c11) {
        a.assertEquals(str, c10, c11);
    }

    public static void assertEquals(char c10, char c11) {
        a.assertEquals(c10, c11);
    }

    public static void assertEquals(String str, short s10, short s11) {
        a.assertEquals(str, s10, s11);
    }

    public static void assertEquals(short s10, short s11) {
        a.assertEquals(s10, s11);
    }

    public static void assertEquals(String str, int i10, int i11) {
        a.assertEquals(str, i10, i11);
    }

    public static void assertEquals(int i10, int i11) {
        a.assertEquals(i10, i11);
    }
}
