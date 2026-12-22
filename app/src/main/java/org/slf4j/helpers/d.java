package org.slf4j.helpers;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    public static void a(StringBuilder sb2, boolean[] zArr) {
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_LIST);
        int length = zArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb2.append(zArr[i10]);
            if (i10 != length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
    }

    public static final c arrayFormat(String str, Object[] objArr) {
        Throwable throwableCandidate = getThrowableCandidate(objArr);
        if (throwableCandidate != null) {
            objArr = trimmedCopy(objArr);
        }
        return arrayFormat(str, objArr, throwableCandidate);
    }

    public static void b(StringBuilder sb2, byte[] bArr) {
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_LIST);
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb2.append((int) bArr[i10]);
            if (i10 != length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
    }

    public static final String basicArrayFormat(String str, Object[] objArr) {
        return arrayFormat(str, objArr, null).getMessage();
    }

    public static void c(StringBuilder sb2, char[] cArr) {
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_LIST);
        int length = cArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb2.append(cArr[i10]);
            if (i10 != length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
    }

    public static void d(StringBuilder sb2, Object obj, Map map) {
        if (obj == null) {
            sb2.append(kotlinx.serialization.json.internal.b.NULL);
            return;
        }
        if (!obj.getClass().isArray()) {
            l(sb2, obj);
            return;
        }
        if (obj instanceof boolean[]) {
            a(sb2, (boolean[]) obj);
            return;
        }
        if (obj instanceof byte[]) {
            b(sb2, (byte[]) obj);
            return;
        }
        if (obj instanceof char[]) {
            c(sb2, (char[]) obj);
            return;
        }
        if (obj instanceof short[]) {
            m(sb2, (short[]) obj);
            return;
        }
        if (obj instanceof int[]) {
            g(sb2, (int[]) obj);
            return;
        }
        if (obj instanceof long[]) {
            j(sb2, (long[]) obj);
            return;
        }
        if (obj instanceof float[]) {
            f(sb2, (float[]) obj);
        } else if (obj instanceof double[]) {
            e(sb2, (double[]) obj);
        } else {
            k(sb2, (Object[]) obj, map);
        }
    }

    public static void e(StringBuilder sb2, double[] dArr) {
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_LIST);
        int length = dArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb2.append(dArr[i10]);
            if (i10 != length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
    }

    public static void f(StringBuilder sb2, float[] fArr) {
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_LIST);
        int length = fArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb2.append(fArr[i10]);
            if (i10 != length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
    }

    public static final c format(String str, Object obj) {
        return arrayFormat(str, new Object[]{obj});
    }

    public static void g(StringBuilder sb2, int[] iArr) {
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_LIST);
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb2.append(iArr[i10]);
            if (i10 != length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
    }

    public static Throwable getThrowableCandidate(Object[] objArr) {
        return h.getThrowableCandidate(objArr);
    }

    public static final boolean h(String str, int i10) {
        return i10 >= 2 && str.charAt(i10 - 2) == '\\';
    }

    public static final boolean i(String str, int i10) {
        return i10 != 0 && str.charAt(i10 - 1) == '\\';
    }

    public static void j(StringBuilder sb2, long[] jArr) {
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_LIST);
        int length = jArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb2.append(jArr[i10]);
            if (i10 != length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
    }

    public static void k(StringBuilder sb2, Object[] objArr, Map map) {
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_LIST);
        if (map.containsKey(objArr)) {
            sb2.append("...");
        } else {
            map.put(objArr, null);
            int length = objArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                d(sb2, objArr[i10], map);
                if (i10 != length - 1) {
                    sb2.append(", ");
                }
            }
            map.remove(objArr);
        }
        sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
    }

    public static void l(StringBuilder sb2, Object obj) {
        try {
            sb2.append(obj.toString());
        } catch (Throwable th2) {
            m.report("SLF4J: Failed toString() invocation on an object of type [" + obj.getClass().getName() + "]", th2);
            sb2.append("[FAILED toString()]");
        }
    }

    public static void m(StringBuilder sb2, short[] sArr) {
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_LIST);
        int length = sArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb2.append((int) sArr[i10]);
            if (i10 != length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
    }

    public static Object[] trimmedCopy(Object[] objArr) {
        return h.trimmedCopy(objArr);
    }

    public static final c format(String str, Object obj, Object obj2) {
        return arrayFormat(str, new Object[]{obj, obj2});
    }

    public static String basicArrayFormat(h hVar) {
        return basicArrayFormat(hVar.getMessage(), hVar.getArguments());
    }

    public static final c arrayFormat(String str, Object[] objArr, Throwable th2) {
        int i10;
        if (str == null) {
            return new c(null, objArr, th2);
        }
        if (objArr == null) {
            return new c(str);
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 50);
        int i11 = 0;
        int i12 = 0;
        while (i11 < objArr.length) {
            int iIndexOf = str.indexOf("{}", i12);
            if (iIndexOf == -1) {
                if (i12 == 0) {
                    return new c(str, objArr, th2);
                }
                sb2.append((CharSequence) str, i12, str.length());
                return new c(sb2.toString(), objArr, th2);
            }
            if (i(str, iIndexOf)) {
                if (!h(str, iIndexOf)) {
                    i11--;
                    sb2.append((CharSequence) str, i12, iIndexOf - 1);
                    sb2.append(kotlinx.serialization.json.internal.b.BEGIN_OBJ);
                    i10 = iIndexOf + 1;
                    i12 = i10;
                    i11++;
                } else {
                    sb2.append((CharSequence) str, i12, iIndexOf - 1);
                    d(sb2, objArr[i11], new HashMap());
                }
            } else {
                sb2.append((CharSequence) str, i12, iIndexOf);
                d(sb2, objArr[i11], new HashMap());
            }
            i10 = iIndexOf + 2;
            i12 = i10;
            i11++;
        }
        sb2.append((CharSequence) str, i12, str.length());
        return new c(sb2.toString(), objArr, th2);
    }
}
