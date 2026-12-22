package androidx.collection;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f4210a = new Object();

    public static final class a extends x0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ r f4212b;

        public a(r rVar) {
            this.f4212b = rVar;
        }

        public final int getIndex() {
            return this.f4211a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4211a < this.f4212b.size();
        }

        @Override // kotlin.collections.x0
        public long nextLong() {
            r rVar = this.f4212b;
            int i10 = this.f4211a;
            this.f4211a = i10 + 1;
            return rVar.keyAt(i10);
        }

        public final void setIndex(int i10) {
            this.f4211a = i10;
        }
    }

    public static final class b implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ r f4214b;

        public b(r rVar) {
            this.f4214b = rVar;
        }

        public final int getIndex() {
            return this.f4213a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4213a < this.f4214b.size();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // java.util.Iterator
        public T next() {
            r rVar = this.f4214b;
            int i10 = this.f4213a;
            this.f4213a = i10 + 1;
            return rVar.valueAt(i10);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setIndex(int i10) {
            this.f4213a = i10;
        }
    }

    public static final <E> void commonAppend(@NotNull r rVar, long j10, E e10) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        int i10 = rVar.size;
        if (i10 != 0 && j10 <= rVar.keys[i10 - 1]) {
            rVar.put(j10, e10);
            return;
        }
        if (rVar.garbage) {
            long[] jArr = rVar.keys;
            if (i10 >= jArr.length) {
                Object[] objArr = rVar.values;
                int i11 = 0;
                for (int i12 = 0; i12 < i10; i12++) {
                    Object obj = objArr[i12];
                    if (obj != f4210a) {
                        if (i12 != i11) {
                            jArr[i11] = jArr[i12];
                            objArr[i11] = obj;
                            objArr[i12] = null;
                        }
                        i11++;
                    }
                }
                rVar.garbage = false;
                rVar.size = i11;
            }
        }
        int i13 = rVar.size;
        if (i13 >= rVar.keys.length) {
            int iIdealLongArraySize = l3.a.idealLongArraySize(i13 + 1);
            long[] jArrCopyOf = Arrays.copyOf(rVar.keys, iIdealLongArraySize);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            rVar.keys = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(rVar.values, iIdealLongArraySize);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            rVar.values = objArrCopyOf;
        }
        rVar.keys[i13] = j10;
        rVar.values[i13] = e10;
        rVar.size = i13 + 1;
    }

    public static final <E> void commonClear(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        int i10 = rVar.size;
        Object[] objArr = rVar.values;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        rVar.size = 0;
        rVar.garbage = false;
    }

    public static final <E> boolean commonContainsKey(@NotNull r rVar, long j10) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        return rVar.indexOfKey(j10) >= 0;
    }

    public static final <E> boolean commonContainsValue(@NotNull r rVar, E e10) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        return rVar.indexOfValue(e10) >= 0;
    }

    public static final <E> void commonGc(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        int i10 = rVar.size;
        long[] jArr = rVar.keys;
        Object[] objArr = rVar.values;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f4210a) {
                if (i12 != i11) {
                    jArr[i11] = jArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        rVar.garbage = false;
        rVar.size = i11;
    }

    public static final <E> E commonGet(@NotNull r rVar, long j10) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        int iBinarySearch = l3.a.binarySearch(rVar.keys, rVar.size, j10);
        if (iBinarySearch < 0 || rVar.values[iBinarySearch] == f4210a) {
            return null;
        }
        return (E) rVar.values[iBinarySearch];
    }

    public static final <T extends E, E> T commonGetInternal(@NotNull r rVar, long j10, T t10) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        int iBinarySearch = l3.a.binarySearch(rVar.keys, rVar.size, j10);
        return (iBinarySearch < 0 || rVar.values[iBinarySearch] == f4210a) ? t10 : (T) rVar.values[iBinarySearch];
    }

    public static final <E> int commonIndexOfKey(@NotNull r rVar, long j10) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        if (rVar.garbage) {
            int i10 = rVar.size;
            long[] jArr = rVar.keys;
            Object[] objArr = rVar.values;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != f4210a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            rVar.garbage = false;
            rVar.size = i11;
        }
        return l3.a.binarySearch(rVar.keys, rVar.size, j10);
    }

    public static final <E> int commonIndexOfValue(@NotNull r rVar, E e10) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        if (rVar.garbage) {
            int i10 = rVar.size;
            long[] jArr = rVar.keys;
            Object[] objArr = rVar.values;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != f4210a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            rVar.garbage = false;
            rVar.size = i11;
        }
        int i13 = rVar.size;
        for (int i14 = 0; i14 < i13; i14++) {
            if (rVar.values[i14] == e10) {
                return i14;
            }
        }
        return -1;
    }

    public static final <E> boolean commonIsEmpty(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        return rVar.size() == 0;
    }

    public static final <E> long commonKeyAt(@NotNull r rVar, int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        if (i10 < 0 || i10 >= (i11 = rVar.size)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i10).toString());
        }
        if (rVar.garbage) {
            long[] jArr = rVar.keys;
            Object[] objArr = rVar.values;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != f4210a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            rVar.garbage = false;
            rVar.size = i12;
        }
        return rVar.keys[i10];
    }

    public static final <E> void commonPut(@NotNull r rVar, long j10, E e10) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        int iBinarySearch = l3.a.binarySearch(rVar.keys, rVar.size, j10);
        if (iBinarySearch >= 0) {
            rVar.values[iBinarySearch] = e10;
            return;
        }
        int i10 = ~iBinarySearch;
        if (i10 < rVar.size && rVar.values[i10] == f4210a) {
            rVar.keys[i10] = j10;
            rVar.values[i10] = e10;
            return;
        }
        if (rVar.garbage) {
            int i11 = rVar.size;
            long[] jArr = rVar.keys;
            if (i11 >= jArr.length) {
                Object[] objArr = rVar.values;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj = objArr[i13];
                    if (obj != f4210a) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr[i12] = obj;
                            objArr[i13] = null;
                        }
                        i12++;
                    }
                }
                rVar.garbage = false;
                rVar.size = i12;
                i10 = ~l3.a.binarySearch(rVar.keys, i12, j10);
            }
        }
        int i14 = rVar.size;
        if (i14 >= rVar.keys.length) {
            int iIdealLongArraySize = l3.a.idealLongArraySize(i14 + 1);
            long[] jArrCopyOf = Arrays.copyOf(rVar.keys, iIdealLongArraySize);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            rVar.keys = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(rVar.values, iIdealLongArraySize);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            rVar.values = objArrCopyOf;
        }
        int i15 = rVar.size;
        if (i15 - i10 != 0) {
            long[] jArr2 = rVar.keys;
            int i16 = i10 + 1;
            kotlin.collections.p.copyInto(jArr2, jArr2, i16, i10, i15);
            Object[] objArr2 = rVar.values;
            kotlin.collections.p.copyInto(objArr2, objArr2, i16, i10, rVar.size);
        }
        rVar.keys[i10] = j10;
        rVar.values[i10] = e10;
        rVar.size++;
    }

    public static final <E> void commonPutAll(@NotNull r rVar, @NotNull r other) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        int size = other.size();
        for (int i10 = 0; i10 < size; i10++) {
            rVar.put(other.keyAt(i10), other.valueAt(i10));
        }
    }

    public static final <E> E commonPutIfAbsent(@NotNull r rVar, long j10, E e10) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        E e11 = (E) rVar.get(j10);
        if (e11 == null) {
            rVar.put(j10, e10);
        }
        return e11;
    }

    public static final <E> void commonRemove(@NotNull r rVar, long j10) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        int iBinarySearch = l3.a.binarySearch(rVar.keys, rVar.size, j10);
        if (iBinarySearch < 0 || rVar.values[iBinarySearch] == f4210a) {
            return;
        }
        rVar.values[iBinarySearch] = f4210a;
        rVar.garbage = true;
    }

    public static final <E> void commonRemoveAt(@NotNull r rVar, int i10) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        if (rVar.values[i10] != f4210a) {
            rVar.values[i10] = f4210a;
            rVar.garbage = true;
        }
    }

    public static final <E> E commonReplace(@NotNull r rVar, long j10, E e10) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        int iIndexOfKey = rVar.indexOfKey(j10);
        if (iIndexOfKey < 0) {
            return null;
        }
        Object[] objArr = rVar.values;
        E e11 = (E) objArr[iIndexOfKey];
        objArr[iIndexOfKey] = e10;
        return e11;
    }

    public static final <E> void commonSetValueAt(@NotNull r rVar, int i10, E e10) {
        int i11;
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        if (i10 < 0 || i10 >= (i11 = rVar.size)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i10).toString());
        }
        if (rVar.garbage) {
            long[] jArr = rVar.keys;
            Object[] objArr = rVar.values;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != f4210a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            rVar.garbage = false;
            rVar.size = i12;
        }
        rVar.values[i10] = e10;
    }

    public static final <E> int commonSize(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        if (rVar.garbage) {
            int i10 = rVar.size;
            long[] jArr = rVar.keys;
            Object[] objArr = rVar.values;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != f4210a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            rVar.garbage = false;
            rVar.size = i11;
        }
        return rVar.size;
    }

    @NotNull
    public static final <E> String commonToString(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        if (rVar.size() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(rVar.size * 28);
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_OBJ);
        int i10 = rVar.size;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(rVar.keyAt(i11));
            sb2.append('=');
            Object objValueAt = rVar.valueAt(i11);
            if (objValueAt != sb2) {
                sb2.append(objValueAt);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append(kotlinx.serialization.json.internal.b.END_OBJ);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public static final <E> E commonValueAt(@NotNull r rVar, int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        if (i10 < 0 || i10 >= (i11 = rVar.size)) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + i10).toString());
        }
        if (rVar.garbage) {
            long[] jArr = rVar.keys;
            Object[] objArr = rVar.values;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != f4210a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            rVar.garbage = false;
            rVar.size = i12;
        }
        return (E) rVar.values[i10];
    }

    public static final <T> boolean contains(@NotNull r rVar, long j10) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        return rVar.containsKey(j10);
    }

    public static final <T> void forEach(@NotNull r rVar, @NotNull Function2<? super Long, ? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        int size = rVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            action.invoke(Long.valueOf(rVar.keyAt(i10)), rVar.valueAt(i10));
        }
    }

    public static final <T> T getOrDefault(@NotNull r rVar, long j10, T t10) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        return (T) rVar.get(j10, t10);
    }

    public static final <T> T getOrElse(@NotNull r rVar, long j10, @NotNull Function0<? extends T> defaultValue) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        T t10 = (T) rVar.get(j10);
        return t10 == null ? defaultValue.invoke() : t10;
    }

    public static final <T> int getSize(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        return rVar.size();
    }

    public static /* synthetic */ void getSize$annotations(r rVar) {
    }

    public static final <T> boolean isNotEmpty(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        return !rVar.isEmpty();
    }

    @NotNull
    public static final <T> x0 keyIterator(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        return new a(rVar);
    }

    @NotNull
    public static final <T> r plus(@NotNull r rVar, @NotNull r other) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        r rVar2 = new r(rVar.size() + other.size());
        rVar2.putAll(rVar);
        rVar2.putAll(other);
        return rVar2;
    }

    public static final /* synthetic */ boolean remove(r rVar, long j10, Object obj) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        return rVar.remove(j10, obj);
    }

    public static final <T> void set(@NotNull r rVar, long j10, T t10) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        rVar.put(j10, t10);
    }

    @NotNull
    public static final <T> Iterator<T> valueIterator(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        return new b(rVar);
    }

    public static final <E> E commonGet(@NotNull r rVar, long j10, E e10) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        int iBinarySearch = l3.a.binarySearch(rVar.keys, rVar.size, j10);
        return (iBinarySearch < 0 || rVar.values[iBinarySearch] == f4210a) ? e10 : (E) rVar.values[iBinarySearch];
    }

    public static final <E> boolean commonReplace(@NotNull r rVar, long j10, E e10, E e11) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        int iIndexOfKey = rVar.indexOfKey(j10);
        if (iIndexOfKey < 0 || !Intrinsics.areEqual(rVar.values[iIndexOfKey], e10)) {
            return false;
        }
        rVar.values[iIndexOfKey] = e11;
        return true;
    }

    public static final <E> boolean commonRemove(@NotNull r rVar, long j10, E e10) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        int iIndexOfKey = rVar.indexOfKey(j10);
        if (iIndexOfKey < 0 || !Intrinsics.areEqual(e10, rVar.valueAt(iIndexOfKey))) {
            return false;
        }
        rVar.removeAt(iIndexOfKey);
        return true;
    }
}
