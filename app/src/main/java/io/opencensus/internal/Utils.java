package io.opencensus.internal;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.b;

/* JADX INFO: loaded from: classes6.dex */
public final class Utils {
    private Utils() {
    }

    public static void checkArgument(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void checkIndex(int i10, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Negative size: " + i11);
        }
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException("Index out of bounds: size=" + i11 + ", index=" + i10);
        }
    }

    public static <T> void checkListElementNotNull(List<T> list, Object obj) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new NullPointerException(String.valueOf(obj));
            }
        }
    }

    public static <K, V> void checkMapElementNotNull(Map<K, V> map, Object obj) {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (entry.getKey() == null || entry.getValue() == null) {
                throw new NullPointerException(String.valueOf(obj));
            }
        }
    }

    public static <T> T checkNotNull(T t10, Object obj) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static void checkState(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static boolean equalsObjects(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    private static String format(String str, Object... objArr) {
        int iIndexOf;
        if (objArr == null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + (objArr.length * 16));
        int i10 = 0;
        int i11 = 0;
        while (i10 < objArr.length && (iIndexOf = str.indexOf("%s", i11)) != -1) {
            sb2.append((CharSequence) str, i11, iIndexOf);
            sb2.append(objArr[i10]);
            i11 = iIndexOf + 2;
            i10++;
        }
        sb2.append((CharSequence) str, i11, str.length());
        if (i10 < objArr.length) {
            sb2.append(" [");
            sb2.append(objArr[i10]);
            for (int i12 = i10 + 1; i12 < objArr.length; i12++) {
                sb2.append(", ");
                sb2.append(objArr[i12]);
            }
            sb2.append(b.END_LIST);
        }
        return sb2.toString();
    }

    public static void checkArgument(boolean z10, String str, Object... objArr) {
        if (!z10) {
            throw new IllegalArgumentException(format(str, objArr));
        }
    }
}
