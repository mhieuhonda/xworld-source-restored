package m4;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.collections.p;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f33064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f33065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33066c;

    public c() {
        this(0, 1, null);
    }

    public final void clear() {
        if (this.f33066c > 0) {
            this.f33064a = a.EMPTY_INTS;
            this.f33065b = a.EMPTY_OBJECTS;
            this.f33066c = 0;
        }
        if (this.f33066c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(Object obj) {
        return indexOfKey(obj) >= 0;
    }

    public final boolean containsValue(Object obj) {
        return indexOfValue$ui_text_release(obj) >= 0;
    }

    public final void ensureCapacity(int i10) {
        int i11 = this.f33066c;
        int[] iArr = this.f33064a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f33064a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f33065b, i10 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f33065b = objArrCopyOf;
        }
        if (this.f33066c != i11) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof c) {
                c cVar = (c) obj;
                int i10 = this.f33066c;
                if (i10 != cVar.f33066c) {
                    return false;
                }
                for (int i11 = 0; i11 < i10; i11++) {
                    Object objKeyAt = keyAt(i11);
                    Object objValueAt = valueAt(i11);
                    Object obj2 = cVar.get(objKeyAt);
                    if (objValueAt == null) {
                        if (obj2 != null || !cVar.containsKey(objKeyAt)) {
                            return false;
                        }
                    } else if (!Intrinsics.areEqual(objValueAt, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f33066c != ((Map) obj).size()) {
                return false;
            }
            int i12 = this.f33066c;
            for (int i13 = 0; i13 < i12; i13++) {
                Object objKeyAt2 = keyAt(i13);
                Object objValueAt2 = valueAt(i13);
                Object obj3 = ((Map) obj).get(objKeyAt2);
                if (objValueAt2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objKeyAt2)) {
                        return false;
                    }
                } else if (!Intrinsics.areEqual(objValueAt2, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object get(Object obj) {
        int iIndexOfKey = indexOfKey(obj);
        if (iIndexOfKey >= 0) {
            return this.f33065b[(iIndexOfKey << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iIndexOfKey = indexOfKey(obj);
        return iIndexOfKey >= 0 ? this.f33065b[(iIndexOfKey << 1) + 1] : obj2;
    }

    public final int get_size() {
        return this.f33066c;
    }

    public int hashCode() {
        int[] iArr = this.f33064a;
        Object[] objArr = this.f33065b;
        int i10 = this.f33066c;
        int i11 = 1;
        int i12 = 0;
        int iHashCode = 0;
        while (i12 < i10) {
            Object obj = objArr[i11];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i12];
            i12++;
            i11 += 2;
        }
        return iHashCode;
    }

    public final int indexOf(@NotNull Object obj, int i10) {
        int i11 = this.f33066c;
        if (i11 == 0) {
            return -1;
        }
        int iBinarySearchInternal = a.binarySearchInternal(this.f33064a, i11, i10);
        if (iBinarySearchInternal < 0 || Intrinsics.areEqual(obj, this.f33065b[iBinarySearchInternal << 1])) {
            return iBinarySearchInternal;
        }
        int i12 = iBinarySearchInternal + 1;
        while (i12 < i11 && this.f33064a[i12] == i10) {
            if (Intrinsics.areEqual(obj, this.f33065b[i12 << 1])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iBinarySearchInternal - 1; i13 >= 0 && this.f33064a[i13] == i10; i13--) {
            if (Intrinsics.areEqual(obj, this.f33065b[i13 << 1])) {
                return i13;
            }
        }
        return ~i12;
    }

    public final int indexOfKey(Object obj) {
        return obj == null ? indexOfNull() : indexOf(obj, obj.hashCode());
    }

    public final int indexOfNull() {
        int i10 = this.f33066c;
        if (i10 == 0) {
            return -1;
        }
        int iBinarySearchInternal = a.binarySearchInternal(this.f33064a, i10, 0);
        if (iBinarySearchInternal < 0 || this.f33065b[iBinarySearchInternal << 1] == null) {
            return iBinarySearchInternal;
        }
        int i11 = iBinarySearchInternal + 1;
        while (i11 < i10 && this.f33064a[i11] == 0) {
            if (this.f33065b[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iBinarySearchInternal - 1; i12 >= 0 && this.f33064a[i12] == 0; i12--) {
            if (this.f33065b[i12 << 1] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    public final int indexOfValue$ui_text_release(Object obj) {
        int i10 = this.f33066c << 1;
        Object[] objArr = this.f33065b;
        if (obj == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (Intrinsics.areEqual(obj, objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        return this.f33066c <= 0;
    }

    public final Object keyAt(int i10) {
        return this.f33065b[i10 << 1];
    }

    public final Object put(Object obj, Object obj2) {
        int iHashCode;
        int iIndexOf;
        int i10 = this.f33066c;
        if (obj == null) {
            iIndexOf = indexOfNull();
            iHashCode = 0;
        } else {
            iHashCode = obj.hashCode();
            iIndexOf = indexOf(obj, iHashCode);
        }
        if (iIndexOf >= 0) {
            int i11 = (iIndexOf << 1) + 1;
            Object[] objArr = this.f33065b;
            Object obj3 = objArr[i11];
            objArr[i11] = obj2;
            return obj3;
        }
        int i12 = ~iIndexOf;
        int[] iArr = this.f33064a;
        if (i10 >= iArr.length) {
            int i13 = 8;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i13 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f33064a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f33065b, i13 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f33065b = objArrCopyOf;
            if (i10 != this.f33066c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i12 < i10) {
            int[] iArr2 = this.f33064a;
            int i14 = i12 + 1;
            p.copyInto(iArr2, iArr2, i14, i12, i10);
            Object[] objArr2 = this.f33065b;
            p.copyInto(objArr2, objArr2, i14 << 1, i12 << 1, this.f33066c << 1);
        }
        int i15 = this.f33066c;
        if (i10 == i15) {
            int[] iArr3 = this.f33064a;
            if (i12 < iArr3.length) {
                iArr3[i12] = iHashCode;
                Object[] objArr3 = this.f33065b;
                int i16 = i12 << 1;
                objArr3[i16] = obj;
                objArr3[i16 + 1] = obj2;
                this.f33066c = i15 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final void putAll(@NotNull c cVar) {
        int i10 = cVar.f33066c;
        ensureCapacity(this.f33066c + i10);
        if (this.f33066c != 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                put(cVar.keyAt(i11), cVar.valueAt(i11));
            }
        } else if (i10 > 0) {
            p.copyInto(cVar.f33064a, this.f33064a, 0, 0, i10);
            p.copyInto(cVar.f33065b, this.f33065b, 0, 0, i10 << 1);
            this.f33066c = i10;
        }
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public final Object remove(Object obj) {
        int iIndexOfKey = indexOfKey(obj);
        if (iIndexOfKey >= 0) {
            return removeAt(iIndexOfKey);
        }
        return null;
    }

    public final Object removeAt(int i10) {
        Object[] objArr = this.f33065b;
        int i11 = i10 << 1;
        Object obj = objArr[i11 + 1];
        int i12 = this.f33066c;
        if (i12 <= 1) {
            clear();
            return obj;
        }
        int i13 = i12 - 1;
        int[] iArr = this.f33064a;
        if (iArr.length <= 8 || i12 >= iArr.length / 3) {
            if (i10 < i13) {
                int i14 = i10 + 1;
                p.copyInto(iArr, iArr, i10, i14, i12);
                Object[] objArr2 = this.f33065b;
                p.copyInto(objArr2, objArr2, i11, i14 << 1, i12 << 1);
            }
            Object[] objArr3 = this.f33065b;
            int i15 = i13 << 1;
            objArr3[i15] = null;
            objArr3[i15 + 1] = null;
        } else {
            int i16 = i12 > 8 ? i12 + (i12 >> 1) : 8;
            int[] iArr2 = new int[i16];
            this.f33064a = iArr2;
            this.f33065b = new Object[i16 << 1];
            if (i10 > 0) {
                p.copyInto(iArr, iArr2, 0, 0, i10);
                p.copyInto(objArr, this.f33065b, 0, 0, i11);
            }
            if (i10 < i13) {
                int i17 = i10 + 1;
                p.copyInto(iArr, this.f33064a, i10, i17, i12);
                p.copyInto(objArr, this.f33065b, i11, i17 << 1, i12 << 1);
            }
        }
        if (i12 != this.f33066c) {
            throw new ConcurrentModificationException();
        }
        this.f33066c = i13;
        return obj;
    }

    public final Object replace(Object obj, Object obj2) {
        int iIndexOfKey = indexOfKey(obj);
        if (iIndexOfKey >= 0) {
            return setValueAt(iIndexOfKey, obj2);
        }
        return null;
    }

    public final Object setValueAt(int i10, Object obj) {
        int i11 = (i10 << 1) + 1;
        Object[] objArr = this.f33065b;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        return obj2;
    }

    public final void set_size(int i10) {
        this.f33066c = i10;
    }

    public final int size() {
        return this.f33066c;
    }

    @NotNull
    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f33066c * 28);
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_OBJ);
        int i10 = this.f33066c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Object objKeyAt = keyAt(i11);
            if (objKeyAt != this) {
                sb2.append(objKeyAt);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object objValueAt = valueAt(i11);
            if (objValueAt != this) {
                sb2.append(objValueAt);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append(kotlinx.serialization.json.internal.b.END_OBJ);
        return sb2.toString();
    }

    public final Object valueAt(int i10) {
        return this.f33065b[(i10 << 1) + 1];
    }

    public c(int i10) {
        if (i10 == 0) {
            this.f33064a = a.EMPTY_INTS;
            this.f33065b = a.EMPTY_OBJECTS;
        } else {
            this.f33064a = new int[i10];
            this.f33065b = new Object[i10 << 1];
        }
        this.f33066c = 0;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iIndexOfKey = indexOfKey(obj);
        if (iIndexOfKey < 0 || !Intrinsics.areEqual(obj2, valueAt(iIndexOfKey))) {
            return false;
        }
        removeAt(iIndexOfKey);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iIndexOfKey = indexOfKey(obj);
        if (iIndexOfKey < 0 || valueAt(iIndexOfKey) != obj2) {
            return false;
        }
        setValueAt(iIndexOfKey, obj3);
        return true;
    }

    public /* synthetic */ c(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }

    public c(c cVar) {
        this(0, 1, null);
        if (cVar != null) {
            putAll(cVar);
        }
    }

    public static /* synthetic */ void size$annotations() {
    }
}
