package androidx.collection;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f4205a = new Object();

    public static final void a(m0 m0Var) {
        int i10 = m0Var.size;
        int[] iArr = m0Var.keys;
        Object[] objArr = m0Var.values;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f4205a) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        m0Var.garbage = false;
        m0Var.size = i11;
    }

    public static final <E> void commonAppend(@NotNull m0 m0Var, int i10, E e10) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        int i11 = m0Var.size;
        if (i11 != 0 && i10 <= m0Var.keys[i11 - 1]) {
            m0Var.put(i10, e10);
            return;
        }
        if (m0Var.garbage && i11 >= m0Var.keys.length) {
            a(m0Var);
        }
        int i12 = m0Var.size;
        if (i12 >= m0Var.keys.length) {
            int iIdealIntArraySize = l3.a.idealIntArraySize(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(m0Var.keys, iIdealIntArraySize);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            m0Var.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(m0Var.values, iIdealIntArraySize);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            m0Var.values = objArrCopyOf;
        }
        m0Var.keys[i12] = i10;
        m0Var.values[i12] = e10;
        m0Var.size = i12 + 1;
    }

    public static final <E> void commonClear(@NotNull m0 m0Var) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        int i10 = m0Var.size;
        Object[] objArr = m0Var.values;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        m0Var.size = 0;
        m0Var.garbage = false;
    }

    public static final <E> boolean commonContainsKey(@NotNull m0 m0Var, int i10) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        return m0Var.indexOfKey(i10) >= 0;
    }

    public static final <E> boolean commonContainsValue(@NotNull m0 m0Var, E e10) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        if (m0Var.garbage) {
            a(m0Var);
        }
        int i10 = m0Var.size;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                i11 = -1;
                break;
            }
            if (m0Var.values[i11] == e10) {
                break;
            }
            i11++;
        }
        return i11 >= 0;
    }

    public static final <E> E commonGet(@NotNull m0 m0Var, int i10) {
        E e10;
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        int iBinarySearch = l3.a.binarySearch(m0Var.keys, m0Var.size, i10);
        if (iBinarySearch < 0 || (e10 = (E) m0Var.values[iBinarySearch]) == f4205a) {
            return null;
        }
        return e10;
    }

    public static final <E> int commonIndexOfKey(@NotNull m0 m0Var, int i10) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        if (m0Var.garbage) {
            a(m0Var);
        }
        return l3.a.binarySearch(m0Var.keys, m0Var.size, i10);
    }

    public static final <E> int commonIndexOfValue(@NotNull m0 m0Var, E e10) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        if (m0Var.garbage) {
            a(m0Var);
        }
        int i10 = m0Var.size;
        for (int i11 = 0; i11 < i10; i11++) {
            if (m0Var.values[i11] == e10) {
                return i11;
            }
        }
        return -1;
    }

    public static final <E> boolean commonIsEmpty(@NotNull m0 m0Var) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        return m0Var.size() == 0;
    }

    public static final <E> int commonKeyAt(@NotNull m0 m0Var, int i10) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        if (m0Var.garbage) {
            a(m0Var);
        }
        return m0Var.keys[i10];
    }

    public static final <E> void commonPut(@NotNull m0 m0Var, int i10, E e10) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        int iBinarySearch = l3.a.binarySearch(m0Var.keys, m0Var.size, i10);
        if (iBinarySearch >= 0) {
            m0Var.values[iBinarySearch] = e10;
            return;
        }
        int i11 = ~iBinarySearch;
        if (i11 < m0Var.size && m0Var.values[i11] == f4205a) {
            m0Var.keys[i11] = i10;
            m0Var.values[i11] = e10;
            return;
        }
        if (m0Var.garbage && m0Var.size >= m0Var.keys.length) {
            a(m0Var);
            i11 = ~l3.a.binarySearch(m0Var.keys, m0Var.size, i10);
        }
        int i12 = m0Var.size;
        if (i12 >= m0Var.keys.length) {
            int iIdealIntArraySize = l3.a.idealIntArraySize(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(m0Var.keys, iIdealIntArraySize);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            m0Var.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(m0Var.values, iIdealIntArraySize);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            m0Var.values = objArrCopyOf;
        }
        int i13 = m0Var.size;
        if (i13 - i11 != 0) {
            int[] iArr = m0Var.keys;
            int i14 = i11 + 1;
            kotlin.collections.p.copyInto(iArr, iArr, i14, i11, i13);
            Object[] objArr = m0Var.values;
            kotlin.collections.p.copyInto(objArr, objArr, i14, i11, m0Var.size);
        }
        m0Var.keys[i11] = i10;
        m0Var.values[i11] = e10;
        m0Var.size++;
    }

    public static final <E> void commonPutAll(@NotNull m0 m0Var, @NotNull m0 other) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        int size = other.size();
        for (int i10 = 0; i10 < size; i10++) {
            int iKeyAt = other.keyAt(i10);
            Object objValueAt = other.valueAt(i10);
            int iBinarySearch = l3.a.binarySearch(m0Var.keys, m0Var.size, iKeyAt);
            if (iBinarySearch >= 0) {
                m0Var.values[iBinarySearch] = objValueAt;
            } else {
                int i11 = ~iBinarySearch;
                if (i11 >= m0Var.size || m0Var.values[i11] != f4205a) {
                    if (m0Var.garbage && m0Var.size >= m0Var.keys.length) {
                        a(m0Var);
                        i11 = ~l3.a.binarySearch(m0Var.keys, m0Var.size, iKeyAt);
                    }
                    int i12 = m0Var.size;
                    if (i12 >= m0Var.keys.length) {
                        int iIdealIntArraySize = l3.a.idealIntArraySize(i12 + 1);
                        int[] iArrCopyOf = Arrays.copyOf(m0Var.keys, iIdealIntArraySize);
                        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
                        m0Var.keys = iArrCopyOf;
                        Object[] objArrCopyOf = Arrays.copyOf(m0Var.values, iIdealIntArraySize);
                        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                        m0Var.values = objArrCopyOf;
                    }
                    int i13 = m0Var.size;
                    if (i13 - i11 != 0) {
                        int[] iArr = m0Var.keys;
                        int i14 = i11 + 1;
                        kotlin.collections.p.copyInto(iArr, iArr, i14, i11, i13);
                        Object[] objArr = m0Var.values;
                        kotlin.collections.p.copyInto(objArr, objArr, i14, i11, m0Var.size);
                    }
                    m0Var.keys[i11] = iKeyAt;
                    m0Var.values[i11] = objValueAt;
                    m0Var.size++;
                } else {
                    m0Var.keys[i11] = iKeyAt;
                    m0Var.values[i11] = objValueAt;
                }
            }
        }
    }

    public static final <E> E commonPutIfAbsent(@NotNull m0 m0Var, int i10, E e10) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        E e11 = (E) commonGet(m0Var, i10);
        if (e11 == null) {
            int iBinarySearch = l3.a.binarySearch(m0Var.keys, m0Var.size, i10);
            if (iBinarySearch >= 0) {
                m0Var.values[iBinarySearch] = e10;
                return e11;
            }
            int i11 = ~iBinarySearch;
            if (i11 < m0Var.size && m0Var.values[i11] == f4205a) {
                m0Var.keys[i11] = i10;
                m0Var.values[i11] = e10;
                return e11;
            }
            if (m0Var.garbage && m0Var.size >= m0Var.keys.length) {
                a(m0Var);
                i11 = ~l3.a.binarySearch(m0Var.keys, m0Var.size, i10);
            }
            int i12 = m0Var.size;
            if (i12 >= m0Var.keys.length) {
                int iIdealIntArraySize = l3.a.idealIntArraySize(i12 + 1);
                int[] iArrCopyOf = Arrays.copyOf(m0Var.keys, iIdealIntArraySize);
                Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
                m0Var.keys = iArrCopyOf;
                Object[] objArrCopyOf = Arrays.copyOf(m0Var.values, iIdealIntArraySize);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                m0Var.values = objArrCopyOf;
            }
            int i13 = m0Var.size;
            if (i13 - i11 != 0) {
                int[] iArr = m0Var.keys;
                int i14 = i11 + 1;
                kotlin.collections.p.copyInto(iArr, iArr, i14, i11, i13);
                Object[] objArr = m0Var.values;
                kotlin.collections.p.copyInto(objArr, objArr, i14, i11, m0Var.size);
            }
            m0Var.keys[i11] = i10;
            m0Var.values[i11] = e10;
            m0Var.size++;
        }
        return e11;
    }

    public static final <E> void commonRemove(@NotNull m0 m0Var, int i10) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        int iBinarySearch = l3.a.binarySearch(m0Var.keys, m0Var.size, i10);
        if (iBinarySearch >= 0) {
            Object[] objArr = m0Var.values;
            Object obj = objArr[iBinarySearch];
            Object obj2 = f4205a;
            if (obj != obj2) {
                objArr[iBinarySearch] = obj2;
                m0Var.garbage = true;
            }
        }
    }

    public static final <E> void commonRemoveAt(@NotNull m0 m0Var, int i10) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        if (m0Var.values[i10] != f4205a) {
            m0Var.values[i10] = f4205a;
            m0Var.garbage = true;
        }
    }

    public static final <E> void commonRemoveAtRange(@NotNull m0 m0Var, int i10, int i11) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        int iMin = Math.min(i11, i10 + i11);
        while (i10 < iMin) {
            m0Var.removeAt(i10);
            i10++;
        }
    }

    public static final <E> E commonReplace(@NotNull m0 m0Var, int i10, E e10) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        int iIndexOfKey = m0Var.indexOfKey(i10);
        if (iIndexOfKey < 0) {
            return null;
        }
        Object[] objArr = m0Var.values;
        E e11 = (E) objArr[iIndexOfKey];
        objArr[iIndexOfKey] = e10;
        return e11;
    }

    public static final <E> void commonSetValueAt(@NotNull m0 m0Var, int i10, E e10) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        if (m0Var.garbage) {
            a(m0Var);
        }
        m0Var.values[i10] = e10;
    }

    public static final <E> int commonSize(@NotNull m0 m0Var) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        if (m0Var.garbage) {
            a(m0Var);
        }
        return m0Var.size;
    }

    @NotNull
    public static final <E> String commonToString(@NotNull m0 m0Var) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        if (m0Var.size() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(m0Var.size * 28);
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_OBJ);
        int i10 = m0Var.size;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(m0Var.keyAt(i11));
            sb2.append('=');
            Object objValueAt = m0Var.valueAt(i11);
            if (objValueAt != m0Var) {
                sb2.append(objValueAt);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append(kotlinx.serialization.json.internal.b.END_OBJ);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
        return string;
    }

    public static final <E> E commonValueAt(@NotNull m0 m0Var, int i10) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        if (m0Var.garbage) {
            a(m0Var);
        }
        return (E) m0Var.values[i10];
    }

    public static final <E> E commonGet(@NotNull m0 m0Var, int i10, E e10) {
        E e11;
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        int iBinarySearch = l3.a.binarySearch(m0Var.keys, m0Var.size, i10);
        return (iBinarySearch < 0 || (e11 = (E) m0Var.values[iBinarySearch]) == f4205a) ? e10 : e11;
    }

    public static final <E> boolean commonReplace(@NotNull m0 m0Var, int i10, E e10, E e11) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        int iIndexOfKey = m0Var.indexOfKey(i10);
        if (iIndexOfKey < 0 || !Intrinsics.areEqual(m0Var.values[iIndexOfKey], e10)) {
            return false;
        }
        m0Var.values[iIndexOfKey] = e11;
        return true;
    }

    public static final <E> boolean commonRemove(@NotNull m0 m0Var, int i10, Object obj) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        int iIndexOfKey = m0Var.indexOfKey(i10);
        if (iIndexOfKey < 0 || !Intrinsics.areEqual(obj, m0Var.valueAt(iIndexOfKey))) {
            return false;
        }
        m0Var.removeAt(iIndexOfKey);
        return true;
    }
}
