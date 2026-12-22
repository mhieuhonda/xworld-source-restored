package androidx.compose.runtime.collection;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.collections.f0;
import kotlin.collections.p;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import ub.n;

/* JADX INFO: loaded from: classes.dex */
public final class b implements RandomAccess {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f7980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f7981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7982c;

    public static final class a implements List, KMutableList {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f7983a;

        public a(@NotNull b bVar) {
            this.f7983a = bVar;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(Object obj) {
            return this.f7983a.add(obj);
        }

        @Override // java.util.List
        public boolean addAll(int i10, @NotNull Collection<Object> collection) {
            return this.f7983a.addAll(i10, collection);
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            this.f7983a.clear();
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            return this.f7983a.contains(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@NotNull Collection<? extends Object> collection) {
            return this.f7983a.containsAll(collection);
        }

        @Override // java.util.List
        public Object get(int i10) {
            androidx.compose.runtime.collection.c.a(this, i10);
            return this.f7983a.getContent()[i10];
        }

        public int getSize() {
            return this.f7983a.getSize();
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            return this.f7983a.indexOf(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.f7983a.isEmpty();
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @NotNull
        public Iterator<Object> iterator() {
            return new c(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            return this.f7983a.lastIndexOf(obj);
        }

        @Override // java.util.List
        @NotNull
        public ListIterator<Object> listIterator() {
            return new c(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ Object remove(int i10) {
            return removeAt(i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(@NotNull Collection<? extends Object> collection) {
            return this.f7983a.removeAll(collection);
        }

        public Object removeAt(int i10) {
            androidx.compose.runtime.collection.c.a(this, i10);
            return this.f7983a.removeAt(i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(@NotNull Collection<? extends Object> collection) {
            return this.f7983a.retainAll(collection);
        }

        @Override // java.util.List
        public Object set(int i10, Object obj) {
            androidx.compose.runtime.collection.c.a(this, i10);
            return this.f7983a.set(i10, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.List
        @NotNull
        public List<Object> subList(int i10, int i11) {
            androidx.compose.runtime.collection.c.b(this, i10, i11);
            return new C0133b(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return CollectionToArray.toArray(this);
        }

        @Override // java.util.List
        public void add(int i10, Object obj) {
            this.f7983a.add(i10, obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(@NotNull Collection<Object> collection) {
            return this.f7983a.addAll(collection);
        }

        @Override // java.util.List
        @NotNull
        public ListIterator<Object> listIterator(int i10) {
            return new c(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            return this.f7983a.remove(obj);
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) CollectionToArray.toArray(this, tArr);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.collection.b$b, reason: collision with other inner class name */
    public static final class C0133b implements List, KMutableList {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f7984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f7985b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7986c;

        public C0133b(@NotNull List<Object> list, int i10, int i11) {
            this.f7984a = list;
            this.f7985b = i10;
            this.f7986c = i11;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(Object obj) {
            List list = this.f7984a;
            int i10 = this.f7986c;
            this.f7986c = i10 + 1;
            list.add(i10, obj);
            return true;
        }

        @Override // java.util.List
        public boolean addAll(int i10, @NotNull Collection<Object> collection) {
            this.f7984a.addAll(i10 + this.f7985b, collection);
            this.f7986c += collection.size();
            return collection.size() > 0;
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            int i10 = this.f7986c - 1;
            int i11 = this.f7985b;
            if (i11 <= i10) {
                while (true) {
                    this.f7984a.remove(i10);
                    if (i10 == i11) {
                        break;
                    } else {
                        i10--;
                    }
                }
            }
            this.f7986c = this.f7985b;
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            int i10 = this.f7986c;
            for (int i11 = this.f7985b; i11 < i10; i11++) {
                if (Intrinsics.areEqual(this.f7984a.get(i11), obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@NotNull Collection<? extends Object> collection) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public Object get(int i10) {
            androidx.compose.runtime.collection.c.a(this, i10);
            return this.f7984a.get(i10 + this.f7985b);
        }

        public int getSize() {
            return this.f7986c - this.f7985b;
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            int i10 = this.f7986c;
            for (int i11 = this.f7985b; i11 < i10; i11++) {
                if (Intrinsics.areEqual(this.f7984a.get(i11), obj)) {
                    return i11 - this.f7985b;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.f7986c == this.f7985b;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @NotNull
        public Iterator<Object> iterator() {
            return new c(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            int i10 = this.f7986c - 1;
            int i11 = this.f7985b;
            if (i11 > i10) {
                return -1;
            }
            while (!Intrinsics.areEqual(this.f7984a.get(i10), obj)) {
                if (i10 == i11) {
                    return -1;
                }
                i10--;
            }
            return i10 - this.f7985b;
        }

        @Override // java.util.List
        @NotNull
        public ListIterator<Object> listIterator() {
            return new c(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ Object remove(int i10) {
            return removeAt(i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(@NotNull Collection<? extends Object> collection) {
            int i10 = this.f7986c;
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i10 != this.f7986c;
        }

        public Object removeAt(int i10) {
            androidx.compose.runtime.collection.c.a(this, i10);
            this.f7986c--;
            return this.f7984a.remove(i10 + this.f7985b);
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(@NotNull Collection<? extends Object> collection) {
            int i10 = this.f7986c;
            int i11 = i10 - 1;
            int i12 = this.f7985b;
            if (i12 <= i11) {
                while (true) {
                    if (!collection.contains(this.f7984a.get(i11))) {
                        this.f7984a.remove(i11);
                        this.f7986c--;
                    }
                    if (i11 == i12) {
                        break;
                    }
                    i11--;
                }
            }
            return i10 != this.f7986c;
        }

        @Override // java.util.List
        public Object set(int i10, Object obj) {
            androidx.compose.runtime.collection.c.a(this, i10);
            return this.f7984a.set(i10 + this.f7985b, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.List
        @NotNull
        public List<Object> subList(int i10, int i11) {
            androidx.compose.runtime.collection.c.b(this, i10, i11);
            return new C0133b(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return CollectionToArray.toArray(this);
        }

        @Override // java.util.List
        public void add(int i10, Object obj) {
            this.f7984a.add(i10 + this.f7985b, obj);
            this.f7986c++;
        }

        @Override // java.util.List
        @NotNull
        public ListIterator<Object> listIterator(int i10) {
            return new c(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            int i10 = this.f7986c;
            for (int i11 = this.f7985b; i11 < i10; i11++) {
                if (Intrinsics.areEqual(this.f7984a.get(i11), obj)) {
                    this.f7984a.remove(i11);
                    this.f7986c--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) CollectionToArray.toArray(this, tArr);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(@NotNull Collection<Object> collection) {
            this.f7984a.addAll(this.f7986c, collection);
            this.f7986c += collection.size();
            return collection.size() > 0;
        }
    }

    public static final class c implements ListIterator, KMutableListIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f7987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7988b;

        public c(@NotNull List<Object> list, int i10) {
            this.f7987a = list;
            this.f7988b = i10;
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            this.f7987a.add(this.f7988b, obj);
            this.f7988b++;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f7988b < this.f7987a.size();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f7988b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            List list = this.f7987a;
            int i10 = this.f7988b;
            this.f7988b = i10 + 1;
            return list.get(i10);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f7988b;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            int i10 = this.f7988b - 1;
            this.f7988b = i10;
            return this.f7987a.get(i10);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f7988b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            int i10 = this.f7988b - 1;
            this.f7988b = i10;
            this.f7987a.remove(i10);
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            this.f7987a.set(this.f7988b, obj);
        }
    }

    public b(@NotNull Object[] objArr, int i10) {
        this.f7980a = objArr;
        this.f7982c = i10;
    }

    public static /* synthetic */ void getContent$annotations() {
    }

    public final boolean add(Object obj) {
        ensureCapacity(this.f7982c + 1);
        Object[] objArr = this.f7980a;
        int i10 = this.f7982c;
        objArr[i10] = obj;
        this.f7982c = i10 + 1;
        return true;
    }

    public final boolean addAll(int i10, @NotNull List<Object> list) {
        if (list.isEmpty()) {
            return false;
        }
        ensureCapacity(this.f7982c + list.size());
        Object[] objArr = this.f7980a;
        if (i10 != this.f7982c) {
            p.copyInto(objArr, objArr, list.size() + i10, i10, this.f7982c);
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = list.get(i11);
        }
        this.f7982c += list.size();
        return true;
    }

    public final boolean any(@NotNull Function1<Object, Boolean> function1) {
        int size = getSize();
        if (size > 0) {
            Object[] content = getContent();
            int i10 = 0;
            while (!function1.invoke(content[i10]).booleanValue()) {
                i10++;
                if (i10 >= size) {
                }
            }
            return true;
        }
        return false;
    }

    @NotNull
    public final List<Object> asMutableList() {
        List<Object> list = this.f7981b;
        if (list != null) {
            return list;
        }
        a aVar = new a(this);
        this.f7981b = aVar;
        return aVar;
    }

    public final void clear() {
        Object[] objArr = this.f7980a;
        int size = getSize();
        while (true) {
            size--;
            if (-1 >= size) {
                this.f7982c = 0;
                return;
            }
            objArr[size] = null;
        }
    }

    public final boolean contains(Object obj) {
        int size = getSize() - 1;
        if (size >= 0) {
            for (int i10 = 0; !Intrinsics.areEqual(getContent()[i10], obj); i10++) {
                if (i10 != size) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean containsAll(@NotNull List<Object> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!contains(list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public final boolean contentEquals(@NotNull b bVar) {
        if (bVar.f7982c != this.f7982c) {
            return false;
        }
        int size = getSize() - 1;
        if (size >= 0) {
            for (int i10 = 0; Intrinsics.areEqual(bVar.getContent()[i10], getContent()[i10]); i10++) {
                if (i10 != size) {
                }
            }
            return false;
        }
        return true;
    }

    public final void ensureCapacity(int i10) {
        Object[] objArr = this.f7980a;
        if (objArr.length < i10) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i10, objArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f7980a = objArrCopyOf;
        }
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("MutableVector is empty.");
        }
        return getContent()[0];
    }

    public final Object firstOrNull() {
        if (isEmpty()) {
            return null;
        }
        return getContent()[0];
    }

    public final <R> R fold(R r10, @NotNull Function2<? super R, Object, ? extends R> function2) {
        int size = getSize();
        if (size > 0) {
            Object[] content = getContent();
            int i10 = 0;
            do {
                r10 = function2.invoke(r10, content[i10]);
                i10++;
            } while (i10 < size);
        }
        return r10;
    }

    public final <R> R foldIndexed(R r10, @NotNull n nVar) {
        int size = getSize();
        if (size > 0) {
            Object[] content = getContent();
            int i10 = 0;
            do {
                r10 = (R) nVar.invoke(Integer.valueOf(i10), r10, content[i10]);
                i10++;
            } while (i10 < size);
        }
        return r10;
    }

    public final <R> R foldRight(R r10, @NotNull Function2<Object, ? super R, ? extends R> function2) {
        int size = getSize();
        if (size > 0) {
            int i10 = size - 1;
            Object[] content = getContent();
            do {
                r10 = function2.invoke(content[i10], r10);
                i10--;
            } while (i10 >= 0);
        }
        return r10;
    }

    public final <R> R foldRightIndexed(R r10, @NotNull n nVar) {
        int size = getSize();
        if (size > 0) {
            int i10 = size - 1;
            Object[] content = getContent();
            do {
                r10 = (R) nVar.invoke(Integer.valueOf(i10), content[i10], r10);
                i10--;
            } while (i10 >= 0);
        }
        return r10;
    }

    public final void forEach(@NotNull Function1<Object, Unit> function1) {
        int size = getSize();
        if (size > 0) {
            Object[] content = getContent();
            int i10 = 0;
            do {
                function1.invoke(content[i10]);
                i10++;
            } while (i10 < size);
        }
    }

    public final void forEachIndexed(@NotNull Function2<? super Integer, Object, Unit> function2) {
        int size = getSize();
        if (size > 0) {
            Object[] content = getContent();
            int i10 = 0;
            do {
                function2.invoke(Integer.valueOf(i10), content[i10]);
                i10++;
            } while (i10 < size);
        }
    }

    public final void forEachReversed(@NotNull Function1<Object, Unit> function1) {
        int size = getSize();
        if (size > 0) {
            int i10 = size - 1;
            Object[] content = getContent();
            do {
                function1.invoke(content[i10]);
                i10--;
            } while (i10 >= 0);
        }
    }

    public final void forEachReversedIndexed(@NotNull Function2<? super Integer, Object, Unit> function2) {
        if (getSize() > 0) {
            int size = getSize() - 1;
            Object[] content = getContent();
            do {
                function2.invoke(Integer.valueOf(size), content[size]);
                size--;
            } while (size >= 0);
        }
    }

    public final Object get(int i10) {
        return getContent()[i10];
    }

    @NotNull
    public final Object[] getContent() {
        return this.f7980a;
    }

    @NotNull
    public final IntRange getIndices() {
        return new IntRange(0, getSize() - 1);
    }

    public final int getLastIndex() {
        return getSize() - 1;
    }

    public final int getSize() {
        return this.f7982c;
    }

    public final int indexOf(Object obj) {
        int i10 = this.f7982c;
        if (i10 <= 0) {
            return -1;
        }
        Object[] objArr = this.f7980a;
        int i11 = 0;
        while (!Intrinsics.areEqual(obj, objArr[i11])) {
            i11++;
            if (i11 >= i10) {
                return -1;
            }
        }
        return i11;
    }

    public final int indexOfFirst(@NotNull Function1<Object, Boolean> function1) {
        int size = getSize();
        if (size <= 0) {
            return -1;
        }
        Object[] content = getContent();
        int i10 = 0;
        while (!function1.invoke(content[i10]).booleanValue()) {
            i10++;
            if (i10 >= size) {
                return -1;
            }
        }
        return i10;
    }

    public final int indexOfLast(@NotNull Function1<Object, Boolean> function1) {
        int size = getSize();
        if (size <= 0) {
            return -1;
        }
        int i10 = size - 1;
        Object[] content = getContent();
        while (!function1.invoke(content[i10]).booleanValue()) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
        }
        return i10;
    }

    public final boolean isEmpty() {
        return this.f7982c == 0;
    }

    public final boolean isNotEmpty() {
        return this.f7982c != 0;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("MutableVector is empty.");
        }
        return getContent()[getSize() - 1];
    }

    public final int lastIndexOf(Object obj) {
        int i10 = this.f7982c;
        if (i10 <= 0) {
            return -1;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f7980a;
        while (!Intrinsics.areEqual(obj, objArr[i11])) {
            i11--;
            if (i11 < 0) {
                return -1;
            }
        }
        return i11;
    }

    public final Object lastOrNull() {
        if (isEmpty()) {
            return null;
        }
        return getContent()[getSize() - 1];
    }

    public final /* synthetic */ <R> R[] map(Function1<Object, ? extends R> function1) {
        int size = getSize();
        Intrinsics.reifiedOperationMarker(0, "R");
        R[] rArr = (R[]) new Object[size];
        for (int i10 = 0; i10 < size; i10++) {
            rArr[i10] = function1.invoke(getContent()[i10]);
        }
        return rArr;
    }

    public final /* synthetic */ <R> R[] mapIndexed(Function2<? super Integer, Object, ? extends R> function2) {
        int size = getSize();
        Intrinsics.reifiedOperationMarker(0, "R");
        R[] rArr = (R[]) new Object[size];
        for (int i10 = 0; i10 < size; i10++) {
            rArr[i10] = function2.invoke(Integer.valueOf(i10), getContent()[i10]);
        }
        return rArr;
    }

    public final /* synthetic */ <R> b mapIndexedNotNull(Function2<? super Integer, Object, ? extends R> function2) {
        int size = getSize();
        int i10 = 0;
        Intrinsics.reifiedOperationMarker(0, "R?");
        Object[] objArr = new Object[size];
        if (size > 0) {
            Object[] content = getContent();
            int i11 = 0;
            do {
                R rInvoke = function2.invoke(Integer.valueOf(i10), content[i10]);
                if (rInvoke != null) {
                    objArr[i11] = rInvoke;
                    i11++;
                }
                i10++;
            } while (i10 < size);
            i10 = i11;
        }
        return new b(objArr, i10);
    }

    public final /* synthetic */ <R> b mapNotNull(Function1<Object, ? extends R> function1) {
        int size = getSize();
        int i10 = 0;
        Intrinsics.reifiedOperationMarker(0, "R?");
        Object[] objArr = new Object[size];
        if (size > 0) {
            Object[] content = getContent();
            int i11 = 0;
            do {
                R rInvoke = function1.invoke(content[i10]);
                if (rInvoke != null) {
                    objArr[i11] = rInvoke;
                    i11++;
                }
                i10++;
            } while (i10 < size);
            i10 = i11;
        }
        return new b(objArr, i10);
    }

    public final void minusAssign(Object obj) {
        remove(obj);
    }

    public final void plusAssign(Object obj) {
        add(obj);
    }

    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    public final boolean removeAll(@NotNull List<Object> list) {
        int i10 = this.f7982c;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            remove(list.get(i11));
        }
        return i10 != this.f7982c;
    }

    public final Object removeAt(int i10) {
        Object[] objArr = this.f7980a;
        Object obj = objArr[i10];
        if (i10 != getSize() - 1) {
            p.copyInto(objArr, objArr, i10, i10 + 1, this.f7982c);
        }
        int i11 = this.f7982c - 1;
        this.f7982c = i11;
        objArr[i11] = null;
        return obj;
    }

    public final void removeIf(@NotNull Function1<Object, Boolean> function1) {
        int size = getSize();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            if (function1.invoke(getContent()[i11]).booleanValue()) {
                i10++;
            } else if (i10 > 0) {
                getContent()[i11 - i10] = getContent()[i11];
            }
        }
        int i12 = size - i10;
        p.fill(getContent(), (Object) null, i12, size);
        setSize(i12);
    }

    public final void removeRange(int i10, int i11) {
        if (i11 > i10) {
            int i12 = this.f7982c;
            if (i11 < i12) {
                Object[] objArr = this.f7980a;
                p.copyInto(objArr, objArr, i10, i11, i12);
            }
            int i13 = this.f7982c - (i11 - i10);
            int size = getSize() - 1;
            if (i13 <= size) {
                int i14 = i13;
                while (true) {
                    this.f7980a[i14] = null;
                    if (i14 == size) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
            this.f7982c = i13;
        }
    }

    public final boolean retainAll(@NotNull Collection<Object> collection) {
        int i10 = this.f7982c;
        for (int size = getSize() - 1; -1 < size; size--) {
            if (!collection.contains(getContent()[size])) {
                removeAt(size);
            }
        }
        return i10 != this.f7982c;
    }

    public final boolean reversedAny(@NotNull Function1<Object, Boolean> function1) {
        int size = getSize();
        if (size <= 0) {
            return false;
        }
        int i10 = size - 1;
        Object[] content = getContent();
        while (!function1.invoke(content[i10]).booleanValue()) {
            i10--;
            if (i10 < 0) {
                return false;
            }
        }
        return true;
    }

    public final Object set(int i10, Object obj) {
        Object[] objArr = this.f7980a;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    public final void setContent(@NotNull Object[] objArr) {
        this.f7980a = objArr;
    }

    public final void setSize(int i10) {
        this.f7982c = i10;
    }

    public final void sortWith(@NotNull Comparator<Object> comparator) {
        p.sortWith(this.f7980a, comparator, 0, this.f7982c);
    }

    public final int sumBy(@NotNull Function1<Object, Integer> function1) {
        int size = getSize();
        int iIntValue = 0;
        if (size > 0) {
            Object[] content = getContent();
            int i10 = 0;
            do {
                iIntValue += function1.invoke(content[i10]).intValue();
                i10++;
            } while (i10 < size);
        }
        return iIntValue;
    }

    @NotNull
    public final Void throwNoSuchElementException() {
        throw new NoSuchElementException("MutableVector contains no element matching the predicate.");
    }

    public final boolean containsAll(@NotNull Collection<Object> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Object firstOrNull(@NotNull Function1<Object, Boolean> function1) {
        int size = getSize();
        if (size <= 0) {
            return null;
        }
        Object[] content = getContent();
        int i10 = 0;
        do {
            Object obj = content[i10];
            if (function1.invoke(obj).booleanValue()) {
                return obj;
            }
            i10++;
        } while (i10 < size);
        return null;
    }

    public final void add(int i10, Object obj) {
        ensureCapacity(this.f7982c + 1);
        Object[] objArr = this.f7980a;
        int i11 = this.f7982c;
        if (i10 != i11) {
            p.copyInto(objArr, objArr, i10 + 1, i10, i11);
        }
        objArr[i10] = obj;
        this.f7982c++;
    }

    public final Object first(@NotNull Function1<Object, Boolean> function1) {
        int size = getSize();
        if (size > 0) {
            Object[] content = getContent();
            int i10 = 0;
            do {
                Object obj = content[i10];
                if (function1.invoke(obj).booleanValue()) {
                    return obj;
                }
                i10++;
            } while (i10 < size);
        }
        throwNoSuchElementException();
        throw new KotlinNothingValueException();
    }

    public final Object lastOrNull(@NotNull Function1<Object, Boolean> function1) {
        int size = getSize();
        if (size <= 0) {
            return null;
        }
        int i10 = size - 1;
        Object[] content = getContent();
        do {
            Object obj = content[i10];
            if (function1.invoke(obj).booleanValue()) {
                return obj;
            }
            i10--;
        } while (i10 >= 0);
        return null;
    }

    public final Object last(@NotNull Function1<Object, Boolean> function1) {
        int size = getSize();
        if (size > 0) {
            int i10 = size - 1;
            Object[] content = getContent();
            do {
                Object obj = content[i10];
                if (function1.invoke(obj).booleanValue()) {
                    return obj;
                }
                i10--;
            } while (i10 >= 0);
        }
        throwNoSuchElementException();
        throw new KotlinNothingValueException();
    }

    public final boolean removeAll(@NotNull b bVar) {
        int i10 = this.f7982c;
        int size = bVar.getSize() - 1;
        if (size >= 0) {
            int i11 = 0;
            while (true) {
                remove(bVar.getContent()[i11]);
                if (i11 == size) {
                    break;
                }
                i11++;
            }
        }
        return i10 != this.f7982c;
    }

    public final boolean containsAll(@NotNull b bVar) {
        IntRange intRange = new IntRange(0, bVar.getSize() - 1);
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first <= last) {
            while (contains(bVar.getContent()[first])) {
                if (first != last) {
                    first++;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean removeAll(@NotNull Collection<Object> collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int i10 = this.f7982c;
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i10 != this.f7982c;
    }

    public final boolean addAll(int i10, @NotNull b bVar) {
        if (bVar.isEmpty()) {
            return false;
        }
        ensureCapacity(this.f7982c + bVar.f7982c);
        Object[] objArr = this.f7980a;
        int i11 = this.f7982c;
        if (i10 != i11) {
            p.copyInto(objArr, objArr, bVar.f7982c + i10, i10, i11);
        }
        p.copyInto(bVar.f7980a, objArr, i10, 0, bVar.f7982c);
        this.f7982c += bVar.f7982c;
        return true;
    }

    public final boolean addAll(@NotNull List<Object> list) {
        return addAll(getSize(), list);
    }

    public final boolean addAll(@NotNull b bVar) {
        return addAll(getSize(), bVar);
    }

    public final boolean addAll(@NotNull Object[] objArr) {
        if (objArr.length == 0) {
            return false;
        }
        ensureCapacity(this.f7982c + objArr.length);
        p.copyInto$default(objArr, this.f7980a, this.f7982c, 0, 0, 12, (Object) null);
        this.f7982c += objArr.length;
        return true;
    }

    public final boolean addAll(int i10, @NotNull Collection<Object> collection) {
        int i11 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        ensureCapacity(this.f7982c + collection.size());
        Object[] objArr = this.f7980a;
        if (i10 != this.f7982c) {
            p.copyInto(objArr, objArr, collection.size() + i10, i10, this.f7982c);
        }
        for (Object obj : collection) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                f0.throwIndexOverflow();
            }
            objArr[i11 + i10] = obj;
            i11 = i12;
        }
        this.f7982c += collection.size();
        return true;
    }

    public final boolean addAll(@NotNull Collection<Object> collection) {
        return addAll(this.f7982c, collection);
    }
}
