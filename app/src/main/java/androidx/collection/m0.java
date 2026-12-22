package androidx.collection;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class m0 implements Cloneable {
    public /* synthetic */ boolean garbage;
    public /* synthetic */ int[] keys;
    public /* synthetic */ int size;
    public /* synthetic */ Object[] values;

    public m0() {
        this(0, 1, null);
    }

    public void append(int i10, Object obj) {
        int i11 = this.size;
        if (i11 != 0 && i10 <= this.keys[i11 - 1]) {
            put(i10, obj);
            return;
        }
        if (this.garbage && i11 >= this.keys.length) {
            n0.a(this);
        }
        int i12 = this.size;
        if (i12 >= this.keys.length) {
            int iIdealIntArraySize = l3.a.idealIntArraySize(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iIdealIntArraySize);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iIdealIntArraySize);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        this.keys[i12] = i10;
        this.values[i12] = obj;
        this.size = i12 + 1;
    }

    public void clear() {
        int i10 = this.size;
        Object[] objArr = this.values;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.size = 0;
        this.garbage = false;
    }

    public boolean containsKey(int i10) {
        return indexOfKey(i10) >= 0;
    }

    public boolean containsValue(Object obj) {
        if (this.garbage) {
            n0.a(this);
        }
        int i10 = this.size;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                i11 = -1;
                break;
            }
            if (this.values[i11] == obj) {
                break;
            }
            i11++;
        }
        return i11 >= 0;
    }

    public void delete(int i10) {
        remove(i10);
    }

    public Object get(int i10) {
        return n0.commonGet(this, i10);
    }

    public final boolean getIsEmpty() {
        return isEmpty();
    }

    public int indexOfKey(int i10) {
        if (this.garbage) {
            n0.a(this);
        }
        return l3.a.binarySearch(this.keys, this.size, i10);
    }

    public int indexOfValue(Object obj) {
        if (this.garbage) {
            n0.a(this);
        }
        int i10 = this.size;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.values[i11] == obj) {
                return i11;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public int keyAt(int i10) {
        if (this.garbage) {
            n0.a(this);
        }
        return this.keys[i10];
    }

    public void put(int i10, Object obj) {
        int iBinarySearch = l3.a.binarySearch(this.keys, this.size, i10);
        if (iBinarySearch >= 0) {
            this.values[iBinarySearch] = obj;
            return;
        }
        int i11 = ~iBinarySearch;
        if (i11 < this.size && this.values[i11] == n0.f4205a) {
            this.keys[i11] = i10;
            this.values[i11] = obj;
            return;
        }
        if (this.garbage && this.size >= this.keys.length) {
            n0.a(this);
            i11 = ~l3.a.binarySearch(this.keys, this.size, i10);
        }
        int i12 = this.size;
        if (i12 >= this.keys.length) {
            int iIdealIntArraySize = l3.a.idealIntArraySize(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.keys, iIdealIntArraySize);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.keys = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.values, iIdealIntArraySize);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.values = objArrCopyOf;
        }
        int i13 = this.size;
        if (i13 - i11 != 0) {
            int[] iArr = this.keys;
            int i14 = i11 + 1;
            kotlin.collections.p.copyInto(iArr, iArr, i14, i11, i13);
            Object[] objArr = this.values;
            kotlin.collections.p.copyInto(objArr, objArr, i14, i11, this.size);
        }
        this.keys[i11] = i10;
        this.values[i11] = obj;
        this.size++;
    }

    public void putAll(@NotNull m0 other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int size = other.size();
        for (int i10 = 0; i10 < size; i10++) {
            int iKeyAt = other.keyAt(i10);
            Object objValueAt = other.valueAt(i10);
            int iBinarySearch = l3.a.binarySearch(this.keys, this.size, iKeyAt);
            if (iBinarySearch >= 0) {
                this.values[iBinarySearch] = objValueAt;
            } else {
                int i11 = ~iBinarySearch;
                if (i11 >= this.size || this.values[i11] != n0.f4205a) {
                    if (this.garbage && this.size >= this.keys.length) {
                        n0.a(this);
                        i11 = ~l3.a.binarySearch(this.keys, this.size, iKeyAt);
                    }
                    int i12 = this.size;
                    if (i12 >= this.keys.length) {
                        int iIdealIntArraySize = l3.a.idealIntArraySize(i12 + 1);
                        int[] iArrCopyOf = Arrays.copyOf(this.keys, iIdealIntArraySize);
                        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
                        this.keys = iArrCopyOf;
                        Object[] objArrCopyOf = Arrays.copyOf(this.values, iIdealIntArraySize);
                        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                        this.values = objArrCopyOf;
                    }
                    int i13 = this.size;
                    if (i13 - i11 != 0) {
                        int[] iArr = this.keys;
                        int i14 = i11 + 1;
                        kotlin.collections.p.copyInto(iArr, iArr, i14, i11, i13);
                        Object[] objArr = this.values;
                        kotlin.collections.p.copyInto(objArr, objArr, i14, i11, this.size);
                    }
                    this.keys[i11] = iKeyAt;
                    this.values[i11] = objValueAt;
                    this.size++;
                } else {
                    this.keys[i11] = iKeyAt;
                    this.values[i11] = objValueAt;
                }
            }
        }
    }

    public Object putIfAbsent(int i10, Object obj) {
        Object objCommonGet = n0.commonGet(this, i10);
        if (objCommonGet == null) {
            int iBinarySearch = l3.a.binarySearch(this.keys, this.size, i10);
            if (iBinarySearch >= 0) {
                this.values[iBinarySearch] = obj;
                return objCommonGet;
            }
            int i11 = ~iBinarySearch;
            if (i11 < this.size && this.values[i11] == n0.f4205a) {
                this.keys[i11] = i10;
                this.values[i11] = obj;
                return objCommonGet;
            }
            if (this.garbage && this.size >= this.keys.length) {
                n0.a(this);
                i11 = ~l3.a.binarySearch(this.keys, this.size, i10);
            }
            int i12 = this.size;
            if (i12 >= this.keys.length) {
                int iIdealIntArraySize = l3.a.idealIntArraySize(i12 + 1);
                int[] iArrCopyOf = Arrays.copyOf(this.keys, iIdealIntArraySize);
                Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
                this.keys = iArrCopyOf;
                Object[] objArrCopyOf = Arrays.copyOf(this.values, iIdealIntArraySize);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                this.values = objArrCopyOf;
            }
            int i13 = this.size;
            if (i13 - i11 != 0) {
                int[] iArr = this.keys;
                int i14 = i11 + 1;
                kotlin.collections.p.copyInto(iArr, iArr, i14, i11, i13);
                Object[] objArr = this.values;
                kotlin.collections.p.copyInto(objArr, objArr, i14, i11, this.size);
            }
            this.keys[i11] = i10;
            this.values[i11] = obj;
            this.size++;
        }
        return objCommonGet;
    }

    public void remove(int i10) {
        n0.commonRemove(this, i10);
    }

    public void removeAt(int i10) {
        if (this.values[i10] != n0.f4205a) {
            this.values[i10] = n0.f4205a;
            this.garbage = true;
        }
    }

    public void removeAtRange(int i10, int i11) {
        int iMin = Math.min(i11, i10 + i11);
        while (i10 < iMin) {
            removeAt(i10);
            i10++;
        }
    }

    public Object replace(int i10, Object obj) {
        int iIndexOfKey = indexOfKey(i10);
        if (iIndexOfKey < 0) {
            return null;
        }
        Object[] objArr = this.values;
        Object obj2 = objArr[iIndexOfKey];
        objArr[iIndexOfKey] = obj;
        return obj2;
    }

    public void setValueAt(int i10, Object obj) {
        if (this.garbage) {
            n0.a(this);
        }
        this.values[i10] = obj;
    }

    public int size() {
        if (this.garbage) {
            n0.a(this);
        }
        return this.size;
    }

    @NotNull
    public String toString() {
        if (size() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.size * 28);
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_OBJ);
        int i10 = this.size;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(keyAt(i11));
            sb2.append('=');
            Object objValueAt = valueAt(i11);
            if (objValueAt != this) {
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

    public Object valueAt(int i10) {
        if (this.garbage) {
            n0.a(this);
        }
        return this.values[i10];
    }

    public m0(int i10) {
        if (i10 == 0) {
            this.keys = l3.a.EMPTY_INTS;
            this.values = l3.a.EMPTY_OBJECTS;
        } else {
            int iIdealIntArraySize = l3.a.idealIntArraySize(i10);
            this.keys = new int[iIdealIntArraySize];
            this.values = new Object[iIdealIntArraySize];
        }
    }

    @NotNull
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public m0 m179clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        m0 m0Var = (m0) objClone;
        m0Var.keys = (int[]) this.keys.clone();
        m0Var.values = (Object[]) this.values.clone();
        return m0Var;
    }

    public Object get(int i10, Object obj) {
        return n0.commonGet(this, i10, obj);
    }

    public boolean remove(int i10, Object obj) {
        int iIndexOfKey = indexOfKey(i10);
        if (iIndexOfKey < 0 || !Intrinsics.areEqual(obj, valueAt(iIndexOfKey))) {
            return false;
        }
        removeAt(iIndexOfKey);
        return true;
    }

    public boolean replace(int i10, Object obj, Object obj2) {
        int iIndexOfKey = indexOfKey(i10);
        if (iIndexOfKey < 0 || !Intrinsics.areEqual(this.values[iIndexOfKey], obj)) {
            return false;
        }
        this.values[iIndexOfKey] = obj2;
        return true;
    }

    public /* synthetic */ m0(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
